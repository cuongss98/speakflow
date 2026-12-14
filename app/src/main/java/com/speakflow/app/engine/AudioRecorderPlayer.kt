package com.speakflow.app.engine

import android.annotation.SuppressLint
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.AudioTrack
import android.media.MediaRecorder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.sqrt

data class RecordedAudioStats(
    val pcmSamples: ShortArray,
    val durationMs: Long,
    val hesitationPercent: Int
)

/**
 * Captures 16kHz mono PCM audio for:
 * 1) Real-time waveform visualization
 * 2) Hesitation / pause ratio estimation
 * 3) Feeding on-device Sherpa-ONNX Whisper/Zipformer models
 * 4) Playing back the learner's own voice for side-by-side comparison
 */
class AudioRecorderPlayer(private val scope: CoroutineScope) {

    companion object {
        const val SAMPLE_RATE = 16_000
        /** Longest answer kept (the longest exercise is a 60 s talk). Beyond it the mic stays on but
         *  samples are dropped, so a forgotten recording cannot grow to tens of MB and minutes of decoding. */
        const val MAX_RECORDING_SEC = 120
        private const val SILENCE_RMS_THRESHOLD = 450.0
    }

    private val _amplitude = MutableStateFlow(0f)
    val amplitude: StateFlow<Float> = _amplitude.asStateFlow()

    private val _hasLastRecording = MutableStateFlow(false)
    val hasLastRecording: StateFlow<Boolean> = _hasLastRecording.asStateFlow()

    private val _isPlayingBack = MutableStateFlow(false)
    val isPlayingBack: StateFlow<Boolean> = _isPlayingBack.asStateFlow()

    private var recordJob: Job? = null
    private var playJob: Job? = null
    private var audioRecord: AudioRecord? = null
    private val recordLock = Any()
    @Volatile
    private var isRecordingActive = false
    private var lastPcm: ShortArray = ShortArray(0)
    private var startedAtMs: Long = 0L

    // Each recording gets its own synchronized list; the record loop captures it locally so a
    // stale loop can never write into a newer recording.
    @Volatile
    private var collectedChunks: MutableList<ShortArray> =
        java.util.Collections.synchronizedList(mutableListOf())

    @Volatile
    private var silentFrames = 0

    @Volatile
    private var totalFrames = 0

    @SuppressLint("MissingPermission")
    fun startRecording(): Boolean {
        stopPlayback()
        stopRecordingInternal()

        val minBuf = AudioRecord.getMinBufferSize(
            SAMPLE_RATE,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        if (minBuf <= 0) return false
        val recBufSize = (minBuf * 2).coerceAtLeast(SAMPLE_RATE / 2)

        val recorder = try {
            AudioRecord(
                MediaRecorder.AudioSource.VOICE_RECOGNITION,
                SAMPLE_RATE,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                recBufSize
            )
        } catch (_: Exception) {
            return false
        }

        if (recorder.state != AudioRecord.STATE_INITIALIZED) {
            recorder.release()
            return false
        }

        synchronized(recordLock) {
            audioRecord = recorder
            isRecordingActive = true
        }
        val chunks: MutableList<ShortArray> = java.util.Collections.synchronizedList(mutableListOf())
        collectedChunks = chunks
        silentFrames = 0
        totalFrames = 0
        startedAtMs = System.currentTimeMillis()
        try {
            recorder.startRecording()
        } catch (_: Exception) {
            synchronized(recordLock) {
                isRecordingActive = false
                audioRecord = null
            }
            recorder.release()
            return false
        }

        recordJob = scope.launch(Dispatchers.IO) {
            val buffer = ShortArray(1024)
            var storedSamples = 0L
            val maxSamples = MAX_RECORDING_SEC.toLong() * SAMPLE_RATE
            while (isActive && isRecordingActive) {
                val read = try {
                    if (!isRecordingActive) -1 else recorder.read(buffer, 0, buffer.size)
                } catch (_: Exception) {
                    -1
                }
                if (read > 0) {
                    if (storedSamples < maxSamples) {
                        chunks.add(buffer.copyOf(read))
                        storedSamples += read
                    }

                    var sumSq = 0.0
                    for (i in 0 until read) {
                        val v = buffer[i].toDouble()
                        sumSq += v * v
                    }
                    val rms = sqrt(sumSq / read)
                    totalFrames++
                    if (rms < SILENCE_RMS_THRESHOLD) silentFrames++
                    val normalized = (rms / 6000.0).toFloat().coerceIn(0f, 1f)
                    _amplitude.value = normalized
                } else if (read < 0) {
                    break
                }
            }
        }
        return true
    }

    fun stopRecording(): RecordedAudioStats {
        stopRecordingInternal()
        val wallDurationMs = (System.currentTimeMillis() - startedAtMs).coerceAtLeast(0L)
        val snapshot = synchronized(collectedChunks) { collectedChunks.toList() }
        val totalLen = snapshot.sumOf { it.size }
        val merged = ShortArray(totalLen)
        var offset = 0
        for (chunk in snapshot) {
            chunk.copyInto(merged, offset)
            offset += chunk.size
        }
        if (merged.isNotEmpty()) {
            lastPcm = merged
            _hasLastRecording.value = true
        }
        val sampleDurationMs = if (merged.isNotEmpty()) (merged.size * 1000L) / SAMPLE_RATE else 0L
        val durationMs = if (merged.isNotEmpty()) {
            maxOf(wallDurationMs, sampleDurationMs).coerceAtLeast(300L)
        } else {
            wallDurationMs
        }
        val hesitation = if (totalFrames > 0) {
            ((silentFrames.toFloat() / totalFrames) * 100f).toInt().coerceIn(0, 100)
        } else {
            15
        }
        _amplitude.value = 0f
        return RecordedAudioStats(merged, durationMs, hesitation)
    }

    fun playLastRecording() {
        if (lastPcm.isEmpty()) return
        stopPlayback()
        val samples = lastPcm
        val padFrames = (SAMPLE_RATE * 0.08f).toInt().coerceAtLeast(256)
        val padded = ShortArray(samples.size + padFrames) { i ->
            if (i < samples.size) samples[i] else 0
        }

        playJob = scope.launch(Dispatchers.IO) {
            _isPlayingBack.value = true
            val minBuf = AudioTrack.getMinBufferSize(
                SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            if (minBuf <= 0) {
                _isPlayingBack.value = false
                return@launch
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
                        .setSampleRate(SAMPLE_RATE)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(bufferSize)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()

            if (track.state != AudioTrack.STATE_INITIALIZED) {
                track.release()
                _isPlayingBack.value = false
                return@launch
            }

            try {
                track.setVolume(AudioTrack.getMaxVolume())
                track.play()
                var pos = 0
                val chunkSize = 1024
                while (isActive && pos < padded.size) {
                    val len = minOf(chunkSize, padded.size - pos)
                    val written = track.write(padded, pos, len, AudioTrack.WRITE_BLOCKING)
                    if (written < 0) break
                    pos += written
                }
                if (isActive) {
                    val totalFrames = padded.size
                    val expectedMs = (totalFrames * 1000L / SAMPLE_RATE).coerceAtLeast(200L)
                    val deadline = System.currentTimeMillis() + expectedMs + 1200L
                    var lastHead = -1
                    var stagnantSinceMs = System.currentTimeMillis()
                    while (isActive && System.currentTimeMillis() < deadline) {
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
                    track.stop()
                } else {
                    track.pause()
                    track.flush()
                    track.stop()
                }
            } catch (_: Exception) {
                // Ignore playback interruption
            } finally {
                track.release()
                _isPlayingBack.value = false
            }
        }
    }

    fun stopPlayback() {
        playJob?.cancel()
        playJob = null
        _isPlayingBack.value = false
    }

    private fun stopRecordingInternal() {
        val recorderToStop: AudioRecord?
        synchronized(recordLock) {
            isRecordingActive = false
            recorderToStop = audioRecord
            audioRecord = null
        }
        try {
            recorderToStop?.stop()
        } catch (_: Exception) {
        }
        recordJob?.cancel()
        recordJob = null
        try {
            recorderToStop?.release()
        } catch (_: Exception) {
        }
    }

    fun release() {
        stopPlayback()
        stopRecordingInternal()
    }
}
