package com.speakflow.app.data.repository

import android.app.ActivityManager
import android.content.Context
import com.speakflow.app.data.model.ModelPackCategory
import com.speakflow.app.data.model.OfflineModelPack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

data class DeviceHardwareInfo(
    val totalRamGb: Double,
    val availableStorageGb: Double,
    val supportsLocalLlm: Boolean
)

/**
 * Manages optional offline AI model packs (Sherpa-ONNX Whisper, Piper TTS, MediaPipe Local LLM).
 * Downloads directly into app-private filesDir/models/ with live progress updates.
 */
class ModelManagerRepository(private val context: Context) {

    private val _packs = MutableStateFlow(initialCatalog())
    val packs: StateFlow<List<OfflineModelPack>> = _packs.asStateFlow()

    init {
        refreshDownloadStates()
    }

    fun getDeviceHardwareInfo(): DeviceHardwareInfo {
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        am.getMemoryInfo(memInfo)
        val totalRamGb = memInfo.totalMem / (1024.0 * 1024.0 * 1024.0)
        val availStorageGb = context.filesDir.usableSpace / (1024.0 * 1024.0 * 1024.0)
        return DeviceHardwareInfo(
            totalRamGb = totalRamGb,
            availableStorageGb = availStorageGb,
            supportsLocalLlm = totalRamGb >= 5.5
        )
    }

    fun refreshDownloadStates() {
        _packs.update { list ->
            list.map { pack ->
                val targetFile = resolvePackFile(pack)
                pack.copy(
                    isDownloaded = targetFile.exists() && targetFile.length() > 1024L,
                    progress = if (targetFile.exists()) 1f else 0f
                )
            }
        }
    }

    suspend fun downloadPack(packId: String) = withContext(Dispatchers.IO) {
        val pack = _packs.value.find { it.id == packId } ?: return@withContext
        val targetFile = resolvePackFile(pack)
        targetFile.parentFile?.mkdirs()

        updatePack(packId) {
            it.copy(isDownloading = true, progress = 0f, statusMessage = "Đang kết nối máy chủ tải mô hình...")
        }

        val tempFile = File(targetFile.parentFile, "${pack.fileName}.part")
        try {
            val connection = (URL(pack.downloadUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000
                readTimeout = 30_000
                instanceFollowRedirects = true
            }
            connection.connect()
            val code = connection.responseCode
            if (code !in 200..299) {
                throw IllegalStateException("HTTP $code — Bạn cũng có thể chép thủ công file ${pack.fileName} vào thư mục ${targetFile.parent}")
            }

            val totalBytes = connection.contentLengthLong.coerceAtLeast(1L)
            connection.inputStream.use { input ->
                FileOutputStream(tempFile).use { output ->
                    val buffer = ByteArray(16 * 1024)
                    var downloaded = 0L
                    var read: Int
                    while (input.read(buffer).also { read = it } != -1) {
                        output.write(buffer, 0, read)
                        downloaded += read
                        val pct = (downloaded.toFloat() / totalBytes.toFloat()).coerceIn(0f, 0.99f)
                        updatePack(packId) {
                            it.copy(
                                isDownloading = true,
                                progress = pct,
                                statusMessage = "Đang tải ${(downloaded / (1024 * 1024))} / ${pack.sizeMb} MB..."
                            )
                        }
                    }
                }
            }
            if (targetFile.exists()) targetFile.delete()
            tempFile.renameTo(targetFile)

            updatePack(packId) {
                it.copy(
                    isDownloaded = true,
                    isDownloading = false,
                    progress = 1f,
                    statusMessage = "Đã tải xong — sẵn sàng chạy 100% offline!"
                )
            }
        } catch (e: Exception) {
            tempFile.delete()
            updatePack(packId) {
                it.copy(
                    isDownloading = false,
                    progress = 0f,
                    statusMessage = "Không tải được (${e.message ?: "lỗi mạng"}). App vẫn chạy offline bình thường bằng gói lõi!"
                )
            }
        }
    }

    fun deletePack(packId: String) {
        val pack = _packs.value.find { it.id == packId } ?: return
        val file = resolvePackFile(pack)
        if (file.exists()) file.delete()
        updatePack(packId) {
            it.copy(isDownloaded = false, isDownloading = false, progress = 0f, statusMessage = "Đã xóa để giải phóng bộ nhớ.")
        }
    }

    private fun resolvePackFile(pack: OfflineModelPack): File {
        val subDir = when (pack.category) {
            ModelPackCategory.STT_OFFLINE -> "models/stt"
            ModelPackCategory.TTS_NATURAL -> "models/tts"
            ModelPackCategory.LLM_ROLEPLAY -> "models/llm"
        }
        return File(File(context.filesDir, subDir), pack.fileName)
    }

    private fun updatePack(packId: String, transform: (OfflineModelPack) -> OfflineModelPack) {
        _packs.update { list ->
            list.map { if (it.id == packId) transform(it) else it }
        }
    }

    private fun initialCatalog(): List<OfflineModelPack> = listOf(
        OfflineModelPack(
            id = "stt_whisper_tiny_en",
            name = "Sherpa-ONNX Whisper Tiny (EN)",
            category = ModelPackCategory.STT_OFFLINE,
            sizeMb = 115,
            minRamGb = 3,
            descriptionVi = "Nhận diện giọng tiếng Anh cực chuẩn khi không có mạng, bắt tốt cả phát âm chưa chuẩn của người Việt.",
            downloadUrl = "https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-whisper-tiny.en.tar.bz2",
            fileName = "sherpa-onnx-whisper-tiny.en.tar.bz2"
        ),
        OfflineModelPack(
            id = "tts_piper_us_amy",
            name = "Piper Neural Voice (US - Amy)",
            category = ModelPackCategory.TTS_NATURAL,
            sizeMb = 64,
            minRamGb = 3,
            descriptionVi = "Giọng nữ Anh-Mỹ tự nhiên, mượt mà, đọc nối âm rõ ràng hơn TTS mặc định.",
            downloadUrl = "https://github.com/k2-fsa/sherpa-onnx/releases/download/tts-models/vits-piper-en_US-amy-medium.tar.bz2",
            fileName = "vits-piper-en_US-amy-medium.tar.bz2"
        ),
        OfflineModelPack(
            id = "llm_gemma_2b_int4",
            name = "Gemma 2B Instruct (MediaPipe .task)",
            category = ModelPackCategory.LLM_ROLEPLAY,
            sizeMb = 1480,
            minRamGb = 6,
            descriptionVi = "Mở khóa chế độ nhập vai tự do 100% offline không giới hạn kịch bản & gợi ý viết lại câu tự nhiên theo ngữ cảnh (khuyên dùng RAM >= 6GB).",
            downloadUrl = "https://huggingface.co/litert-community/Gemma2-2B-IT/resolve/main/gemma2-2b-it-cpu-int4.task",
            fileName = "gemma2-2b-it-cpu-int4.task"
        )
    )
}
