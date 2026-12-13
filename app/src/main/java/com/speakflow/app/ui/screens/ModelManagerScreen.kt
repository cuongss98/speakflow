package com.speakflow.app.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.speakflow.app.data.model.OfflineModelPack
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.ScoreAmber
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.SpeakFlowViewModel
import java.util.Locale

@Composable
fun ModelManagerScreen(viewModel: SpeakFlowViewModel) {
    val packs by viewModel.modelPacks.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    val sttLabel by viewModel.speechEngine.activeEngineLabel.collectAsState()
    val ttsLabel by viewModel.ttsEngine.activeTtsLabel.collectAsState()
    val roleplayLabel by viewModel.roleplayEngine.activeModeLabel.collectAsState()
    val hw = viewModel.hardwareInfo

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri -> if (uri != null) viewModel.exportPersonalBackup(uri) }
    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri -> if (uri != null) viewModel.importPersonalBackup(uri) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Quản lý AI Offline", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Gói lõi đã sẵn sàng dùng offline ngay lập tức. Bạn có thể tải thêm các mô hình nâng cao (1 lần duy nhất qua Wi-Fi) để tăng độ chính xác và mở khóa AI chat tự do.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderSubtle)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Memory, contentDescription = null, tint = TealPrimary)
                        Spacer(Modifier.width(8.dp))
                        Text("Cấu hình thiết bị & Engine đang chạy", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                    Text(
                        text = String.format(
                            Locale.US,
                            "RAM: %.1f GB  ·  Bộ nhớ trống: %.1f GB",
                            hw.totalRamGb,
                            hw.availableStorageGb
                        ),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text("• STT hiện tại: $sttLabel", fontSize = 13.sp)
                    Text("• TTS hiện tại: $ttsLabel", fontSize = 13.sp)
                    OutlinedButton(
                        onClick = { viewModel.speakText("Hello! SpeakFlow offline voice is ready to practice with you.") },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("Nghe thử giọng TTS", fontSize = 12.sp)
                    }
                    Text("• Roleplay AI: $roleplayLabel", fontSize = 13.sp)

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (hw.supportsLocalLlm) ScoreGreenBg else ScoreAmberBg
                    ) {
                        Text(
                            text = if (hw.supportsLocalLlm) {
                                "Thiết bị đủ RAM (>= 6GB) để chạy Local LLM Gemma 2B offline mượt mà."
                            } else {
                                "Thiết bị RAM < 6GB: khuyên dùng chế độ Hybrid Nhẹ (Whisper + Smart Roleplay) để chạy nhanh & tiết kiệm pin."
                            },
                            fontSize = 12.sp,
                            color = if (hw.supportsLocalLlm) ScoreGreen else ScoreAmber,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        }

        items(packs, key = { it.id }) { pack ->
            ModelPackCard(
                pack = pack,
                deviceSupportsRam = hw.totalRamGb >= (pack.minRamGb - 0.5),
                onDownload = { viewModel.downloadModelPack(pack.id) },
                onDelete = { viewModel.deleteModelPack(pack.id) },
                onImport = { uri -> viewModel.importModelPack(pack.id, uri) }
            )
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderSubtle)
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Sao lưu dữ liệu cá nhân (Offline JSON)", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "Xuất toàn bộ tiến độ học, sổ lỗi phát âm và các kịch bản bạn tự tạo ra file JSON ở vị trí bạn chọn, hoặc khôi phục từ file đã xuất trước đó.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { exportLauncher.launch("speakflow_personal_backup.json") }) {
                            Text("Xuất sao lưu", fontSize = 13.sp)
                        }
                        OutlinedButton(onClick = { importLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) }) {
                            Text("Khôi phục", fontSize = 13.sp)
                        }
                    }
                    if (!uiState.backupMessage.isNullOrBlank()) {
                        Text(uiState.backupMessage.orEmpty(), fontSize = 12.sp, color = TealPrimary)
                    }
                }
            }
        }
    }
}

@Composable
private fun ModelPackCard(
    pack: OfflineModelPack,
    deviceSupportsRam: Boolean,
    onDownload: () -> Unit,
    onDelete: () -> Unit,
    onImport: (android.net.Uri) -> Unit
) {
    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri -> if (uri != null) onImport(uri) }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(pack.category.labelVi, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = TealPrimary)
                Text("${pack.sizeMb} MB · RAM >= ${pack.minRamGb}GB", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Spacer(Modifier.height(4.dp))
            Text(pack.name, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(pack.descriptionVi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

            if (pack.isDownloading) {
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { pack.progress },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (!pack.statusMessage.isNullOrBlank()) {
                Spacer(Modifier.height(6.dp))
                Text(pack.statusMessage, fontSize = 12.sp, color = TealPrimary)
            }

            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                if (pack.isDownloaded) {
                    Surface(shape = RoundedCornerShape(8.dp), color = ScoreGreenBg) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = ScoreGreen, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Đã cài offline", color = ScoreGreen, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    OutlinedButton(onClick = onDelete) {
                        Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Xóa gói", fontSize = 12.sp)
                    }
                } else if (pack.requiresManualImport) {
                    Button(
                        onClick = { importLauncher.launch(arrayOf("*/*")) },
                        enabled = !pack.isDownloading
                    ) {
                        Text(if (pack.isDownloading) "Đang chép..." else "Chọn file đã tải", fontSize = 13.sp)
                    }
                } else {
                    Button(
                        onClick = onDownload,
                        enabled = !pack.isDownloading && pack.supported
                    ) {
                        Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (pack.isDownloading) "Đang tải..." else "Tải về dùng Offline",
                            fontSize = 13.sp
                        )
                    }
                    if (!deviceSupportsRam) {
                        Text("RAM thấp", fontSize = 11.sp, color = ScoreAmber)
                    }
                }
            }
        }
    }
}
