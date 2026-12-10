package com.speakflow.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.automirrored.rounded.NavigateNext
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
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
import com.speakflow.app.data.model.PracticeMode
import com.speakflow.app.data.model.RoleplayMessage
import com.speakflow.app.data.model.WordFeedback
import com.speakflow.app.ui.components.MicControlPanel
import com.speakflow.app.ui.components.ScoreSummaryCard
import com.speakflow.app.ui.components.WordPronunciationHeatmap
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.ScoreRedBg
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.SpeakFlowViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeScreen(
    viewModel: SpeakFlowViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()
    val isListening by viewModel.speechEngine.isListening.collectAsState()
    val isProcessing by viewModel.speechEngine.isProcessing.collectAsState()
    val amplitude by viewModel.speechEngine.amplitude.collectAsState()
    val partialText by viewModel.speechEngine.partialText.collectAsState()
    val speechError by viewModel.speechEngine.errorMessage.collectAsState()
    val accent by viewModel.ttsEngine.accent.collectAsState()
    val speechRate by viewModel.ttsEngine.speechRate.collectAsState()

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

    fun requireMicThen(action: () -> Unit) {
        if (hasMicPermission) {
            action()
        } else {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(uiState.scenario.title, maxLines = 1, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = uiState.scenario.partnerRole,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Quay lại")
                    }
                },
                actions = {
                    AssistChip(
                        onClick = { viewModel.toggleAccent() },
                        label = { Text(if (accent.name == "US") "US" else "UK", fontSize = 12.sp) }
                    )
                    Spacer(Modifier.width(4.dp))
                    AssistChip(
                        onClick = { viewModel.toggleSpeechSpeed() },
                        label = { Text(if (speechRate < 0.85f) "0.8x" else "1.0x", fontSize = 12.sp) }
                    )
                    Spacer(Modifier.width(8.dp))
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val modes = PracticeMode.entries
            TabRow(selectedTabIndex = modes.indexOf(uiState.mode)) {
                modes.forEach { mode ->
                    Tab(
                        selected = uiState.mode == mode,
                        onClick = { viewModel.switchMode(mode) },
                        text = {
                            Text(
                                text = when (mode) {
                                    PracticeMode.SHADOWING -> "Phát âm IPA"
                                    PracticeMode.ROLEPLAY -> "Nhập vai AI"
                                    PracticeMode.FREE_TALK -> "Nói 60s"
                                },
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    )
                }
            }

            if (speechError != null) {
                Surface(
                    color = ScoreRedBg,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = speechError.orEmpty(),
                        color = ScoreRed,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            when (uiState.mode) {
                PracticeMode.SHADOWING -> ShadowingModeContent(
                    viewModel = viewModel,
                    isListening = isListening,
                    isProcessing = isProcessing,
                    amplitude = amplitude,
                    partialText = partialText,
                    onMicClick = { requireMicThen { viewModel.toggleShadowingRecording() } },
                    onSelfRecordClick = { requireMicThen { viewModel.toggleSelfVoiceCompareRecord() } }
                )

                PracticeMode.ROLEPLAY -> RoleplayModeContent(
                    viewModel = viewModel,
                    isListening = isListening,
                    isProcessing = isProcessing,
                    amplitude = amplitude,
                    partialText = partialText,
                    onMicClick = { requireMicThen { viewModel.toggleRoleplayRecording() } }
                )

                PracticeMode.FREE_TALK -> FreeTalkModeContent(
                    viewModel = viewModel,
                    isListening = isListening,
                    isProcessing = isProcessing,
                    amplitude = amplitude,
                    partialText = partialText,
                    onMicClick = { requireMicThen { viewModel.toggleFreeTalkSprint() } }
                )
            }
        }
    }
}

@Composable
private fun ShadowingModeContent(
    viewModel: SpeakFlowViewModel,
    isListening: Boolean,
    isProcessing: Boolean,
    amplitude: Float,
    partialText: String,
    onMicClick: () -> Unit,
    onSelfRecordClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val hasSelfRecording by viewModel.speechEngine.audioRecorder.hasLastRecording.collectAsState()
    val isPlayingSelf by viewModel.speechEngine.audioRecorder.isPlayingBack.collectAsState()
    val phrases = uiState.scenario.shadowingPhrases
    val phrase = phrases[uiState.phraseIndex]
    var selectedWordTip by remember(uiState.phraseIndex, uiState.lastReport) {
        mutableStateOf<WordFeedback?>(null)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Câu ${uiState.phraseIndex + 1} / ${phrases.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = TealPrimary
                    )
                    OutlinedButton(
                        onClick = { viewModel.nextPhrase() },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text("Câu tiếp theo", fontSize = 12.sp)
                        Icon(Icons.AutoMirrored.Rounded.NavigateNext, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, BorderSubtle)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = phrase.english,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 27.sp
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = phrase.ipa,
                            fontSize = 13.sp,
                            color = TealPrimary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = phrase.vietnameseMeaning,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilledTonalButton(onClick = { viewModel.speakText(phrase.english, slow = false) }) {
                                Icon(Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Nghe mẫu", fontSize = 13.sp)
                            }
                            OutlinedButton(onClick = { viewModel.speakText(phrase.english, slow = true) }) {
                                Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Nghe chậm", fontSize = 13.sp)
                            }
                        }

                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = onSelfRecordClick) {
                                Icon(
                                    imageVector = if (uiState.isRecordingSelfCompare) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                    contentDescription = null,
                                    tint = if (uiState.isRecordingSelfCompare) ScoreRed else TealPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = if (uiState.isRecordingSelfCompare) "Dừng thu giọng" else "Thu so sánh giọng",
                                    fontSize = 12.sp
                                )
                            }
                            if (hasSelfRecording) {
                                FilledTonalButton(onClick = { viewModel.playSelfVoiceRecording() }) {
                                    Icon(Icons.Rounded.GraphicEq, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isPlayingSelf) "Đang phát..." else "Nghe giọng mình", fontSize = 12.sp)
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = ScoreAmberBg.copy(alpha = 0.6f)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text("🎯 Nối âm & ngữ điệu:", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                                Text(phrase.linkedSpeechTip, fontSize = 12.sp, lineHeight = 17.sp)
                                Spacer(Modifier.height(4.dp))
                                Text("✨ Tự nhiên kiểu bản xứ: ${phrase.naturalNote}", fontSize = 12.sp, lineHeight = 17.sp)
                            }
                        }
                    }
                }
            }

            val report = uiState.lastReport
            if (report != null) {
                item { ScoreSummaryCard(report = report) }

                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, BorderSubtle)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "Bản đồ phát âm từng từ (chạm vào từ để nghe chậm)",
                                style = MaterialTheme.typography.titleMedium,
                                fontSize = 14.sp
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Xanh: Chuẩn  ·  Đỏ: Sai âm vị  ·  Vàng: Bỏ sót từ",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(10.dp))
                            WordPronunciationHeatmap(
                                feedbacks = report.wordFeedbacks,
                                onWordTap = { fb ->
                                    selectedWordTip = fb
                                    viewModel.speakText(fb.expectedWord, slow = true)
                                }
                            )

                            selectedWordTip?.let { tapped ->
                                if (tapped.coachingTipVi != null) {
                                    Spacer(Modifier.height(10.dp))
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = ScoreRedBg.copy(alpha = 0.65f)
                                    ) {
                                        Text(
                                            text = "🔊 ${tapped.expectedWord} ${tapped.expectedIpa}: ${tapped.coachingTipVi}",
                                            fontSize = 13.sp,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (report.topIssues.isNotEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, BorderSubtle)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("Lỗi phát âm cần sửa ngay", style = MaterialTheme.typography.titleMedium, fontSize = 14.sp)
                                report.topIssues.forEach { issue ->
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant
                                    ) {
                                        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    text = "${issue.word}  ${issue.ipa}",
                                                    fontWeight = FontWeight.Bold,
                                                    color = ScoreRed,
                                                    fontSize = 14.sp
                                                )
                                                IconButton(
                                                    onClick = { viewModel.speakText(issue.word, slow = true) },
                                                    modifier = Modifier.size(28.dp)
                                                ) {
                                                    Icon(Icons.Rounded.VolumeUp, contentDescription = "Nghe từ", tint = TealPrimary)
                                                }
                                            }
                                            Text(issue.categoryVi, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = TealPrimary)
                                            Text(issue.tipVi, fontSize = 12.sp, lineHeight = 17.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Surface(shadowElevation = 8.dp, color = Color.White) {
            MicControlPanel(
                isListening = isListening,
                isProcessing = isProcessing,
                amplitude = amplitude,
                partialText = partialText,
                hintLabel = "Nhấn micro và đọc lại câu mẫu bằng tiếng Anh",
                onToggleMic = onMicClick,
                modifier = Modifier.padding(vertical = 14.dp, horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun RoleplayModeContent(
    viewModel: SpeakFlowViewModel,
    isListening: Boolean,
    isProcessing: Boolean,
    amplitude: Float,
    partialText: String,
    onMicClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val turns = uiState.scenario.dialogueTurns
    val currentTurn = turns.getOrElse(uiState.roleplayTurnIndex) { turns.last() }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Bối cảnh: ${uiState.scenario.partnerRole}",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = { viewModel.toggleRoleplayHint() },
                    label = { Text(if (uiState.showRoleplayHint) "Ẩn gợi ý" else "Gợi ý nói", fontSize = 11.sp) },
                    leadingIcon = { Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(14.dp)) }
                )
                IconButton(onClick = { viewModel.restartRoleplay() }, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Rounded.Refresh, contentDescription = "Làm lại hội thoại", modifier = Modifier.size(18.dp))
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(uiState.roleplayMessages, key = { it.id }) { msg ->
                RoleplayBubble(
                    message = msg,
                    onSpeak = { text -> viewModel.speakText(text, slow = false) }
                )
            }

            if (uiState.isAiThinking) {
                item {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    Text("AI Coach đang đánh giá phát âm & phản hồi...", fontSize = 12.sp, color = TealPrimary)
                }
            }

            if (uiState.roleplayFinished && !uiState.isAiThinking) {
                item {
                    Text(
                        "🎉 Bạn đã hoàn thành hội thoại này. Nhấn biểu tượng làm mới ở trên để luyện lại.",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TealPrimary
                    )
                }
            }

            if (uiState.showRoleplayHint && !uiState.isAiThinking && !uiState.roleplayFinished) {
                item {
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = ScoreAmberBg.copy(alpha = 0.55f))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("💡 Gợi ý phản xạ tự nhiên (bạn có thể nói theo ý mình):", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                            Spacer(Modifier.height(4.dp))
                            Text("• ${currentTurn.suggestedNaturalResponse}", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            Spacer(Modifier.height(2.dp))
                            Text("• ${currentTurn.alternativeNaturalResponse}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        Surface(shadowElevation = 8.dp, color = Color.White) {
            MicControlPanel(
                isListening = isListening,
                isProcessing = isProcessing,
                amplitude = amplitude,
                partialText = partialText,
                hintLabel = "Nhấn micro và trả lời tự nhiên bằng tiếng Anh",
                onToggleMic = onMicClick,
                modifier = Modifier.padding(vertical = 14.dp, horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun RoleplayBubble(
    message: RoleplayMessage,
    onSpeak: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.isUser) Alignment.End else Alignment.Start
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isUser) 16.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 16.dp
            ),
            color = if (message.isUser) TealPrimary else Color.White,
            border = if (message.isUser) null else BorderStroke(1.dp, BorderSubtle),
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = message.text,
                        color = if (message.isUser) Color.White else MaterialTheme.colorScheme.onSurface,
                        fontSize = 15.sp,
                        modifier = Modifier.weight(1f)
                    )
                    if (!message.isUser) {
                        IconButton(onClick = { onSpeak(message.text) }, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Rounded.VolumeUp, contentDescription = "Nghe lại", tint = TealPrimary, modifier = Modifier.size(18.dp))
                        }
                    }
                }
                if (!message.translationVi.isNullOrBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = message.translationVi,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (message.isUser && (message.naturalRewrite != null || message.coachingNoteVi != null)) {
            Spacer(Modifier.height(6.dp))
            Card(
                modifier = Modifier.fillMaxWidth(0.92f),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderSubtle)
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    if (message.pronunciationScore != null) {
                        Text(
                            text = "Điểm phản xạ & phát âm: ${message.pronunciationScore}/100",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TealPrimary
                        )
                    }
                    if (!message.naturalRewrite.isNullOrBlank()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "✨ Cách nói bản xứ: \"${message.naturalRewrite}\"",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = { onSpeak(message.naturalRewrite) },
                                modifier = Modifier.size(26.dp)
                            ) {
                                Icon(Icons.Rounded.VolumeUp, contentDescription = "Nghe câu mẫu", tint = TealPrimary, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                    if (!message.coachingNoteVi.isNullOrBlank()) {
                        Text(
                            text = "📝 ${message.coachingNoteVi}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FreeTalkModeContent(
    viewModel: SpeakFlowViewModel,
    isListening: Boolean,
    isProcessing: Boolean,
    amplitude: Float,
    partialText: String,
    onMicClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, BorderSubtle)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, tint = TealPrimary)
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "Thử thách nói liên tục · ${uiState.freeTalkRemainingSec}s",
                                fontWeight = FontWeight.Bold,
                                color = TealPrimary,
                                fontSize = 16.sp
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(uiState.scenario.freeTalkPromptEn, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = uiState.scenario.freeTalkPromptVi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(10.dp))
                        Text("Cụm từ nên lồng ghép:", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                        uiState.scenario.keyExpressions.forEach { (en, vi) ->
                            Text("• $en — $vi", fontSize = 12.sp, color = TealPrimary)
                        }
                    }
                }
            }

            val report = uiState.freeTalkReport
            if (report != null) {
                item { ScoreSummaryCard(report = report) }
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, BorderSubtle)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("Nội dung bạn đã nói:", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = report.spokenText.ifBlank { "(Chưa ghi nhận lời nói)" },
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "Từ đệm (um/uh/actually): ${report.fillerWordCount}  ·  Ngập ngừng: ${report.hesitationPercent}%",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        Surface(shadowElevation = 8.dp, color = Color.White) {
            MicControlPanel(
                isListening = isListening,
                isProcessing = isProcessing,
                amplitude = amplitude,
                partialText = partialText,
                hintLabel = "Nhấn micro để bắt đầu đếm ngược 60 giây nói tự do",
                onToggleMic = onMicClick,
                modifier = Modifier.padding(vertical = 14.dp, horizontal = 16.dp)
            )
        }
    }
}
