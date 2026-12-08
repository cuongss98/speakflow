package com.speakflow.app.engine

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

enum class EnglishAccent(val label: String, val locale: Locale) {
    US("Anh - Mỹ (US)", Locale.US),
    UK("Anh - Anh (UK)", Locale.UK)
}

/**
 * 100% Offline Text-to-Speech coach with adjustable speed (0.75x - 1.15x)
 * and US / UK accent switching.
 */
class OfflineTtsEngine(context: Context) {

    private var tts: TextToSpeech? = null

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _accent = MutableStateFlow(EnglishAccent.US)
    val accent: StateFlow<EnglishAccent> = _accent.asStateFlow()

    private val _speechRate = MutableStateFlow(0.95f)
    val speechRate: StateFlow<Float> = _speechRate.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                applyVoiceSettings()
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                    }
                })
                _isReady.value = true
            }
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
        val engine = tts ?: return
        if (!_isReady.value || text.isBlank()) return
        engine.setSpeechRate(customRate ?: _speechRate.value)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    fun speakWordSlowly(word: String) {
        speak(word, customRate = 0.72f)
    }

    fun stop() {
        tts?.stop()
        _isSpeaking.value = false
    }

    private fun applyVoiceSettings() {
        val engine = tts ?: return
        val locale = _accent.value.locale
        engine.language = locale
        // Prefer high-quality local/offline neural voice if installed on device
        val bestOfflineVoice = engine.voices
            ?.filter { it.locale.language == locale.language && it.locale.country == locale.country && !it.isNetworkConnectionRequired }
            ?.maxByOrNull { it.quality }
        if (bestOfflineVoice != null) {
            engine.voice = bestOfflineVoice
        }
        engine.setSpeechRate(_speechRate.value)
    }

    fun release() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
