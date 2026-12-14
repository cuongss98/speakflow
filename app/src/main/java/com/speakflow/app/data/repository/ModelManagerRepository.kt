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
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream
import java.io.BufferedInputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.ConcurrentHashMap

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

    /** Packs being downloaded / imported: a second tap would write the same .part file. */
    private val busyPacks: MutableSet<String> = ConcurrentHashMap.newKeySet()

    init {
        deleteLeftovers()
        refreshDownloadStates()
    }

    /**
     * Removes what an interrupted download or extraction left behind (the process was killed):
     * "*.part" files (up to 1.5 GB each) and ".extract_*" staging folders. The engines search
     * models/stt and models/tts recursively, so a half-extracted staging folder could otherwise
     * be loaded as a model.
     */
    private fun deleteLeftovers() {
        val root = File(context.filesDir, "models")
        root.listFiles()?.filter { it.isDirectory }?.forEach { dir ->
            dir.listFiles()?.forEach { f ->
                if (f.name.endsWith(".part") || (f.isDirectory && f.name.startsWith(".extract_"))) f.deleteRecursively()
            }
        }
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
                val complete = isPackInstalled(pack)
                pack.copy(
                    isDownloaded = complete,
                    progress = if (complete) 1f else 0f
                )
            }
        }
    }

    private fun isPackInstalled(pack: OfflineModelPack): Boolean {
        if (pack.fileName.endsWith(".tar.bz2")) {
            val dir = resolveExtractedDir(pack)
            return dir.exists() && dir.walkTopDown().any { it.isFile && it.name.endsWith(".onnx") }
        }
        val targetFile = resolvePackFile(pack)
        return targetFile.exists() &&
            targetFile.length() >= pack.sizeMb * 1024L * 1024L * 8L / 10L
    }

    suspend fun downloadPack(packId: String) = withContext(Dispatchers.IO) {
        if (!busyPacks.add(packId)) return@withContext
        try {
            downloadPackLocked(packId)
        } finally {
            busyPacks.remove(packId)
        }
    }

    private fun downloadPackLocked(packId: String) {
        val pack = _packs.value.find { it.id == packId } ?: return
        val targetFile = resolvePackFile(pack)
        targetFile.parentFile?.mkdirs()

        updatePack(packId) {
            it.copy(isDownloading = true, progress = 0f, statusMessage = "Đang kết nối máy chủ tải mô hình...")
        }

        val tempFile = File(targetFile.parentFile, "${pack.fileName}.part")
        try {
            // A .tar.bz2 needs room for the archive and its extracted files at the same time.
            val neededMb = pack.sizeMb * (if (pack.fileName.endsWith(".tar.bz2")) 3L else 1L) + 50L
            val freeMb = (targetFile.parentFile ?: context.filesDir).usableSpace / (1024L * 1024L)
            if (freeMb < neededMb) {
                throw IllegalStateException("Không đủ bộ nhớ trống: cần khoảng $neededMb MB, máy còn $freeMb MB")
            }
            val connection = (URL(pack.downloadUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000
                readTimeout = 30_000
                instanceFollowRedirects = true
            }
            connection.connect()
            val code = connection.responseCode
            if (code == 401 || code == 403) {
                throw IllegalStateException("HTTP $code — nguồn tải yêu cầu đăng nhập/chấp nhận giấy phép. Hãy tải thủ công file ${pack.fileName} vào ${targetFile.parent}")
            }
            if (code !in 200..299) {
                throw IllegalStateException("HTTP $code — Bạn cũng có thể chép thủ công file ${pack.fileName} vào thư mục ${targetFile.parent}")
            }

            val reportedBytes = connection.contentLengthLong
            // the catalog size stands in when the server sends no Content-Length
            val totalBytes = if (reportedBytes > 0) reportedBytes else (pack.sizeMb * 1024L * 1024L).coerceAtLeast(1L)
            var downloadedTotal = 0L
            var shownPercent = -1
            connection.inputStream.use { input ->
                FileOutputStream(tempFile).use { output ->
                    val buffer = ByteArray(16 * 1024)
                    var downloaded = 0L
                    var read: Int
                    while (input.read(buffer).also { read = it } != -1) {
                        output.write(buffer, 0, read)
                        downloaded += read
                        downloadedTotal = downloaded
                        val pct = (downloaded.toFloat() / totalBytes.toFloat()).coerceIn(0f, 0.99f)
                        // one state update per percent instead of per 16 KB chunk (~100k for 1.5 GB)
                        val percent = (pct * 100).toInt()
                        if (percent == shownPercent) continue
                        shownPercent = percent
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
            if (reportedBytes > 0 && downloadedTotal != reportedBytes) {
                throw IllegalStateException("File tải về bị thiếu ($downloadedTotal/$reportedBytes byte)")
            }

            if (pack.fileName.endsWith(".tar.bz2")) {
                updatePack(packId) {
                    it.copy(isDownloading = true, progress = 0.96f, statusMessage = "Đang giải nén mô hình ONNX...")
                }
                val destParent = targetFile.parentFile ?: context.filesDir
                val stagingDir = File(destParent, ".extract_${pack.id}")
                try {
                    stagingDir.deleteRecursively()
                    extractTarBz2(tempFile, stagingDir)
                    // Only publish the extracted files once the whole archive is unpacked.
                    resolveExtractedDir(pack).deleteRecursively()
                    stagingDir.listFiles()?.forEach { child ->
                        val dest = File(destParent, child.name)
                        if (dest.exists()) dest.deleteRecursively()
                        if (!child.renameTo(dest)) {
                            throw IllegalStateException("Không thể lưu mô hình vào ${destParent.name}")
                        }
                    }
                } catch (t: Throwable) {
                    resolveExtractedDir(pack).deleteRecursively()
                    throw t
                } finally {
                    stagingDir.deleteRecursively()
                }
                tempFile.delete()
                if (!isPackInstalled(pack)) {
                    throw IllegalStateException("Giải nén xong nhưng không tìm thấy file .onnx")
                }
            } else {
                if (targetFile.exists()) targetFile.delete()
                if (!tempFile.renameTo(targetFile)) {
                    throw IllegalStateException("Không thể lưu file mô hình vào ${targetFile.parent}")
                }
            }

            updatePack(packId) {
                it.copy(
                    isDownloaded = true,
                    isDownloading = false,
                    progress = 1f,
                    statusMessage = "Đã cài xong — sẵn sàng chạy 100% offline!"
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
        if (pack.fileName.endsWith(".tar.bz2")) {
            resolveExtractedDir(pack).deleteRecursively()
        }
        val file = resolvePackFile(pack)
        if (file.exists()) file.delete()
        updatePack(packId) {
            it.copy(isDownloaded = false, isDownloading = false, progress = 0f, statusMessage = "Đã xóa để giải phóng bộ nhớ.")
        }
    }

    private fun resolveExtractedDir(pack: OfflineModelPack): File {
        val subDir = when (pack.category) {
            ModelPackCategory.STT_OFFLINE -> "models/stt"
            ModelPackCategory.TTS_NATURAL -> "models/tts"
            ModelPackCategory.LLM_ROLEPLAY -> "models/llm"
        }
        val folderName = pack.fileName.removeSuffix(".tar.bz2")
        return File(File(context.filesDir, subDir), folderName)
    }

    private fun extractTarBz2(archiveFile: File, destDir: File) {
        destDir.mkdirs()
        val destCanonical = destDir.canonicalPath
        FileInputStream(archiveFile).use { fis ->
            BufferedInputStream(fis).use { bis ->
                BZip2CompressorInputStream(bis).use { bzIn ->
                    TarArchiveInputStream(bzIn).use { tarIn ->
                        var entry = tarIn.nextEntry
                        val buffer = ByteArray(16 * 1024)
                        while (entry != null) {
                            val outFile = File(destDir, entry.name)
                            val outCanonical = outFile.canonicalPath
                            if (!outCanonical.startsWith(destCanonical + File.separator) && outCanonical != destCanonical) {
                                throw SecurityException("Unsafe archive entry: ${entry.name}")
                            }
                            if (entry.isSymbolicLink || entry.isLink) {
                                // model packs need no links; writing one as an empty file would break a model
                                entry = tarIn.nextEntry
                                continue
                            }
                            if (entry.isDirectory) {
                                outFile.mkdirs()
                            } else {
                                outFile.parentFile?.mkdirs()
                                FileOutputStream(outFile).use { fos ->
                                    var read: Int
                                    while (tarIn.read(buffer).also { read = it } != -1) {
                                        fos.write(buffer, 0, read)
                                    }
                                }
                            }
                            entry = tarIn.nextEntry
                        }
                    }
                }
            }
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
            descriptionVi = "Nhận diện giọng tiếng Anh 100% offline bằng Whisper ONNX (tự tải & giải nén ngay trong app, không cần mạng sau khi cài).",
            downloadUrl = "https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-whisper-tiny.en.tar.bz2",
            fileName = "sherpa-onnx-whisper-tiny.en.tar.bz2",
            supported = true
        ),
        OfflineModelPack(
            id = "tts_piper_us_amy",
            name = "Piper Neural Voice (US - Amy)",
            category = ModelPackCategory.TTS_NATURAL,
            sizeMb = 64,
            minRamGb = 3,
            descriptionVi = "Giọng đọc bản xứ Anh-Mỹ tự nhiên bằng Piper VITS ONNX, chạy 100% offline thay cho TTS mặc định.",
            downloadUrl = "https://github.com/k2-fsa/sherpa-onnx/releases/download/tts-models/vits-piper-en_US-amy-medium.tar.bz2",
            fileName = "vits-piper-en_US-amy-medium.tar.bz2",
            supported = true
        ),
        OfflineModelPack(
            id = "llm_qwen25_15b_q8",
            name = "Qwen 2.5 1.5B Instruct (MediaPipe .task)",
            category = ModelPackCategory.LLM_ROLEPLAY,
            sizeMb = 1524,
            minRamGb = 4,
            descriptionVi = "Mô hình chat offline, tải trực tiếp không cần đăng nhập. Dùng cho nhập vai tự do và gợi ý viết lại câu (khuyên dùng RAM >= 4GB).",
            downloadUrl = "https://huggingface.co/litert-community/Qwen2.5-1.5B-Instruct/resolve/main/Qwen2.5-1.5B-Instruct_multi-prefill-seq_q8_ekv1280.task",
            fileName = "Qwen2.5-1.5B-Instruct_multi-prefill-seq_q8_ekv1280.task"
        ),
        OfflineModelPack(
            id = "llm_qwen25_05b_q8",
            name = "Qwen 2.5 0.5B Instruct (nhẹ, MediaPipe .task)",
            category = ModelPackCategory.LLM_ROLEPLAY,
            sizeMb = 521,
            minRamGb = 3,
            descriptionVi = "Bản nhỏ cho máy RAM thấp, tải trực tiếp không cần đăng nhập. Chất lượng trả lời thấp hơn bản 1.5B.",
            downloadUrl = "https://huggingface.co/litert-community/Qwen2.5-0.5B-Instruct/resolve/main/Qwen2.5-0.5B-Instruct_multi-prefill-seq_q8_ekv1280.task",
            fileName = "Qwen2.5-0.5B-Instruct_multi-prefill-seq_q8_ekv1280.task"
        ),
        OfflineModelPack(
            id = "llm_gemma_2b_q8",
            name = "Gemma 2 2B Instruct (MediaPipe .task)",
            category = ModelPackCategory.LLM_ROLEPLAY,
            sizeMb = 2000,
            minRamGb = 6,
            descriptionVi = "Hugging Face yêu cầu đăng nhập và chấp nhận giấy phép Gemma nên không tải trực tiếp được. Hãy tải file Gemma2-2B-IT_multi-prefill-seq_q8_ekv1280.task từ trang litert-community/Gemma2-2B-IT trên máy tính, chép sang điện thoại rồi bấm \"Chọn file đã tải\".",
            downloadUrl = "",
            fileName = "Gemma2-2B-IT_multi-prefill-seq_q8_ekv1280.task",
            requiresManualImport = true
        )
    )

    /** Copies a user-picked file into the pack's folder (for gated models). */
    suspend fun importPack(packId: String, source: android.net.Uri) = withContext(Dispatchers.IO) {
        if (!busyPacks.add(packId)) return@withContext
        try {
            importPackLocked(packId, source)
        } finally {
            busyPacks.remove(packId)
        }
    }

    private fun importPackLocked(packId: String, source: android.net.Uri) {
        val pack = _packs.value.find { it.id == packId } ?: return
        val targetFile = resolvePackFile(pack)
        targetFile.parentFile?.mkdirs()
        val tempFile = File(targetFile.parentFile, "${pack.fileName}.part")
        updatePack(packId) { it.copy(isDownloading = true, progress = 0f, statusMessage = "Đang chép file mô hình...") }
        try {
            val input = context.contentResolver.openInputStream(source)
                ?: throw IllegalStateException("Không mở được file đã chọn")
            input.use { src -> FileOutputStream(tempFile).use { dst -> src.copyTo(dst) } }
            val minBytes = pack.sizeMb * 1024L * 1024L * 8L / 10L
            if (tempFile.length() < minBytes) {
                throw IllegalStateException("File quá nhỏ (${tempFile.length() / (1024 * 1024)} MB), có thể không đúng mô hình")
            }
            if (targetFile.exists()) targetFile.delete()
            if (!tempFile.renameTo(targetFile)) throw IllegalStateException("Không thể lưu file mô hình")
            updatePack(packId) {
                it.copy(isDownloaded = true, isDownloading = false, progress = 1f, statusMessage = "Đã nhập xong — sẵn sàng chạy offline!")
            }
        } catch (e: Exception) {
            tempFile.delete()
            updatePack(packId) {
                it.copy(isDownloading = false, progress = 0f, statusMessage = "Không nhập được: ${e.message ?: "lỗi không rõ"}")
            }
        }
    }
}
