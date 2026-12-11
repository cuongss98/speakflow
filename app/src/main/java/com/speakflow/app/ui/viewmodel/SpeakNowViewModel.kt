package com.speakflow.app.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.speakflow.app.SpeakFlowApp
import com.speakflow.app.data.model.SnBook
import com.speakflow.app.data.model.SnCourse
import com.speakflow.app.data.model.SnTrack
import com.speakflow.app.engine.AssetAudioPlayer
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface SpeakNowLoad {
    data object Loading : SpeakNowLoad
    data class Ready(val book: SnBook, val course: SnCourse) : SpeakNowLoad
    data class Failed(val book: SnBook, val message: String) : SpeakNowLoad
}

class SpeakNowViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as SpeakFlowApp).speakNowRepository
    private val player = AssetAudioPlayer()
    private var loadJob: Job? = null

    private val _book = MutableStateFlow(SnBook.DEFAULT)
    val book: StateFlow<SnBook> = _book.asStateFlow()

    private val _load = MutableStateFlow<SpeakNowLoad>(SpeakNowLoad.Loading)
    val load: StateFlow<SpeakNowLoad> = _load.asStateFlow()

    val playback: StateFlow<AssetAudioPlayer.State> = player.state

    init { reload() }

    /** Switches the course shown by the tab; a no-op when it is already loaded. */
    fun selectBook(book: SnBook) {
        if (book == _book.value && _load.value !is SpeakNowLoad.Failed) return
        player.stop()
        _book.value = book
        reload()
    }

    fun reload() {
        val book = _book.value
        loadJob?.cancel()
        _load.value = SpeakNowLoad.Loading
        loadJob = viewModelScope.launch {
            _load.value = try {
                SpeakNowLoad.Ready(book, repository.course(book))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("SpeakNowViewModel", "cannot load ${book.title}", e)
                SpeakNowLoad.Failed(book, e.message ?: e.javaClass.simpleName)
            }
        }
    }

    /** Player id of a track: prefixed with the book, since CD1_T02 exists in both courses. */
    fun playerId(track: SnTrack): String = "${_book.value.id}:${track.id}"

    fun toggleTrack(track: SnTrack) {
        val book = _book.value
        player.toggle(playerId(track)) { repository.openMedia(book, track.audio) }
    }

    fun setSpeed(speed: Float) = player.setSpeed(speed)

    fun stopAudio() = player.stop()

    override fun onCleared() {
        player.stop()
        super.onCleared()
    }
}
