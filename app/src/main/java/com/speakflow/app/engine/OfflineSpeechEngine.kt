package com.speakflow.app.engine

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import com.k2fsa.sherpa.onnx.OfflineModelConfig
import com.k2fsa.sherpa.onnx.OfflineRecognizer
import com.k2fsa.sherpa.onnx.OfflineRecognizerConfig
import com.k2fsa.sherpa.onnx.OfflineWhisperModelConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale

data class SpeechCaptureResult(
    val transcript: String,
    val durationMs: Long,
    val hesitationPercent: Int,
    val engineName: String
)

/**
 * Dual-mode Offline Speech Recognition Engine with rock-solid result delivery:
 * - Mode A (Sherpa-ONNX Whisper/Zipformer): activates automatically when AAR + model files exist.
 * - Mode B (Android SpeechRecognizer): includes EXTRA_CALLING_PACKAGE, automatic online/offline
 *   fallback if device lacks offline pack, and safety auto-submit of partial results if the OEM
 *   speech service fails to emit onResults() after speech ends or when user taps Stop.
 */
class OfflineSpeechEngine(
    private val context: Context,
    private val scope: CoroutineScope
) {
    val audioRecorder = AudioRecorderPlayer(scope)

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _isProcessing = MutableStateFlow(false)
    val isProcessing: StateFlow<Boolean> = _isProcessing.asStateFlow()

    private val _partialText = MutableStateFlow("")
    val partialText: StateFlow<String> = _partialText.asStateFlow()

    private val _amplitude = MutableStateFlow(0f)
    val amplitude: StateFlow<Float> = _amplitude.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    /** Shows a microphone/audio problem from outside the recognizer (e.g. the self-compare recorder). */
    fun reportError(message: String) {
        _errorMessage.value = message
    }

    private val _activeEngineLabel = MutableStateFlow("Android Offline STT")
    val activeEngineLabel: StateFlow<String> = _activeEngineLabel.asStateFlow()

    private var androidRecognizer: SpeechRecognizer? = null
    private var listenStartMs: Long = 0L
    private var onFinalCallback: ((SpeechCaptureResult) -> Unit)? = null
    private var usingSherpaMode: Boolean = false
    private var currentLocale: Locale = Locale.US

    private var silentRmsTicks = 0
    private var totalRmsTicks = 0

    @Volatile
    private var hasDeliveredResult = false

    @Volatile
    private var latestPartial = ""

    private var fallbackDeliverJob: Job? = null
    private var amplitudeJob: Job? = null

    // After an offline failure, skip the offline preference for a while, then try again.
    private var offlineRetryAtMs = 0L
    private val preferOfflineNextAttempt: Boolean
        get() = System.currentTimeMillis() >= offlineRetryAtMs

    init {
        refreshEngineAvailability()
    }

    fun refreshEngineAvailability() {
        val sherpaModelDir = File(context.filesDir, "models/stt")
        val hasValidWhisper = SherpaOnnxReflectBridge.findWhisperFiles(sherpaModelDir) != null
        usingSherpaMode = SHERPA_DECODER_IMPLEMENTED && hasValidWhisper
        if (!usingSherpaMode) {
            // the release waits for a decode in progress: keep it off the main thread (model deleted from the UI)
            scope.launch(Dispatchers.IO) { SherpaOnnxReflectBridge.release() }
        }
        _activeEngineLabel.value = if (usingSherpaMode) {
            "Sherpa-ONNX Whisper (Offline)"
        } else {
            "Android Speech STT"
        }
    }

    fun startListening(
        locale: Locale = Locale.US,
        onResult: (SpeechCaptureResult) -> Unit
    ) {
        fallbackDeliverJob?.cancel()
        _errorMessage.value = null
        _partialText.value = ""
        _isProcessing.value = false
        latestPartial = ""
        hasDeliveredResult = false
        currentLocale = locale
        onFinalCallback = onResult
        listenStartMs = System.currentTimeMillis()
        silentRmsTicks = 0
        totalRmsTicks = 0

        if (usingSherpaMode) {
            val started = audioRecorder.startRecording()
            if (!started) {
                _isListening.value = false
                _isProcessing.value = false
                _errorMessage.value = "Không mở được micro. Hãy kiểm tra quyền Micro hoặc đóng ứng dụng khác đang dùng micro."
                return
            }
            _isListening.value = true
            amplitudeJob?.cancel()
            amplitudeJob = scope.launch {
                audioRecorder.amplitude.collect { amp ->
                    if (_isListening.value) _amplitude.value = amp
                }
            }
            return
        }

        startAndroidSpeechRecognizer(locale = locale, preferOffline = preferOfflineNextAttempt)
    }

    private fun startAndroidSpeechRecognizer(locale: Locale, preferOffline: Boolean) {
        scope.launch(Dispatchers.Main) {
            if (!SpeechRecognizer.isRecognitionAvailable(context)) {
                _isListening.value = false
                _isProcessing.value = false
                _errorMessage.value = "Thiết bị chưa bật Google Speech Services. Hãy bật trong Cài đặt Android hoặc nhập tay câu trả lời."
                return@launch
            }

            try {
                androidRecognizer?.destroy()
            } catch (_: Exception) {
            }

            val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
            androidRecognizer = recognizer
            _isListening.value = true

            recognizer.setRecognitionListener(object : RecognitionListener {
                override fun onReadyForSpeech(params: Bundle?) {
                    _isListening.value = true
                    _errorMessage.value = null
                }

                override fun onBeginningOfSpeech() {
                    listenStartMs = System.currentTimeMillis()
                }

                override fun onRmsChanged(rmsdB: Float) {
                    totalRmsTicks++
                    if (rmsdB < 2.2f) silentRmsTicks++
                    val norm = ((rmsdB + 2f) / 12f).coerceIn(0f, 1f)
                    _amplitude.value = norm
                }

                override fun onBufferReceived(buffer: ByteArray?) = Unit

                override fun onEndOfSpeech() {
                    _isListening.value = false
                    _isProcessing.value = true
                    _amplitude.value = 0f
                    // Safety net: some OEMs (Samsung/Xiaomi/Oppo) fire onEndOfSpeech but stall onResults()
                    scheduleFallbackDelivery(delayMs = 2200L)
                }

                override fun onError(error: Int) {
                    _isListening.value = false
                    _amplitude.value = 0f

                    // If we already captured partial speech, submit it instead of dropping the user's voice!
                    if (!hasDeliveredResult && latestPartial.isNotBlank()) {
                        deliverFinalTranscript(latestPartial)
                        return
                    }

                    // If offline pack is missing on device (errors 12/13/7/5 when preferOffline=true),
                    // automatically retry once without forcing EXTRA_PREFER_OFFLINE so user isn't blocked.
                    if (preferOffline && (error == 12 || error == 13 || error == SpeechRecognizer.ERROR_NETWORK || error == SpeechRecognizer.ERROR_CLIENT)) {
                        offlineRetryAtMs = System.currentTimeMillis() + OFFLINE_RETRY_COOLDOWN_MS
                        startAndroidSpeechRecognizer(locale = locale, preferOffline = false)
                        return
                    }

                    _isProcessing.value = false
                    fallbackDeliverJob?.cancel()
                    val msg = when (error) {
                        SpeechRecognizer.ERROR_NO_MATCH ->
                            "Chưa nghe rõ câu tiếng Anh bạn nói. Hãy nói rõ hơn gần micro hoặc nhấn 'Dừng & Gửi' ngay khi nói xong."
                        SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                            "Không phát hiện giọng nói. Hãy nhấn micro và bắt đầu nói ngay."
                        SpeechRecognizer.ERROR_AUDIO ->
                            "Không thể thu âm từ micro. Kiểm tra xem ứng dụng khác có đang dùng micro không."
                        SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
                            "Chưa cấp quyền Micro cho SpeakFlow."
                        SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                            "Máy chưa tải gói giọng nói English (US) offline. Hãy tải trong Cài đặt Google Voice hoặc bật mạng lần đầu."
                        else ->
                            "Lỗi nhận diện giọng nói (mã $error). Hãy thử nhấn micro lại."
                    }
                    _errorMessage.value = msg
                }

                override fun onResults(results: Bundle?) {
                    val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    val best = matches?.firstOrNull().orEmpty().trim()
                    val finalTranscript = best.ifBlank { latestPartial }
                    if (finalTranscript.isNotBlank()) {
                        deliverFinalTranscript(finalTranscript)
                    } else {
                        _isListening.value = false
                        _isProcessing.value = false
                        _amplitude.value = 0f
                        _errorMessage.value = "Chưa nghe rõ câu bạn nói. Hãy thử đọc lại to và rõ hơn nhé."
                    }
                }

                override fun onPartialResults(partialResults: Bundle?) {
                    val partial = partialResults
                        ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        ?.firstOrNull()
                        .orEmpty()
                        .trim()
                    if (partial.isNotBlank()) {
                        latestPartial = partial
                        _partialText.value = partial
                    }
                }

                override fun onEvent(eventType: Int, params: Bundle?) = Unit
            })

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, context.packageName)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, locale.toLanguageTag())
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, locale.toLanguageTag())
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
                if (preferOffline) {
                    putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
                }
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 1800L)
                putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 1400L)
            }
            try {
                recognizer.startListening(intent)
            } catch (e: Exception) {
                _isListening.value = false
                _isProcessing.value = false
                _errorMessage.value = "Không khởi động được bộ nhận diện giọng nói: ${e.message}"
            }
        }
    }

    /**
     * Stops listening and GUARANTEES submission of the captured speech.
     */
    fun stopListening() {
        if (!_isListening.value && !_isProcessing.value) return
        _isListening.value = false
        _amplitude.value = 0f

        if (usingSherpaMode) {
            _isProcessing.value = true
            val stats = audioRecorder.stopRecording()
            scope.launch(Dispatchers.Default) {
                if (isLikelySilence(stats.pcmSamples, AudioRecorderPlayer.SAMPLE_RATE)) {
                    withContext(Dispatchers.Main) {
                        _isProcessing.value = false
                        if (_errorMessage.value == null) {
                            _errorMessage.value = "Âm thanh quá nhỏ hoặc chưa có giọng nói. Hãy nói to và gần micro hơn."
                        }
                    }
                    return@launch
                }
                val transcript = runSherpaOfflineDecode(stats.pcmSamples)
                if (transcript.isBlank()) {
                    // Never leave the user hanging on an empty result.
                    withContext(Dispatchers.Main) {
                        _isProcessing.value = false
                        if (_errorMessage.value == null) {
                            _errorMessage.value = "Không nhận được giọng nói. Hãy thử nói lại."
                        }
                    }
                } else {
                    deliverFinalTranscript(transcript, stats.durationMs, stats.hesitationPercent)
                }
            }
            return
        }

        _isProcessing.value = true
        scope.launch(Dispatchers.Main) {
            try {
                androidRecognizer?.stopListening()
            } catch (_: Exception) {
            }
        }
        // If Android SpeechRecognizer doesn't fire onResults within 1.2s after Stop,
        // immediately deliver whatever partial transcript was captured!
        scheduleFallbackDelivery(delayMs = 1200L)
    }

    private fun scheduleFallbackDelivery(delayMs: Long) {
        fallbackDeliverJob?.cancel()
        fallbackDeliverJob = scope.launch(Dispatchers.Main) {
            delay(delayMs)
            if (!hasDeliveredResult) {
                if (latestPartial.isNotBlank()) {
                    try {
                        androidRecognizer?.cancel()
                    } catch (_: Exception) {
                    }
                    deliverFinalTranscript(latestPartial)
                } else {
                    _isProcessing.value = false
                    _errorMessage.value = "Không nhận được dữ liệu giọng nói sau khi dừng. Hãy kiểm tra gói ngôn ngữ English (US) hoặc thử lại gần micro hơn."
                }
            }
        }
    }

    private fun deliverFinalTranscript(
        transcript: String,
        overrideDurationMs: Long? = null,
        overrideHesitation: Int? = null
    ) {
        if (hasDeliveredResult) return
        hasDeliveredResult = true
        fallbackDeliverJob?.cancel()

        val clean = transcript.trim()
        val duration = overrideDurationMs ?: (System.currentTimeMillis() - listenStartMs).coerceAtLeast(800L)
        val hesitation = overrideHesitation ?: if (totalRmsTicks > 0) {
            ((silentRmsTicks.toFloat() / totalRmsTicks) * 100f).toInt().coerceIn(0, 100)
        } else {
            18
        }

        scope.launch(Dispatchers.Main) {
            _isListening.value = false
            _isProcessing.value = false
            _amplitude.value = 0f
            _partialText.value = clean
            if (clean.isNotBlank()) {
                onFinalCallback?.invoke(
                    SpeechCaptureResult(
                        transcript = clean,
                        durationMs = duration,
                        hesitationPercent = hesitation,
                        engineName = _activeEngineLabel.value
                    )
                )
            }
        }
    }

    private fun runSherpaOfflineDecode(pcmSamples: ShortArray): String {
        if (pcmSamples.isEmpty()) return ""
        return try {
            val floatSamples = FloatArray(pcmSamples.size) { pcmSamples[it] / 32768.0f }
            SherpaOnnxReflectBridge.decode(
                modelDir = File(context.filesDir, "models/stt"),
                samples = floatSamples,
                sampleRate = AudioRecorderPlayer.SAMPLE_RATE
            )
        } catch (e: Throwable) {
            _errorMessage.value = "Không thể chạy Sherpa-ONNX (${e.message}). Đã chuyển về Android Speech STT."
            usingSherpaMode = false
            _activeEngineLabel.value = "Android Speech STT"
            ""
        }
    }

    fun release() {
        fallbackDeliverJob?.cancel()
        amplitudeJob?.cancel()
        audioRecorder.release()
        SherpaOnnxReflectBridge.release()
        scope.launch(Dispatchers.Main) {
            try {
                androidRecognizer?.destroy()
            } catch (_: Exception) {
            }
            androidRecognizer = null
        }
    }
}

private const val OFFLINE_RETRY_COOLDOWN_MS = 10 * 60 * 1000L

internal const val MIC_START_FAILED_MESSAGE =
    "Không bật được micro để ghi âm. Hãy kiểm tra quyền Micro hoặc đóng ứng dụng khác đang dùng micro."

internal const val SHERPA_DECODER_IMPLEMENTED = true
private const val WHISPER_MAX_CHUNK_SEC = 28

private val WHISPER_TAG_REGEX = Regex("\\[[^\\]]*\\]|\\([^)]*\\)|♪[^♪]*♪|[♪♫]+")

internal fun cleanWhisperTranscript(raw: String): String {
    return raw
        .replace(WHISPER_TAG_REGEX, " ")
        .replace(Regex("\\s+"), " ")
        .trim()
}

internal fun isLikelySilence(pcmSamples: ShortArray, sampleRate: Int = 16_000): Boolean {
    if (pcmSamples.size < sampleRate / 5) return true
    var peak = 0
    var sumSq = 0.0
    for (s in pcmSamples) {
        val v = s.toInt()
        val absV = if (v < 0) -v else v
        if (absV > peak) peak = absV
        sumSq += v.toDouble() * v.toDouble()
    }
    val rms = kotlin.math.sqrt(sumSq / pcmSamples.size)
    return peak < 250 || rms < 90.0
}

internal fun splitAudioChunks(totalSamples: Int, maxChunkSamples: Int): List<IntRange> {
    if (totalSamples <= 0 || maxChunkSamples <= 0) return emptyList()
    val ranges = mutableListOf<IntRange>()
    var start = 0
    while (start < totalSamples) {
        val endExclusive = minOf(start + maxChunkSamples, totalSamples)
        ranges.add(start until endExclusive)
        start = endExclusive
    }
    return ranges
}

internal data class WhisperModelFiles(
    val encoder: File,
    val decoder: File,
    val tokens: File
)

/**
 * Real Sherpa-ONNX Whisper offline decoder backed by sherpa-onnx-2.0.4.aar.
 * Lazily initializes and caches the native OfflineRecognizer for fast repeat decoding.
 */
internal object SherpaOnnxReflectBridge {

    private val lock = Any()
    private var cachedRecognizer: OfflineRecognizer? = null
    private var cachedEncoderPath: String? = null

    fun findWhisperFiles(rootDir: File): WhisperModelFiles? {
        if (!rootDir.exists()) return null
        // skip ".extract_*" staging folders of an extraction in progress (ModelManagerRepository)
        val files = rootDir.walkTopDown().onEnter { it == rootDir || !it.name.startsWith(".") }.filter { it.isFile }.toList()
        val encoder = files.firstOrNull { it.name.contains("encoder") && it.name.endsWith(".int8.onnx") }
            ?: files.firstOrNull { it.name.contains("encoder") && it.name.endsWith(".onnx") }
            ?: return null
        val decoder = files.firstOrNull { it.name.contains("decoder") && it.name.endsWith(".int8.onnx") }
            ?: files.firstOrNull { it.name.contains("decoder") && it.name.endsWith(".onnx") }
            ?: return null
        val tokens = files.firstOrNull { it.name.endsWith("tokens.txt") } ?: return null
        return WhisperModelFiles(encoder, decoder, tokens)
    }

    fun decode(modelDir: File, samples: FloatArray, sampleRate: Int): String {
        if (samples.isEmpty() || sampleRate <= 0) return ""
        val modelFiles = findWhisperFiles(modelDir)
            ?: throw IllegalStateException("Thiếu file encoder/decoder/tokens của Whisper trong ${modelDir.name}")

        val chunkRanges = splitAudioChunks(samples.size, WHISPER_MAX_CHUNK_SEC * sampleRate)
        synchronized(lock) {
            val recognizer = getOrCreateRecognizer(modelFiles)
            val parts = mutableListOf<String>()
            for (range in chunkRanges) {
                val slice = if (range.first == 0 && range.last + 1 == samples.size) {
                    samples
                } else {
                    samples.copyOfRange(range.first, range.last + 1)
                }
                val stream = recognizer.createStream()
                try {
                    stream.acceptWaveform(slice, sampleRate)
                    recognizer.decode(stream)
                    val cleaned = cleanWhisperTranscript(recognizer.getResult(stream).text)
                    if (cleaned.isNotBlank()) parts += cleaned
                } finally {
                    stream.release()
                }
            }
            return parts.joinToString(" ").trim()
        }
    }

    private fun getOrCreateRecognizer(files: WhisperModelFiles): OfflineRecognizer {
        val existing = cachedRecognizer
        if (existing != null && cachedEncoderPath == files.encoder.absolutePath) {
            return existing
        }
        existing?.release()
        val whisperConfig = OfflineWhisperModelConfig(
            encoder = files.encoder.absolutePath,
            decoder = files.decoder.absolutePath,
            language = "en",
            task = "transcribe"
        )
        val modelConfig = OfflineModelConfig(
            whisper = whisperConfig,
            tokens = files.tokens.absolutePath,
            numThreads = 2,
            debug = false,
            provider = "cpu"
        )
        val created = OfflineRecognizer(
            assetManager = null,
            config = OfflineRecognizerConfig(modelConfig = modelConfig)
        )
        cachedRecognizer = created
        cachedEncoderPath = files.encoder.absolutePath
        return created
    }

    fun release() {
        synchronized(lock) {
            try {
                cachedRecognizer?.release()
            } catch (_: Exception) {
            }
            cachedRecognizer = null
            cachedEncoderPath = null
        }
    }
}
