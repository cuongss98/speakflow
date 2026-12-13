package com.speakflow.app.engine

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.core.content.FileProvider
import com.speakflow.app.BuildConfig
import com.speakflow.app.data.model.RemoteAppVersion
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

enum class UpdatePhase {
    IDLE,
    CHECKING,
    UP_TO_DATE,
    UPDATE_AVAILABLE,
    DOWNLOADING,
    READY_TO_INSTALL,
    ERROR
}

data class AppUpdateUiState(
    val phase: UpdatePhase = UpdatePhase.IDLE,
    val localVersionCode: Int = BuildConfig.VERSION_CODE,
    val localVersionName: String = BuildConfig.VERSION_NAME,
    val remoteVersion: RemoteAppVersion? = null,
    val downloadProgress: Float = 0f,
    val downloadedMb: Long = 0L,
    val totalMb: Long = 0L,
    val downloadedApkPath: String? = null,
    val statusMessage: String? = null
)

private val updateJson = Json { ignoreUnknownKeys = true }

internal fun normalizeVersionName(raw: String): String =
    raw.trim().substringBefore("-").trim()

internal fun isUpdateAvailable(
    localVersionCode: Int,
    localVersionName: String,
    remote: RemoteAppVersion
): Boolean {
    return remote.versionCode != localVersionCode ||
        normalizeVersionName(remote.versionName) != normalizeVersionName(localVersionName)
}

internal fun isValidApkHeader(firstBytes: ByteArray): Boolean =
    firstBytes.size >= 2 && firstBytes[0] == 0x50.toByte() && firstBytes[1] == 0x4B.toByte()

internal fun parseRemoteVersion(jsonText: String): RemoteAppVersion =
    updateJson.decodeFromString<RemoteAppVersion>(jsonText)

/**
 * Checks root version.json on the `master` branch and downloads + triggers installation
 * of app-debug.apk (stored via Git LFS media URL) when the remote version differs.
 */
class AppUpdateManager(private val context: Context) {

    private val _state = MutableStateFlow(AppUpdateUiState())
    val state: StateFlow<AppUpdateUiState> = _state.asStateFlow()

    private fun updateFile(): File = File(File(context.cacheDir, "updates"), "speakflow-update.apk")

    suspend fun checkForUpdate() = withContext(Dispatchers.IO) {
        if (_state.value.phase == UpdatePhase.DOWNLOADING) return@withContext
        _state.update {
            it.copy(
                phase = UpdatePhase.CHECKING,
                statusMessage = "Đang kiểm tra phiên bản trên nhánh master..."
            )
        }
        try {
            val checkUrl = "${RemoteAppVersion.MASTER_VERSION_URL}?t=${System.currentTimeMillis()}"
            val conn = openFollowingRedirects(checkUrl)
            val code = conn.responseCode
            if (code == 404) {
                conn.disconnect()
                _state.update {
                    it.copy(
                        phase = UpdatePhase.ERROR,
                        statusMessage = "Chưa tìm thấy file version.json trên nhánh master. Hãy đồng bộ mã nguồn mới lên nhánh master trước."
                    )
                }
                return@withContext
            }
            if (code !in 200..299) {
                conn.disconnect()
                throw IllegalStateException("HTTP $code khi kiểm tra version.json")
            }

            val body = conn.inputStream.bufferedReader().use { it.readText() }
            conn.disconnect()
            val remote = parseRemoteVersion(body)
            val localCode = _state.value.localVersionCode
            val localName = _state.value.localVersionName
            val available = isUpdateAvailable(localCode, localName, remote)

            if (available) {
                _state.update {
                    it.copy(
                        phase = UpdatePhase.UPDATE_AVAILABLE,
                        remoteVersion = remote,
                        downloadProgress = 0f,
                        downloadedMb = 0L,
                        totalMb = 0L,
                        statusMessage = "Có phiên bản mới v${normalizeVersionName(remote.versionName)} (build ${remote.versionCode}) trên nhánh master."
                    )
                }
            } else {
                _state.update {
                    it.copy(
                        phase = UpdatePhase.UP_TO_DATE,
                        remoteVersion = remote,
                        statusMessage = "Ứng dụng đang ở phiên bản mới nhất trên nhánh master."
                    )
                }
            }
        } catch (e: Exception) {
            _state.update {
                it.copy(
                    phase = UpdatePhase.ERROR,
                    statusMessage = "Không kiểm tra được cập nhật (${e.message ?: "lỗi kết nối"})."
                )
            }
        }
    }

    suspend fun downloadUpdate() = withContext(Dispatchers.IO) {
        if (_state.value.phase == UpdatePhase.DOWNLOADING) return@withContext
        val remote = _state.value.remoteVersion
        val downloadUrl = remote?.apkUrl?.takeIf { it.isNotBlank() } ?: RemoteAppVersion.DEFAULT_MASTER_APK_URL
        val targetFile = updateFile()
        targetFile.parentFile?.mkdirs()
        val tempFile = File(targetFile.parentFile, "${targetFile.name}.part")

        _state.update {
            it.copy(
                phase = UpdatePhase.DOWNLOADING,
                downloadProgress = 0f,
                downloadedMb = 0L,
                totalMb = 0L,
                statusMessage = "Đang kết nối tải APK từ nhánh master..."
            )
        }

        try {
            val conn = openFollowingRedirects(downloadUrl, readTimeoutMs = 60_000)
            val code = conn.responseCode
            if (code !in 200..299) {
                conn.disconnect()
                throw IllegalStateException("HTTP $code khi tải APK từ nhánh master")
            }

            val totalBytes = conn.contentLengthLong
            val totalMb = if (totalBytes > 0L) (totalBytes / (1024L * 1024L)).coerceAtLeast(1L) else 0L
            var downloaded = 0L
            var firstHeader = ByteArray(0)

            conn.inputStream.use { input ->
                FileOutputStream(tempFile).use { output ->
                    val buffer = ByteArray(32 * 1024)
                    var read: Int
                    while (input.read(buffer).also { read = it } != -1) {
                        if (firstHeader.isEmpty() && read > 0) {
                            firstHeader = buffer.copyOf(minOf(4, read))
                            if (!isValidApkHeader(firstHeader)) {
                                throw IllegalStateException("File tải về không phải APK hợp lệ (kiểm tra link Git LFS)")
                            }
                        }
                        output.write(buffer, 0, read)
                        downloaded += read
                        val dlMb = downloaded / (1024L * 1024L)
                        val pct = if (totalBytes > 0L) {
                            (downloaded.toFloat() / totalBytes.toFloat()).coerceIn(0f, 0.99f)
                        } else {
                            0.5f
                        }
                        _state.update {
                            it.copy(
                                phase = UpdatePhase.DOWNLOADING,
                                downloadProgress = pct,
                                downloadedMb = dlMb,
                                totalMb = totalMb,
                                statusMessage = if (totalMb > 0L) {
                                    "Đang tải $dlMb / $totalMb MB..."
                                } else {
                                    "Đang tải $dlMb MB..."
                                }
                            )
                        }
                    }
                }
            }
            conn.disconnect()

            if (totalBytes > 0L && downloaded != totalBytes) {
                throw IllegalStateException("Tải chưa hoàn tất ($downloaded/$totalBytes byte)")
            }
            if (tempFile.length() < 1_000_000L || !isValidApkHeader(firstHeader)) {
                throw IllegalStateException("File APK tải về bị lỗi hoặc không hợp lệ")
            }

            if (targetFile.exists()) targetFile.delete()
            if (!tempFile.renameTo(targetFile)) {
                throw IllegalStateException("Không thể lưu file APK cập nhật vào bộ nhớ tạm")
            }

            _state.update {
                it.copy(
                    phase = UpdatePhase.READY_TO_INSTALL,
                    downloadProgress = 1f,
                    downloadedApkPath = targetFile.absolutePath,
                    statusMessage = "Đã tải xong APK! Bấm 'Cài đặt APK ngay' để nâng cấp ứng dụng."
                )
            }
        } catch (e: Exception) {
            tempFile.delete()
            _state.update {
                it.copy(
                    phase = UpdatePhase.ERROR,
                    downloadProgress = 0f,
                    statusMessage = "Tải bản cập nhật thất bại: ${e.message ?: "lỗi mạng"}"
                )
            }
        }
    }

    fun installDownloadedApk(): Boolean {
        val apkFile = updateFile()
        if (!apkFile.exists()) {
            _state.update {
                it.copy(
                    phase = UpdatePhase.ERROR,
                    statusMessage = "Không tìm thấy file APK vừa tải. Hãy tải lại."
                )
            }
            return false
        }

        if (!context.packageManager.canRequestPackageInstalls()) {
            val permIntent = Intent(
                Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:${context.packageName}")
            ).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(permIntent)
            _state.update {
                it.copy(
                    statusMessage = "Hãy bật 'Cho phép từ nguồn này' trong Cài đặt, rồi quay lại bấm 'Cài đặt APK ngay'."
                )
            }
            return false
        }

        val apkUri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            apkFile
        )
        val installIntent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(apkUri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(installIntent)
        return true
    }

    private fun openFollowingRedirects(
        urlString: String,
        maxRedirects: Int = 6,
        readTimeoutMs: Int = 20_000
    ): HttpURLConnection {
        var currentUrl = urlString
        repeat(maxRedirects + 1) {
            val conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000
                readTimeout = readTimeoutMs
                instanceFollowRedirects = false
                setRequestProperty("Accept", "*/*")
                setRequestProperty("User-Agent", "SpeakFlow-Android-Updater")
            }
            conn.connect()
            val code = conn.responseCode
            if (code == HttpURLConnection.HTTP_MOVED_PERM ||
                code == HttpURLConnection.HTTP_MOVED_TEMP ||
                code == HttpURLConnection.HTTP_SEE_OTHER ||
                code == 307 ||
                code == 308
            ) {
                val location = conn.getHeaderField("Location")
                conn.disconnect()
                if (location.isNullOrBlank()) {
                    throw IllegalStateException("Redirect $code thiếu Location header")
                }
                currentUrl = URL(URL(currentUrl), location).toString()
            } else {
                return conn
            }
        }
        throw IllegalStateException("Quá nhiều lần chuyển hướng HTTP")
    }
}
