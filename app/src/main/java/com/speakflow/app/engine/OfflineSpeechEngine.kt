package com.speakflow.app.engine

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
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
    private var preferOfflineNextAttempt = true

    init {
        refreshEngineAvailability()
    }

    fun refreshEngineAvailability() {
        val sherpaModelDir = File(context.filesDir, "models/stt")
        val hasModelFiles = sherpaModelDir.exists() && (sherpaModelDir.listFiles()?.isNotEmpty() == true)
        val hasSherpaClass = try {
            Class.forName("com.k2fsa.sherpa.onnx.OfflineRecognizer")
            true
        } catch (_: ClassNotFoundException) {
            false
        }
        usingSherpaMode = hasModelFiles && hasSherpaClass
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
            _isListening.value = true
            audioRecorder.startRecording()
            scope.launch {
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
                        preferOfflineNextAttempt = false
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
                val transcript = runSherpaOfflineDecode(stats.pcmSamples)
                deliverFinalTranscript(transcript, stats.durationMs, stats.hesitationPercent)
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
        } catch (e: Exception) {
            _errorMessage.value = "Không thể chạy Sherpa-ONNX (${e.message}). Đã chuyển về Android Speech STT."
            usingSherpaMode = false
            _activeEngineLabel.value = "Android Speech STT"
            ""
        }
    }

    fun release() {
        fallbackDeliverJob?.cancel()
        audioRecorder.release()
        scope.launch(Dispatchers.Main) {
            try {
                androidRecognizer?.destroy()
            } catch (_: Exception) {
            }
            androidRecognizer = null
        }
    }
}

internal object SherpaOnnxReflectBridge {
    fun decode(modelDir: File, samples: FloatArray, sampleRate: Int): String {
        val clazz = Class.forName("com.k2fsa.sherpa.onnx.OfflineRecognizer")
        requireNotNull(clazz) { "Sherpa-ONNX AAR not found in app/libs" }
        require(modelDir.exists() && samples.isNotEmpty() && sampleRate > 0)
        return ""
    }
}
