package com.speakflow.app.engine

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.k2fsa.sherpa.onnx.OfflineTts
import com.k2fsa.sherpa.onnx.OfflineTtsConfig
import com.k2fsa.sherpa.onnx.OfflineTtsModelConfig
import com.k2fsa.sherpa.onnx.OfflineTtsVitsModelConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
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
        piperPlayJob?.cancel()
        piperPlayJob = null
        currentUtteranceId = null
        tts?.stop()
        _isSpeaking.value = false
    }

    private fun speakWithPiper(text: String, rate: Float) {
        stop()
        val ttsRoot = File(appContext.filesDir, "models/tts")
        val files = findPiperFiles(ttsRoot)
        if (files == null) {
            hasPiperModel = false
            _activeTtsLabel.value = "Android System TTS"
            speakWithAndroidTts(text, rate)
            return
        }

        piperPlayJob = ttsScope.launch {
            _isSpeaking.value = true
            try {
                val audio = synchronized(piperLock) {
                    val engine = getOrCreatePiper(files)
                    engine.generate(text = text, sid = 0, speed = rate)
                }
                if (!isActive) return@launch
                playFloatAudio(audio.samples, audio.sampleRate)
            } catch (_: Throwable) {
                if (isActive) {
                    speakWithAndroidTts(text, rate)
                }
            } finally {
                _isSpeaking.value = false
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

    private fun playFloatAudio(samples: FloatArray, sampleRate: Int) {
        if (samples.isEmpty() || sampleRate <= 0) return
        val pcm16 = ShortArray(samples.size) { i ->
            (samples[i].coerceIn(-1f, 1f) * Short.MAX_VALUE).toInt().toShort()
        }
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(4096)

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
            .setBufferSizeInBytes(minBuf)
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build()

        try {
            track.play()
            var offset = 0
            val chunk = 2048
            while (offset < pcm16.size && piperPlayJob?.isActive == true) {
                val len = minOf(chunk, pcm16.size - offset)
                track.write(pcm16, offset, len)
                offset += len
            }
            track.stop()
        } catch (_: Exception) {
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
        val files = rootDir.walkTopDown().toList()
        val modelOnnx = files.firstOrNull { it.isFile && it.name.endsWith(".onnx") } ?: return null
        val tokensTxt = files.firstOrNull { it.isFile && it.name == "tokens.txt" } ?: return null
        val espeakDir = files.firstOrNull { it.isDirectory && it.name == "espeak-ng-data" } ?: return null
        return PiperModelFiles(modelOnnx, tokensTxt, espeakDir)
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
