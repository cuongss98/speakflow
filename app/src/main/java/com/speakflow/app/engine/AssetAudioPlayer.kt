package com.speakflow.app.engine

import android.content.res.AssetFileDescriptor
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Plays one bundled lesson audio file at a time (Opus in Ogg, supported since API 21).
 * Speed changes keep the pitch through PlaybackParams.
 */
class AssetAudioPlayer {

    data class State(val playingId: String? = null, val speed: Float = 1f, val error: String? = null)

    private var player: MediaPlayer? = null
    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    /**
     * Starts playback. Returns false if the file could not be opened or started.
     * [onPlaybackError] runs only for errors after playback started (e.g. a corrupt stream),
     * so a caller can fall back to TTS in both cases without speaking twice.
     */
    fun play(
        id: String,
        open: () -> AssetFileDescriptor,
        onPlaybackError: (() -> Unit)? = null
    ): Boolean {
        stop()
        val mp = MediaPlayer()
        return try {
            mp.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            open().use { fd -> mp.setDataSource(fd.fileDescriptor, fd.startOffset, fd.length) }
            mp.setOnCompletionListener { if (player === it) stop() }
            mp.setOnErrorListener { failed, what, extra ->
                Log.w(TAG, "playback error $what/$extra for $id")
                val wasCurrent = player === failed
                stop()
                _state.value = _state.value.copy(error = "Không phát được audio ($what)")
                if (wasCurrent) onPlaybackError?.invoke()
                true
            }
            mp.prepare()
            applySpeed(mp, _state.value.speed)
            mp.start()
            player = mp
            _state.value = _state.value.copy(playingId = id, error = null)
            true
        } catch (e: Exception) {
            Log.w(TAG, "cannot play $id", e)
            mp.release()
            _state.value = _state.value.copy(playingId = null, error = "Không mở được audio: ${e.message}")
            false
        }
    }

    fun toggle(id: String, open: () -> AssetFileDescriptor) {
        if (_state.value.playingId == id) stop() else play(id, open)
    }

    fun setSpeed(speed: Float) {
        _state.value = _state.value.copy(speed = speed)
        player?.let { applySpeed(it, speed) }
    }

    fun stop() {
        player?.let {
            player = null
            runCatching { it.stop() }
            it.release()
        }
        _state.value = _state.value.copy(playingId = null)
    }

    private fun applySpeed(mp: MediaPlayer, speed: Float) {
        runCatching { mp.playbackParams = PlaybackParams().setSpeed(speed).setPitch(1f) }
            .onFailure { Log.w(TAG, "speed $speed not supported", it) }
    }

    private companion object { const val TAG = "AssetAudioPlayer" }
}
