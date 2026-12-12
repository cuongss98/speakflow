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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.speakflow.app.data.model.LessonProgressStatus
import com.speakflow.app.data.model.ReviewItem
import com.speakflow.app.data.model.ReviewItemKind
import com.speakflow.app.ui.components.SevenDimensionScoreCard
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.IndigoContainer
import com.speakflow.app.ui.theme.IndigoSecondary
import com.speakflow.app.ui.theme.ScoreAmber
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.TealContainer
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.AcademyViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewCenterScreen(
    viewModel: AcademyViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val dash by viewModel.dashboardState.collectAsState()
    val lessonUi by viewModel.lessonUi.collectAsState()
    val isListening by viewModel.speechEngine.isListening.collectAsState()

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Cần ôn (${dash.dueReviewCount})", "Mẫu câu", "Từ vựng", "Lỗi Việt")

    var hasMicPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    val permLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        hasMicPermission = it
    }

    val today = LocalDate.now().toEpochDay()
    val queue = dash.progressState.reviewQueue
    val filtered = when (selectedTab) {
        0 -> queue.filter { it.nextReviewEpochDay <= today || it.wrongCount >= 2 }
        1 -> queue.filter { it.kind == ReviewItemKind.EXPRESSION }
        2 -> queue.filter { it.kind == ReviewItemKind.VOCABULARY }
        else -> queue.filter { it.kind == ReviewItemKind.COMMON_MISTAKE || it.kind == ReviewItemKind.WEAK_TOPIC }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Trung tâm Ôn tập & Bật phản xạ") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { idx, label ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(label, fontSize = 12.sp) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (filtered.isEmpty()) {
                    item {
                        Surface(shape = RoundedCornerShape(14.dp), color = TealContainer.copy(alpha = 0.5f)) {
                            Text(
                                text = "Chưa có mục nào cần ôn ở nhóm này. Khi bạn hoàn thành bài học hoặc làm bài thực hành nói, mẫu câu & lỗi hay gặp sẽ tự động lưu tại đây để ôn tập ngắt quãng!",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.fillMaxWidth().padding(14.dp)
                            )
                        }
                    }
                } else {
                    items(filtered, key = { it.id }) { item ->
                        val activeResult = lessonUi.activeReviewResult?.takeIf { it.first == item.id }?.second
                        ReviewItemCard(
                            item = item,
                            isListeningThis = isListening && lessonUi.activeListeningExerciseId == item.id,
                            evalScore = activeResult?.score,
                            evalFeedback = activeResult?.feedbackVi,
                            onListen = { viewModel.speakEnglish(item.targetEn) },
                            onSpeakCheck = {
                                if (hasMicPermission) viewModel.toggleReviewItemMic(item)
                                else permLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            },
                            onSelfPassed = { viewModel.markReviewSelfRated(item, true) },
                            onSelfNeedMore = { viewModel.markReviewSelfRated(item, false) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReviewItemCard(
    item: ReviewItem,
    isListeningThis: Boolean,
    evalScore: Int?,
    evalFeedback: String?,
    onListen: () -> Unit,
    onSpeakCheck: () -> Unit,
    onSelfPassed: () -> Unit,
    onSelfNeedMore: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(shape = RoundedCornerShape(6.dp), color = IndigoContainer) {
                    Text(item.kind.labelVi, color = IndigoSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp))
                }
                Text("Mức nhớ: ${item.masteryLevel}/5", fontSize = 11.sp, color = TealPrimary, fontWeight = FontWeight.SemiBold)
            }
            Text(item.promptVi, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(item.targetEn, fontSize = 15.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                IconButton(onClick = onListen, modifier = Modifier.size(30.dp)) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Nghe", tint = TealPrimary)
                }
            }
            if (item.ipaOrHint.isNotBlank()) {
                Text(item.ipaOrHint, fontSize = 12.sp, color = TealPrimary)
            }
            if (item.noteVi.isNotBlank()) {
                Text("💡 ${item.noteVi}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = onSpeakCheck) {
                    Icon(if (isListeningThis) Icons.Rounded.Stop else Icons.Rounded.Mic, null, tint = if (isListeningThis) ScoreRed else TealPrimary, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isListeningThis) "Dừng" else "Nói kiểm tra", fontSize = 12.sp)
                }
                OutlinedButton(onClick = onSelfPassed) { Text("Đã nhớ", fontSize = 12.sp) }
                OutlinedButton(onClick = onSelfNeedMore) { Text("Ôn lại", fontSize = 12.sp) }
            }

            if (evalScore != null && evalFeedback != null) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (evalScore >= 68) ScoreGreenBg else ScoreAmberBg
                ) {
                    Text(
                        text = evalFeedback,
                        fontSize = 12.sp,
                        color = if (evalScore >= 68) ScoreGreen else ScoreAmber,
                        modifier = Modifier.fillMaxWidth().padding(8.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningProgressScreen(
    viewModel: AcademyViewModel,
    onBack: () -> Unit
) {
    val dash by viewModel.dashboardState.collectAsState()
    val state = dash.progressState
    val index = dash.index
    val totalLessons = index?.lessons?.size ?: 0
    val completedLessons = state.lessonRecords.values.count { it.status == LessonProgressStatus.COMPLETED }
    val inProgressLessons = state.lessonRecords.values.count { it.status == LessonProgressStatus.IN_PROGRESS }
    val totalMinutes = (state.dailyPracticeSeconds.values.sum() / 60L).toInt()
    val today = LocalDate.now().toEpochDay()
    val todayMinutes = ((state.dailyPracticeSeconds[today] ?: 0L) / 60L).toInt()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tiến độ & Năng lực Speaking") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, BorderSubtle)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Trình độ hiện tại: ${state.currentLevel.shortTitle} (${state.currentLevel.cefrHint})",
                            style = MaterialTheme.typography.titleMedium,
                            color = TealPrimary
                        )
                        Text(
                            text = "Tham chiếu đầu vào: TOEIC ${state.currentLevel.toeicRange} · ${state.currentLevel.titleVi}",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        LinearProgressIndicator(
                            progress = { if (totalLessons > 0) completedLessons.toFloat() / totalLessons else 0f },
                            modifier = Modifier.fillMaxWidth().height(8.dp)
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            StatBox("Hoàn thành", "$completedLessons/$totalLessons")
                            StatBox("Đang học", "$inProgressLessons")
                            StatBox("Lượt nói", "${state.speakingPracticeCount}")
                            StatBox("Hôm nay", "${todayMinutes}p")
                        }
                        Text(
                            text = "Tổng thời gian luyện trên máy: $totalMinutes phút · Mẫu câu: ${state.masteredExpressionIds.size} · Từ vựng: ${state.masteredVocabIds.size}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            val dims = state.cumulativeDimensions
            if (dims != null) {
                item {
                    SevenDimensionScoreCard(
                        score = dims,
                        title = "Hồ sơ Speaking 7 tiêu chí (tích lũy)"
                    )
                }
            } else {
                item {
                    Surface(shape = RoundedCornerShape(14.dp), color = TealContainer.copy(alpha = 0.5f)) {
                        Text(
                            text = "Hoàn thành ít nhất 1 bài thực hành nói để mở khóa biểu đồ 7 tiêu chí Speaking (Fluency, Pronunciation, Vocabulary, Grammar, Coherence, Task Achievement, Naturalness).",
                            fontSize = 13.sp,
                            modifier = Modifier.fillMaxWidth().padding(14.dp)
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, BorderSubtle)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Lịch sử luyện 7 ngày gần nhất", style = MaterialTheme.typography.titleMedium)
                        val fmt = DateTimeFormatter.ofPattern("dd/MM")
                        for (offset in 6 downTo 0) {
                            val day = today - offset
                            val secs = state.dailyPracticeSeconds[day] ?: 0L
                            val mins = (secs / 60.0)
                            val label = LocalDate.ofEpochDay(day).format(fmt)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(label, fontSize = 12.sp, modifier = Modifier.width(42.dp))
                                LinearProgressIndicator(
                                    progress = { (mins / 20.0).toFloat().coerceIn(0f, 1f) },
                                    modifier = Modifier.weight(1f).height(7.dp)
                                )
                                Text("${mins.toInt()}p", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.width(34.dp))
                            }
                        }
                    }
                }
            }

            item {
                Text("Thành tựu đã đạt (${state.unlockedAchievements.size})", style = MaterialTheme.typography.titleMedium)
            }
            if (state.unlockedAchievements.isEmpty()) {
                item {
                    Text("Hãy hoàn thành bài thực hành đầu tiên để mở khóa huy hiệu!", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                items(state.unlockedAchievements, key = { it.id }) { ach ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, BorderSubtle)
                    ) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = ScoreAmber, modifier = Modifier.size(28.dp))
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(ach.titleVi, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text(ach.descriptionVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = ScoreGreen, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatBox(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = TealPrimary)
        Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
