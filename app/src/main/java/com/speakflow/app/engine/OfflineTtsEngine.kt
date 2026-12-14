package com.speakflow.app.engine

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import com.k2fsa.sherpa.onnx.OfflineTts
import com.k2fsa.sherpa.onnx.OfflineTtsConfig
import com.k2fsa.sherpa.onnx.OfflineTtsModelConfig
import com.k2fsa.sherpa.onnx.OfflineTtsVitsModelConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale
import java.util.UUID

enum class EnglishAccent(val label: String, val locale: Locale) {
    US("Anh - Mỹ (US)", Locale.US),
    UK("Anh - Anh (UK)", Locale.UK)
}

internal data class PiperModelFiles(
    val modelOnnx: File,
    val tokensTxt: File,
    val espeakDataDir: File
)

/**
 * Dual-mode 100% Offline Text-to-Speech coach:
 * - Mode A (Piper Neural Voice via Sherpa-ONNX): automatically activates when a Piper VITS
 *   model pack is installed in filesDir/models/tts/ (used for natural US voice).
 * - Mode B (Android System TTS): instant zero-setup fallback + UK accent support.
 */
class OfflineTtsEngine(context: Context) {

    private val appContext = context.applicationContext
    private val ttsScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private var tts: TextToSpeech? = null
    private var piperTts: OfflineTts? = null
    private var piperModelPath: String? = null
    private val piperLock = Any()
    private var piperPlayJob: Job? = null

    @Volatile
    private var activePlaybackToken: Long = 0L

    @Volatile
    private var currentUtteranceId: String? = null

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _accent = MutableStateFlow(EnglishAccent.US)
    val accent: StateFlow<EnglishAccent> = _accent.asStateFlow()

    private val _speechRate = MutableStateFlow(0.95f)
    val speechRate: StateFlow<Float> = _speechRate.asStateFlow()

    private val _activeTtsLabel = MutableStateFlow("Android System TTS")
    val activeTtsLabel: StateFlow<String> = _activeTtsLabel.asStateFlow()

    @Volatile
    private var hasPiperModel = false
    /** Found by refreshPiperAvailability(); speak() reuses it instead of walking espeak-ng-data each time. */
    @Volatile private var piperFiles: PiperModelFiles? = null

    init {
        refreshPiperAvailability()
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                applyVoiceSettings()
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        if (utteranceId == currentUtteranceId) _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        if (utteranceId == currentUtteranceId) _isSpeaking.value = false
                    }

                    override fun onStop(utteranceId: String?, interrupted: Boolean) {
                        if (utteranceId == currentUtteranceId) _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        if (utteranceId == currentUtteranceId) _isSpeaking.value = false
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        if (utteranceId == currentUtteranceId) _isSpeaking.value = false
                    }
                })
                _isReady.value = true
            }
        }
    }

    fun refreshPiperAvailability() {
        val ttsRoot = File(appContext.filesDir, "models/tts")
        val found = findPiperFiles(ttsRoot)
        piperFiles = found
        hasPiperModel = found != null
        if (!hasPiperModel) {
            releasePiper()
        }
        _activeTtsLabel.value = if (hasPiperModel) {
            "Piper Neural TTS (US - Amy Offline)"
        } else {
            "Android System TTS"
        }
    }

    fun setAccent(accent: EnglishAccent) {
        _accent.value = accent
        applyVoiceSettings()
    }

    fun setSpeechRate(rate: Float) {
        _speechRate.value = rate.coerceIn(0.65f, 1.25f)
        tts?.setSpeechRate(_speechRate.value)
    }

    fun speak(text: String, customRate: Float? = null) {
        if (text.isBlank()) return
        val rate = (customRate ?: _speechRate.value).coerceIn(0.65f, 1.25f)

        // Use Piper Neural TTS when installed and US accent is selected
        if (hasPiperModel && _accent.value == EnglishAccent.US) {
            speakWithPiper(text, rate)
            return
        }
        speakWithAndroidTts(text, rate)
    }

    fun speakWordSlowly(word: String) {
        speak(word, customRate = 0.72f)
    }

    fun stop() {
        activePlaybackToken++
        piperPlayJob?.cancel()
        piperPlayJob = null
        currentUtteranceId = null
        tts?.stop()
        _isSpeaking.value = false
    }

    private fun speakWithPiper(text: String, rate: Float) {
        stop()
        val token = ++activePlaybackToken
        val files = piperFiles?.takeIf {
            it.modelOnnx.isFile && it.tokensTxt.isFile && it.espeakDataDir.isDirectory
        } ?: findPiperFiles(File(appContext.filesDir, "models/tts")).also { piperFiles = it }
        if (files == null) {
            hasPiperModel = false
            _activeTtsLabel.value = "Android System TTS"
            speakWithAndroidTts(text, rate)
            return
        }

        piperPlayJob = ttsScope.launch {
            _isSpeaking.value = true
            var fellBackToAndroid = false
            try {
                val audio = synchronized(piperLock) {
                    val engine = getOrCreatePiper(files)
                    engine.generate(text = text, sid = 0, speed = rate)
                }
                if (!isActive) return@launch
                if (audio.samples.isEmpty() || audio.sampleRate <= 0) {
                    throw IllegalStateException("Piper returned empty audio (samples=${audio.samples.size}, sr=${audio.sampleRate})")
                }
                playFloatAudio(audio.samples, audio.sampleRate)
            } catch (ce: CancellationException) {
                throw ce
            } catch (t: Throwable) {
                Log.e("OfflineTtsEngine", "Piper TTS failed, falling back to Android TTS", t)
                if (isActive) {
                    fellBackToAndroid = true
                    speakWithAndroidTts(text, rate)
                }
            } finally {
                if (!fellBackToAndroid && activePlaybackToken == token) {
                    _isSpeaking.value = false
                }
            }
        }
    }

    private fun getOrCreatePiper(files: PiperModelFiles): OfflineTts {
        val existing = piperTts
        if (existing != null && piperModelPath == files.modelOnnx.absolutePath) {
            return existing
        }
        existing?.release()
        val vitsConfig = OfflineTtsVitsModelConfig(
            model = files.modelOnnx.absolutePath,
            tokens = files.tokensTxt.absolutePath,
            dataDir = files.espeakDataDir.absolutePath
        )
        val ttsConfig = OfflineTtsConfig(
            model = OfflineTtsModelConfig(
                vits = vitsConfig,
                numThreads = 2,
                debug = false,
                provider = "cpu"
            )
        )
        val created = OfflineTts(assetManager = null, config = ttsConfig)
        piperTts = created
        piperModelPath = files.modelOnnx.absolutePath
        return created
    }

    private suspend fun playFloatAudio(samples: FloatArray, sampleRate: Int) {
        if (samples.isEmpty() || sampleRate <= 0) {
            throw IllegalStateException("Invalid audio payload (samples=${samples.size}, sr=$sampleRate)")
        }
        val padFrames = (sampleRate * 0.08f).toInt().coerceAtLeast(256)
        val pcmWithPad = ShortArray(samples.size + padFrames) { i ->
            if (i < samples.size) {
                (samples[i].coerceIn(-1f, 1f) * Short.MAX_VALUE).toInt().toShort()
            } else {
                0
            }
        }
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        if (minBuf <= 0) {
            throw IllegalStateException("Invalid AudioTrack minBufferSize=$minBuf for sr=$sampleRate")
        }
        val rawBuf = maxOf(minBuf * 2, 8192)
        val bufferSize = if (rawBuf % 2 == 0) rawBuf else rawBuf + 1

        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(bufferSize)
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build()

        if (track.state != AudioTrack.STATE_INITIALIZED) {
            track.release()
            throw IllegalStateException("AudioTrack failed to initialize (state=${track.state})")
        }

        try {
            track.setVolume(AudioTrack.getMaxVolume())
            track.play()
            var offset = 0
            val chunk = 2048
            while (offset < pcmWithPad.size && currentCoroutineContext().isActive) {
                val len = minOf(chunk, pcmWithPad.size - offset)
                val written = track.write(pcmWithPad, offset, len, AudioTrack.WRITE_BLOCKING)
                if (written < 0) {
                    throw IllegalStateException("AudioTrack.write error: $written")
                }
                offset += written
            }

            if (currentCoroutineContext().isActive) {
                val totalFrames = pcmWithPad.size
                val expectedMs = (totalFrames * 1000L / sampleRate).coerceAtLeast(200L)
                val deadline = System.currentTimeMillis() + expectedMs + 1500L
                var lastHead = -1
                var stagnantSinceMs = System.currentTimeMillis()
                while (currentCoroutineContext().isActive && System.currentTimeMillis() < deadline) {
                    val head = track.playbackHeadPosition
                    if (head >= totalFrames) break
                    val now = System.currentTimeMillis()
                    if (head != lastHead) {
                        lastHead = head
                        stagnantSinceMs = now
                    } else if (head >= (totalFrames * 0.9f).toInt() && now - stagnantSinceMs > 600L) {
                        break
                    }
                    delay(25L)
                }
                try {
                    track.stop()
                } catch (_: Exception) {
                }
            } else {
                try {
                    track.pause()
                    track.flush()
                    track.stop()
                } catch (_: Exception) {
                }
            }
        } finally {
            track.release()
        }
    }

    private fun speakWithAndroidTts(text: String, rate: Float) {
        val engine = tts ?: return
        if (!_isReady.value || text.isBlank()) return
        engine.setSpeechRate(rate)
        val id = UUID.randomUUID().toString()
        currentUtteranceId = id
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, id)
    }

    private fun applyVoiceSettings() {
        val engine = tts ?: return
        val locale = _accent.value.locale
        engine.language = locale
        val bestOfflineVoice = engine.voices
            ?.filter { it.locale.language == locale.language && it.locale.country == locale.country && !it.isNetworkConnectionRequired }
            ?.maxByOrNull { it.quality }
        if (bestOfflineVoice != null) {
            engine.voice = bestOfflineVoice
        }
        engine.setSpeechRate(_speechRate.value)
    }

    private fun findPiperFiles(rootDir: File): PiperModelFiles? {
        if (!rootDir.exists()) return null
        // skip ".extract_*" staging folders of an extraction in progress (ModelManagerRepository)
        val files = rootDir.walkTopDown().onEnter { it == rootDir || !it.name.startsWith(".") }.toList()
        val modelOnnx = files.firstOrNull { it.isFile && it.name.endsWith(".onnx") } ?: return null
        val tokensTxt = files.firstOrNull { it.isFile && it.name == "tokens.txt" } ?: return null
        val espeakDir = files.firstOrNull { it.isDirectory && it.name == "espeak-ng-data" } ?: return null
        return PiperModelFiles(modelOnnx, tokensTxt, espeakDir)
    }

    /** Called from onTrimMemory (main thread): the native release waits for a running synthesis, so do it off the main thread. */
    fun releasePiperCache() {
        stop()
        ttsScope.launch { releasePiper() }
    }

    private fun releasePiper() {
        synchronized(piperLock) {
            try {
                piperTts?.release()
            } catch (_: Exception) {
            }
            piperTts = null
            piperModelPath = null
        }
    }

    fun release() {
        stop()
        releasePiper()
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
