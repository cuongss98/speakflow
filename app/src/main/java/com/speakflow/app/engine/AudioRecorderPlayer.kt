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
    fun startRecording() {
        stopPlayback()
        stopRecordingInternal()

        val minBuf = AudioRecord.getMinBufferSize(
            SAMPLE_RATE,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(SAMPLE_RATE / 5)

        val recorder = try {
            AudioRecord(
                MediaRecorder.AudioSource.VOICE_RECOGNITION,
                SAMPLE_RATE,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                minBuf * 2
            )
        } catch (_: Exception) {
            return
        }

        if (recorder.state != AudioRecord.STATE_INITIALIZED) {
            recorder.release()
            return
        }

        audioRecord = recorder
        val chunks: MutableList<ShortArray> = java.util.Collections.synchronizedList(mutableListOf())
        collectedChunks = chunks
        silentFrames = 0
        totalFrames = 0
        startedAtMs = System.currentTimeMillis()
        recorder.startRecording()

        recordJob = scope.launch(Dispatchers.IO) {
            val buffer = ShortArray(1024)
            while (isActive && recorder.recordingState == AudioRecord.RECORDSTATE_RECORDING) {
                val read = recorder.read(buffer, 0, buffer.size)
                if (read > 0) {
                    val copy = buffer.copyOf(read)
                    chunks.add(copy)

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
                }
            }
        }
    }

    fun stopRecording(): RecordedAudioStats {
        stopRecordingInternal()
        val durationMs = (System.currentTimeMillis() - startedAtMs).coerceAtLeast(0L)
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

        playJob = scope.launch(Dispatchers.IO) {
            _isPlayingBack.value = true
            val minBuf = AudioTrack.getMinBufferSize(
                SAMPLE_RATE,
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
                        .setSampleRate(SAMPLE_RATE)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(minBuf)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()

            try {
                track.play()
                var pos = 0
                val chunkSize = 1024
                while (isActive && pos < samples.size) {
                    val len = minOf(chunkSize, samples.size - pos)
                    track.write(samples, pos, len)
                    pos += len
                }
                track.stop()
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
        recordJob?.cancel()
        recordJob = null
        try {
            audioRecord?.stop()
        } catch (_: Exception) {
        }
        audioRecord?.release()
        audioRecord = null
    }

    fun release() {
        stopPlayback()
        stopRecordingInternal()
    }
}
