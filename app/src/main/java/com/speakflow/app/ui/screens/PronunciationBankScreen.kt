package com.speakflow.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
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
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.speakflow.app.data.model.TroubleWord
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.ScoreRedBg
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.SpeakFlowViewModel

private val starterTrickyWords = listOf(
    // Office & Daily
    TroubleWord("schedule", "/ˈskedʒuːl/", "Anh-Mỹ đọc là /skedʒ-uːl/, nhấn âm 1; chú ý âm /dʒ/ tròn môi.", 0),
    TroubleWord("colleague", "/ˈkɑːliːɡ/", "Nhấn âm 1 (CO-league), không đọc thành /kəˈliːdʒ/ (college).", 0),
    TroubleWord("comfortable", "/ˈkʌmftərbəl/", "Chỉ đọc 3 âm tiết (COMF-ter-ble), không đọc 4 âm tiết tách rời.", 0),
    TroubleWord("receipt", "/rɪˈsiːt/", "Chữ \"p\" hoàn toàn câm! Đọc là /rɪˈsiːt/, nhấn âm 2.", 0),
    // Tech & IT
    TroubleWord("cache", "/kæʃ/", "Đọc giống \"cash\" (/kæʃ/), tuyệt đối không đọc /keɪtʃ/ hay /kætʃ/.", 0),
    TroubleWord("schema", "/ˈskiːmə/", "Đọc /ˈskiːmə/ (âm /sk/ + nguyên âm dài /iː/), không đọc /ʃiːmə/.", 0),
    TroubleWord("latency", "/ˈleɪtənsi/", "Nhấn âm 1 (LAY-ten-cy), âm /eɪ/ rõ ràng.", 0),
    TroubleWord("asynchronous", "/eɪˈsɪŋkrənəs/", "Nhấn âm 2 (ay-SYN-chro-nous), bật rõ cụm /kr/.", 0),
    TroubleWord("vulnerability", "/ˌvʌlnərəˈbɪləti/", "Nhấn mạnh ở âm \"BI\" (vul-ne-ra-BI-li-ty), âm /v/ chạm răng trên môi dưới.", 0),
    // Procurement & Supply Chain
    TroubleWord("procurement", "/prəˈkjʊrmənt/", "Nhấn âm 2 (pro-CURE-ment), bật cụm /pr/ gọn ở đầu.", 0),
    TroubleWord("quotation", "/kwoʊˈteɪʃən/", "Tròn môi ở /kw/ và /ʃən/, nhấn âm 2 (quo-TA-tion).", 0),
    TroubleWord("expedite", "/ˈekspədaɪt/", "Nhấn âm 1 (EX-pe-dite), bật rõ đuôi /t/ ở cuối.", 0),
    TroubleWord("discrepancy", "/dɪˈskrepənsi/", "Nhấn âm 2 (dis-CRE-pan-cy), nối gọn cụm phụ âm /skr/.", 0),
    TroubleWord("incoterms", "/ˈɪŋkoʊtɜːrmz/", "Nhấn âm 1, bật rõ âm đuôi /z/ ở \"terms\" (/tɜːrmz/).", 0)
)

@Composable
fun PronunciationBankScreen(viewModel: SpeakFlowViewModel) {
    val context = LocalContext.current
    val progress by viewModel.userProgress.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    val isListening by viewModel.speechEngine.isListening.collectAsState()

    var hasMicPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasMicPermission = granted
    }

    fun triggerDrill(word: String) {
        if (hasMicPermission) viewModel.startWordDrill(word)
        else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Sổ tay sửa lỗi phát âm (IPA)", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Các từ bạn đọc sai sẽ tự động lưu lại. Nhấn \"Luyện từ này\" để kiểm tra phát âm từng từ ngay tại chỗ.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        val activeWord = uiState.activeDrillWord
        val drillReport = uiState.drillReport
        if (activeWord != null && drillReport != null) {
            item {
                val passed = drillReport.overallScore >= 80
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (passed) ScoreGreenBg else ScoreRedBg,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = if (passed) {
                                "✅ Chuẩn rồi! \"$activeWord\" — Điểm: ${drillReport.overallScore}/100 (Bạn đọc: \"${drillReport.spokenText}\")"
                            } else {
                                "🔁 Thử lại \"$activeWord\" — Điểm: ${drillReport.overallScore}/100 (Máy nghe: \"${drillReport.spokenText}\")"
                            },
                            color = if (passed) ScoreGreen else ScoreRed,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        drillReport.topIssues.firstOrNull()?.let { issue ->
                            Spacer(Modifier.height(4.dp))
                            Text(issue.tipVi, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        if (progress.troubleWords.isNotEmpty()) {
            item {
                Text(
                    text = "Từ bạn cần sửa (${progress.troubleWords.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = ScoreRed
                )
            }
            items(progress.troubleWords, key = { "user_${it.word}" }) { tw ->
                TroubleWordCard(
                    word = tw,
                    isUserMistake = true,
                    isDrillingThis = isListening && uiState.activeDrillWord.equals(tw.word, ignoreCase = true),
                    onSpeakNormal = { viewModel.speakText(tw.word, slow = false) },
                    onSpeakSlow = { viewModel.speakText(tw.word, slow = true) },
                    onDrillWord = { triggerDrill(tw.word) },
                    onMarkMastered = { viewModel.removeTroubleWord(tw.word) }
                )
            }
        } else {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Bạn chưa có từ lỗi nào được ghi nhận. Hãy luyện 1 bài Shadowing hoặc thử nhấn \"Luyện từ này\" ở danh sách chuyên ngành bên dưới!",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }

        item {
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Từ khó hay gặp: Công sở · IT · Thu mua",
                style = MaterialTheme.typography.titleMedium,
                color = TealPrimary
            )
        }

        items(starterTrickyWords, key = { "starter_${it.word}" }) { tw ->
            TroubleWordCard(
                word = tw,
                isUserMistake = false,
                isDrillingThis = isListening && uiState.activeDrillWord.equals(tw.word, ignoreCase = true),
                onSpeakNormal = { viewModel.speakText(tw.word, slow = false) },
                onSpeakSlow = { viewModel.speakText(tw.word, slow = true) },
                onDrillWord = { triggerDrill(tw.word) },
                onMarkMastered = {}
            )
        }
    }
}

@Composable
private fun TroubleWordCard(
    word: TroubleWord,
    isUserMistake: Boolean,
    isDrillingThis: Boolean,
    onSpeakNormal: () -> Unit,
    onSpeakSlow: () -> Unit,
    onDrillWord: () -> Unit,
    onMarkMastered: () -> Unit
) {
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
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(word.word, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(8.dp))
                        Text(word.ipa, fontSize = 13.sp, color = TealPrimary)
                    }
                    if (isUserMistake) {
                        Text(
                            text = "Sai ${word.errorCount} lần · Đúng lại ${word.masteredCount}/3 lần để gỡ",
                            fontSize = 11.sp,
                            color = ScoreRed
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    FilledTonalIconButton(onClick = onSpeakNormal, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Rounded.VolumeUp, contentDescription = "Nghe chuẩn", modifier = Modifier.size(18.dp))
                    }
                    FilledTonalIconButton(onClick = onSpeakSlow, modifier = Modifier.size(36.dp)) {
                        Icon(Icons.Rounded.SlowMotionVideo, contentDescription = "Nghe chậm", modifier = Modifier.size(18.dp))
                    }
                    if (isUserMistake) {
                        IconButton(onClick = onMarkMastered, modifier = Modifier.size(36.dp)) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = "Đã thuộc", tint = ScoreGreen, modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = word.tipVi,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = onDrillWord,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Icon(
                    imageVector = if (isDrillingThis) Icons.Rounded.Stop else Icons.Rounded.Mic,
                    contentDescription = null,
                    tint = if (isDrillingThis) ScoreRed else TealPrimary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = if (isDrillingThis) "Đang nghe... nhấn để dừng" else "Luyện phát âm từ này",
                    fontSize = 12.sp
                )
            }
        }
    }
}
