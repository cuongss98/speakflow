package com.speakflow.app.ui.screens

import androidx.compose.ui.draw.clip
import androidx.compose.foundation.background
import com.speakflow.app.ui.theme.FlatFieldShape
import com.speakflow.app.ui.theme.flatTextFieldColors
import com.speakflow.app.ui.theme.FlatSurface
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.NavigateBefore
import androidx.compose.material.icons.automirrored.rounded.NavigateNext
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import com.speakflow.app.data.model.AcademyLesson
import com.speakflow.app.data.model.LessonSectionType
import com.speakflow.app.ui.components.AcademyExerciseCard
import com.speakflow.app.ui.components.ExerciseFeedbackPanel
import com.speakflow.app.ui.components.SevenDimensionScoreCard
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.IndigoContainer
import com.speakflow.app.ui.theme.IndigoSecondary
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.ScoreRedBg
import com.speakflow.app.ui.theme.TealContainer
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.AcademyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AcademyLessonScreen(
    viewModel: AcademyViewModel,
    onBack: () -> Unit,
    onOpenReviewCenter: () -> Unit
) {
    val context = LocalContext.current
    val ui by viewModel.lessonUi.collectAsState()
    val isListening by viewModel.speechEngine.isListening.collectAsState()
    val isProcessing by viewModel.speechEngine.isProcessing.collectAsState()
    val partialText by viewModel.speechEngine.partialText.collectAsState()
    val speechError by viewModel.speechEngine.errorMessage.collectAsState()
    val accent by viewModel.ttsEngine.accent.collectAsState()
    val speechRate by viewModel.ttsEngine.speechRate.collectAsState()
    val ttsLabel by viewModel.ttsEngine.activeTtsLabel.collectAsState()

    var showOverviewDialog by remember { mutableStateOf(false) }

    var hasMicPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> hasMicPermission = granted }

    fun requireMic(action: () -> Unit) {
        if (hasMicPermission) action() else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    DisposableEffect(Unit) {
        onDispose { viewModel.stopAllMediaAndTimers() }
    }

    val lesson = ui.lesson
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(lesson?.title ?: "Đang tải bài học...", maxLines = 1, style = MaterialTheme.typography.titleMedium)
                        if (lesson != null) {
                            Text(
                                text = "${lesson.levelId.shortTitle} · ${lesson.estimatedMinutes} phút",
                                fontSize = 11.sp,
                                color = TealPrimary
                            )
                        }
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
                        label = { Text(if (accent.name == "US") "US" else "UK", fontSize = 11.sp) }
                    )
                    Spacer(Modifier.width(4.dp))
                    AssistChip(
                        onClick = { viewModel.toggleSpeed() },
                        label = { Text(if (speechRate < 0.85f) "0.8x" else "1.0x", fontSize = 11.sp) }
                    )
                    IconButton(onClick = { showOverviewDialog = true }) {
                        Icon(Icons.Rounded.Info, contentDescription = "Tổng quan bài học")
                    }
                }
            )
        },
        bottomBar = {
            if (lesson != null) {
                Surface(color = FlatSurface) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilledTonalButton(
                            onClick = { viewModel.goToStep(ui.currentStep - 1) },
                            enabled = ui.currentStep > 1
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.NavigateBefore, contentDescription = null, modifier = Modifier.size(18.dp))
                            Text("Trước", fontSize = 13.sp)
                        }
                        Button(
                            onClick = {
                                if (ui.currentStep < 9) viewModel.goToStep(ui.currentStep + 1)
                                else onBack()
                            }
                        ) {
                            Text(if (ui.currentStep < 9) "Tiếp theo" else "Xong bài", fontSize = 13.sp)
                            Icon(Icons.AutoMirrored.Rounded.NavigateNext, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        if (ui.isLoading || lesson == null) {
            Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            LessonStepBar(
                currentStep = ui.currentStep,
                onSelectStep = { viewModel.goToStep(it) }
            )

            if (speechError != null) {
                Surface(
                    color = ScoreRedBg,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    Text(speechError.orEmpty(), color = ScoreRed, fontSize = 12.sp, modifier = Modifier.padding(10.dp))
                }
            }

            val section = LessonSectionType.fromStep(ui.currentStep)
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (section) {
                    LessonSectionType.WARM_UP -> item {
                        WarmUpStage(
                            lesson = lesson,
                            spokenText = ui.warmUpSpokenText,
                            evalScore = ui.warmUpScore?.score,
                            feedbackVi = ui.warmUpScore?.feedbackVi,
                            isListening = isListening && ui.activeListeningExerciseId == "warmup",
                            isProcessing = isProcessing,
                            partialText = partialText,
                            onPlayAudio = { txt -> viewModel.speakEnglish(txt) },
                            onToggleMic = { requireMic { viewModel.toggleWarmUpMic() } },
                            onStartSpeakingPractice = { viewModel.goToStep(LessonSectionType.SPEAKING_PRACTICE.stepNumber) }
                        )
                    }

                    LessonSectionType.EXPRESSIONS -> {
                        item {
                            Text("Mẫu câu thực tế hay dùng", style = MaterialTheme.typography.titleLarge)
                            Text("Chạm biểu tượng loa để nghe & lặp lại ngay bằng miệng.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        items(lesson.expressions, key = { it.id }) { expr ->
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = FlatSurface),
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(shape = RoundedCornerShape(6.dp), color = IndigoContainer) {
                                            Text(expr.register.labelVi, color = IndigoSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp))
                                        }
                                        Row {
                                            IconButton(onClick = { viewModel.speakEnglish(expr.english, slow = false) }, modifier = Modifier.size(32.dp)) {
                                                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Nghe", tint = TealPrimary)
                                            }
                                            TextButton(onClick = { viewModel.speakEnglish(expr.english, slow = true) }) {
                                                Text("0.72x", fontSize = 11.sp)
                                            }
                                        }
                                    }
                                    Text(expr.english, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                                    Text(expr.ipa, fontSize = 12.sp, color = TealPrimary)
                                    Text(expr.vietnamese, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                    Text("📌 Ngữ cảnh: ${expr.contextVi}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                                        Column(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                                            Text("Ví dụ: ${expr.exampleEn}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                                            Text(expr.exampleVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    if (expr.alternatives.isNotEmpty()) {
                                        Text("Cách nói khác: ${expr.alternatives.joinToString(" · ")}", fontSize = 12.sp, color = TealPrimary)
                                    }
                                    Text("🔊 Mẹo phát âm: ${expr.pronunciationTipVi}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }

                    LessonSectionType.VOCABULARY -> {
                        item {
                            Text("Từ vựng & Collocations trong ngữ cảnh", style = MaterialTheme.typography.titleLarge)
                            Text("Học theo cụm đi kèm tự nhiên và tránh lỗi người Việt hay mắc.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        items(lesson.vocabulary, key = { it.id }) { voc ->
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = FlatSurface),
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(voc.phrase, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                                            Text(voc.ipa, fontSize = 12.sp, color = TealPrimary)
                                        }
                                        IconButton(onClick = { viewModel.speakEnglish(voc.phrase, slow = false) }) {
                                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Nghe từ", tint = TealPrimary)
                                        }
                                    }
                                    Text("Nghĩa: ${voc.meaningVi}", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                    Text("Ví dụ: ${voc.exampleEn}", fontSize = 13.sp)
                                    Text(voc.exampleVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("🔗 Cụm hay đi kèm: ${voc.collocations.joinToString("  •  ")}", fontSize = 12.sp, color = IndigoSecondary, fontWeight = FontWeight.Medium)
                                    Surface(shape = RoundedCornerShape(8.dp), color = ScoreAmberBg.copy(alpha = 0.5f)) {
                                        Text("⚠️ Lưu ý người Việt: ${voc.vietnameseMistakeVi}", fontSize = 12.sp, modifier = Modifier.fillMaxWidth().padding(8.dp))
                                    }
                                }
                            }
                        }
                    }

                    LessonSectionType.MODEL_DIALOGUE -> item {
                        ModelDialogueStage(
                            lesson = lesson,
                            activeLineIndex = ui.activeDialogueLineIndex,
                            isPlayingSequence = ui.isPlayingDialogueSequence,
                            ttsSourceLabel = ttsLabel,
                            onToggleSequence = { viewModel.toggleModelDialogueSequence() },
                            onPlayLine = { line -> viewModel.speakEnglish(line.english, line.audioAssetPath) }
                        )
                    }

                    LessonSectionType.LISTENING -> {
                        item {
                            Text("Luyện nghe & Phản xạ hiểu nhanh", style = MaterialTheme.typography.titleLarge)
                            Text("Nghe phát âm bằng $ttsLabel rồi chọn hoặc điền đáp án tự nhiên.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        items(lesson.listeningExercises, key = { it.id }) { ex ->
                            AcademyExerciseCard(
                                exercise = ex,
                                result = ui.exerciseResults[ex.id],
                                isListeningThis = isListening && ui.activeListeningExerciseId == ex.id,
                                isProcessing = isProcessing,
                                partialText = partialText,
                                roleplayTurnIndex = ui.roleplayTurnMap[ex.id] ?: 0,
                                timedRemainingSec = ui.timedRemainingSec,
                                isTimedRunningThis = ui.timedChallengeRunningId == ex.id,
                                onPlayAudio = { txt, path, slow -> viewModel.speakEnglish(txt, path, slow) },
                                onSubmitObjective = { txt, opt, ord -> viewModel.submitObjectiveOrTextExercise(ex, txt, opt, ord) },
                                onToggleSpeakingMic = { requireMic { viewModel.toggleSpeakingExerciseMic(ex) } },
                                onResetRoleplay = { viewModel.resetRoleplayExercise(ex) }
                            )
                        }
                    }

                    LessonSectionType.SPEAKING_PRACTICE -> {
                        item {
                            val hasSelf by viewModel.speechEngine.audioRecorder.hasLastRecording.collectAsState()
                            val isPlayingSelf by viewModel.speechEngine.audioRecorder.isPlayingBack.collectAsState()
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Thực hành nói A–F (Trọng tâm)", style = MaterialTheme.typography.titleLarge)
                                Text("Từ nhại câu ngắn -> Tự diễn đạt Việt-Anh -> Nhập vai -> Nói tự do.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    FilledTonalButton(onClick = { requireMic { viewModel.toggleSelfCompareRecord() } }) {
                                        Icon(if (ui.isRecordingSelfCompare) Icons.Rounded.Stop else Icons.Rounded.Mic, null, tint = if (ui.isRecordingSelfCompare) ScoreRed else TealPrimary, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (ui.isRecordingSelfCompare) "Dừng thu so sánh" else "Thu giọng so sánh", fontSize = 12.sp)
                                    }
                                    if (hasSelf) {
                                        FilledTonalButton(onClick = { viewModel.playSelfCompareRecording() }) {
                                            Icon(Icons.Rounded.GraphicEq, null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isPlayingSelf) "Đang phát..." else "Nghe giọng mình", fontSize = 12.sp)
                                        }
                                    }
                                }
                            }
                        }
                        items(lesson.speakingExercises, key = { it.id }) { ex ->
                            AcademyExerciseCard(
                                exercise = ex,
                                result = ui.exerciseResults[ex.id],
                                isListeningThis = isListening && ui.activeListeningExerciseId == ex.id,
                                isProcessing = isProcessing,
                                partialText = partialText,
                                roleplayTurnIndex = ui.roleplayTurnMap[ex.id] ?: 0,
                                timedRemainingSec = ui.timedRemainingSec,
                                isTimedRunningThis = ui.timedChallengeRunningId == ex.id,
                                onPlayAudio = { txt, path, slow -> viewModel.speakEnglish(txt, path, slow) },
                                onSubmitObjective = { txt, opt, ord -> viewModel.submitObjectiveOrTextExercise(ex, txt, opt, ord) },
                                onToggleSpeakingMic = { requireMic { viewModel.toggleSpeakingExerciseMic(ex) } },
                                onResetRoleplay = { viewModel.resetRoleplayExercise(ex) }
                            )
                        }
                    }

                    LessonSectionType.COMMON_MISTAKES -> {
                        item {
                            Text("Lỗi người Việt hay gặp & Cách sửa tự nhiên", style = MaterialTheme.typography.titleLarge)
                            Text("Nhận diện lỗi dịch sát nghĩa và làm bài tập sửa lỗi ngay bên dưới.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        items(lesson.commonMistakes, key = { it.id }) { mistake ->
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Card(
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = FlatSurface),
                                ) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(mistake.categoryVi, fontWeight = FontWeight.Bold, color = TealPrimary, fontSize = 14.sp)
                                        Surface(shape = RoundedCornerShape(8.dp), color = ScoreRedBg) {
                                            Text("❌ Tránh nói: \"${mistake.incorrectEn}\"", color = ScoreRed, fontSize = 13.sp, modifier = Modifier.fillMaxWidth().padding(8.dp))
                                        }
                                        Surface(shape = RoundedCornerShape(8.dp), color = ScoreGreenBg) {
                                            Column(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                                                Text("✅ Đúng ngữ pháp: \"${mistake.correctEn}\"", color = ScoreGreen, fontSize = 13.sp)
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Text("✨ Tự nhiên bản xứ: \"${mistake.naturalEn}\"", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                                                    IconButton(onClick = { viewModel.speakEnglish(mistake.naturalEn) }, modifier = Modifier.size(28.dp)) {
                                                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Nghe", tint = TealPrimary, modifier = Modifier.size(16.dp))
                                                    }
                                                }
                                            }
                                        }
                                        Text(mistake.explanationVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                AcademyExerciseCard(
                                    exercise = mistake.fixExercise,
                                    result = ui.exerciseResults[mistake.fixExercise.id],
                                    isListeningThis = isListening && ui.activeListeningExerciseId == mistake.fixExercise.id,
                                    isProcessing = isProcessing,
                                    partialText = partialText,
                                    roleplayTurnIndex = 0,
                                    timedRemainingSec = ui.timedRemainingSec,
                                    isTimedRunningThis = false,
                                    onPlayAudio = { txt, path, slow -> viewModel.speakEnglish(txt, path, slow) },
                                    onSubmitObjective = { txt, opt, ord -> viewModel.submitObjectiveOrTextExercise(mistake.fixExercise, txt, opt, ord) },
                                    onToggleSpeakingMic = { requireMic { viewModel.toggleSpeakingExerciseMic(mistake.fixExercise) } },
                                    onResetRoleplay = {}
                                )
                            }
                        }
                    }

                    LessonSectionType.QUICK_REVIEW -> {
                        item {
                            Text("Ôn nhanh phản xạ (Quick Review)", style = MaterialTheme.typography.titleLarge)
                            Text("Kiểm tra độ nhớ từ vựng, trật tự câu và phản xạ tình huống.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        items(lesson.quickReviewExercises, key = { it.id }) { ex ->
                            AcademyExerciseCard(
                                exercise = ex,
                                result = ui.exerciseResults[ex.id],
                                isListeningThis = isListening && ui.activeListeningExerciseId == ex.id,
                                isProcessing = isProcessing,
                                partialText = partialText,
                                roleplayTurnIndex = 0,
                                timedRemainingSec = ui.timedRemainingSec,
                                isTimedRunningThis = false,
                                onPlayAudio = { txt, path, slow -> viewModel.speakEnglish(txt, path, slow) },
                                onSubmitObjective = { txt, opt, ord -> viewModel.submitObjectiveOrTextExercise(ex, txt, opt, ord) },
                                onToggleSpeakingMic = { requireMic { viewModel.toggleSpeakingExerciseMic(ex) } },
                                onResetRoleplay = {}
                            )
                        }
                    }

                    LessonSectionType.FINAL_CHALLENGE -> item {
                        FinalChallengeStage(
                            lesson = lesson,
                            selfCheckSelection = ui.selfCheckSelection,
                            isListening = isListening && ui.activeListeningExerciseId == lesson.finalChallenge.id,
                            isProcessing = isProcessing,
                            partialText = partialText,
                            remainingSec = if (ui.timedChallengeRunningId == lesson.finalChallenge.id) ui.timedRemainingSec else lesson.finalChallenge.targetDurationSec,
                            challengeResult = ui.challengeResult,
                            completedBanner = ui.lessonCompletedBanner,
                            onToggleSelfCheck = { viewModel.toggleSelfCheckCriterion(it) },
                            onToggleMic = { requireMic { viewModel.toggleFinalChallengeMic() } },
                            onSubmitTyped = { viewModel.submitTypedFinalChallenge(it) },
                            onPlaySample = { viewModel.speakEnglish(it) },
                            onOpenReviewCenter = onOpenReviewCenter,
                            onFinish = onBack
                        )
                    }
                }
            }
        }
    }

    if (showOverviewDialog && lesson != null) {
        AlertDialog(
            onDismissRequest = { showOverviewDialog = false },
            title = { Text("Tổng quan bài học", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🎯 Mục tiêu:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    lesson.learningObjectivesVi.forEach { Text("• $it", fontSize = 12.sp) }
                    Spacer(Modifier.height(4.dp))
                    Text("🌍 Tình huống thực tế:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(lesson.realLifeScenarioVi, fontSize = 12.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("🚀 Kết quả đầu ra:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(lesson.expectedSpeakingOutcomeVi, fontSize = 12.sp)
                }
            },
            confirmButton = {
                TextButton(onClick = { showOverviewDialog = false }) { Text("Đóng") }
            }
        )
    }
}

@Composable
private fun WarmUpStage(
    lesson: AcademyLesson,
    spokenText: String,
    evalScore: Int?,
    feedbackVi: String?,
    isListening: Boolean,
    isProcessing: Boolean,
    partialText: String,
    onPlayAudio: (String) -> Unit,
    onToggleMic: () -> Unit,
    onStartSpeakingPractice: () -> Unit
) {
    val w = lesson.warmUp
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Surface(shape = RoundedCornerShape(16.dp), color = TealContainer.copy(alpha = 0.7f)) {
            Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("⚡ Thực hành ngay — Không cần học lý thuyết trước!", fontWeight = FontWeight.Bold, color = TealPrimary, fontSize = 13.sp)
                Text(w.situationVi, fontSize = 13.sp)
            }
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = FlatSurface),
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Câu hỏi khởi động", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                    IconButton(onClick = { onPlayAudio(w.openQuestionEn) }) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Nghe câu hỏi", tint = TealPrimary)
                    }
                }
                Text(w.openQuestionEn, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Text(w.openQuestionVi, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                Text("💡 Khung gợi ý bật phản xạ nhanh:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TealPrimary)
                w.activationPromptsEn.forEach { prompt ->
                    Text("• $prompt", fontSize = 13.sp)
                }

                if (isListening && partialText.isNotBlank()) {
                    Text("Đang nghe: \"$partialText\"", color = TealPrimary, fontSize = 13.sp)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onToggleMic,
                        enabled = !isProcessing,
                        colors = ButtonDefaults.buttonColors(containerColor = if (isListening) ScoreRed else TealPrimary)
                    ) {
                        Icon(if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            when {
                                isProcessing -> "Đang chấm..."
                                isListening -> "Dừng & Gửi"
                                else -> "Nói thử ngay"
                            },
                            fontSize = 13.sp
                        )
                    }
                    FilledTonalButton(onClick = onStartSpeakingPractice) {
                        Text("Tới Thực hành A–F", fontSize = 12.sp)
                    }
                }

                if (evalScore != null) {
                    Surface(shape = RoundedCornerShape(12.dp), color = ScoreGreenBg) {
                        Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                            Text("Bạn nói: \"$spokenText\" (Điểm phản xạ: $evalScore/100)", fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = ScoreGreen)
                            if (!feedbackVi.isNullOrBlank()) Text(feedbackVi, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        var showSample by remember(lesson.id) { mutableStateOf(false) }
        FilledTonalButton(onClick = { showSample = !showSample }) {
            Text(if (showSample) "Ẩn câu trả lời mẫu" else "Xem câu trả lời mẫu & hội thoại ngắn", fontSize = 12.sp)
        }
        if (showSample) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = FlatSurface),
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Mẫu: ${w.sampleAnswerEn}", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                        IconButton(onClick = { onPlayAudio(w.sampleAnswerEn) }, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, null, tint = TealPrimary, modifier = Modifier.size(16.dp))
                        }
                    }
                    Text(w.sampleAnswerVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    w.miniDialogue.forEach { line ->
                        Text("${line.speaker}: ${line.english}", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        Text("  → ${line.vietnamese}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun ModelDialogueStage(
    lesson: AcademyLesson,
    activeLineIndex: Int,
    isPlayingSequence: Boolean,
    ttsSourceLabel: String,
    onToggleSequence: () -> Unit,
    onPlayLine: (com.speakflow.app.data.model.AcademyDialogueLine) -> Unit
) {
    val d = lesson.modelDialogue
    var showVietnamese by remember(lesson.id) { mutableStateOf(true) }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Hội thoại mẫu thực tế", style = MaterialTheme.typography.titleLarge)
        Text(d.contextVi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = onToggleSequence) {
                Icon(if (isPlayingSequence) Icons.Rounded.Stop else Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(if (isPlayingSequence) "Dừng nghe" else "Nghe toàn bộ hội thoại", fontSize = 13.sp)
            }
            FilledTonalButton(onClick = { showVietnamese = !showVietnamese }) {
                Text(if (showVietnamese) "Ẩn dịch Việt" else "Hiện dịch Việt", fontSize = 12.sp)
            }
        }
        Text("Nguồn phát âm thanh: $ttsSourceLabel", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

        d.lines.forEachIndexed { idx, line ->
            val isActive = idx == activeLineIndex
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (isActive) TealContainer else FlatSurface,
                border = if (isActive) BorderStroke(1.5.dp, TealPrimary) else null,
                modifier = Modifier.fillMaxWidth().clickable { onPlayLine(line) }
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(line.speaker, fontWeight = FontWeight.Bold, color = TealPrimary, fontSize = 12.sp, modifier = Modifier.weight(1f))
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Nghe câu", tint = TealPrimary, modifier = Modifier.size(16.dp))
                    }
                    Text(line.english, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                    if (showVietnamese) {
                        Text(line.vietnamese, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = FlatSurface),
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("✨ Cụm quan trọng & Cách nói tự nhiên:", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TealPrimary)
                d.importantExpressions.forEach { Text("• $it", fontSize = 12.sp, fontWeight = FontWeight.Medium) }
                d.naturalnessNotesVi.forEach { Text("💡 $it", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            }
        }
    }
}

@Composable
private fun FinalChallengeStage(
    lesson: AcademyLesson,
    selfCheckSelection: Set<Int>,
    isListening: Boolean,
    isProcessing: Boolean,
    partialText: String,
    remainingSec: Int,
    challengeResult: com.speakflow.app.engine.ExerciseEvaluationResult?,
    completedBanner: com.speakflow.app.data.model.SevenDimensionScore?,
    onToggleSelfCheck: (Int) -> Unit,
    onToggleMic: () -> Unit,
    onSubmitTyped: (String) -> Unit,
    onPlaySample: (String) -> Unit,
    onOpenReviewCenter: () -> Unit,
    onFinish: () -> Unit
) {
    val ch = lesson.finalChallenge
    var typed by remember(lesson.id) { mutableStateOf("") }
    var showTyped by remember(lesson.id) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = TealContainer.copy(alpha = 0.6f))
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Timer, null, tint = TealPrimary)
                    Spacer(Modifier.width(6.dp))
                    Text("Thử thách Speaking tổng kết · ${remainingSec}s", fontWeight = FontWeight.Bold, color = TealPrimary, fontSize = 16.sp)
                }
                Text(ch.scenarioVi, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(ch.promptEn, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(ch.promptVi, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                Text("🎯 Các ý cần nói đủ:", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                ch.requiredCheckpointsVi.forEach { cp -> Text("• $cp", fontSize = 12.sp) }

                Text("✨ Cụm nên dùng: ${ch.recommendedExpressions.joinToString("  |  ")}", fontSize = 12.sp, color = TealPrimary)

                Spacer(Modifier.height(4.dp))
                Text("Tự đánh giá sau khi nói (chạm để tick):", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                ch.selfCheckCriteriaVi.forEachIndexed { idx, crit ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth().clickable { onToggleSelfCheck(idx) }
                    ) {
                        Checkbox(checked = idx in selfCheckSelection, onCheckedChange = { onToggleSelfCheck(idx) })
                        Text(crit, fontSize = 12.sp)
                    }
                }

                if (isListening && partialText.isNotBlank()) {
                    Text("Đang ghi nhận: \"$partialText\"", color = TealPrimary, fontSize = 13.sp)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = onToggleMic,
                        enabled = !isProcessing,
                        colors = ButtonDefaults.buttonColors(containerColor = if (isListening) ScoreRed else TealPrimary)
                    ) {
                        Icon(if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            when {
                                isProcessing -> "Đang chấm..."
                                isListening -> "Dừng & Hoàn thành bài"
                                else -> "Bắt đầu nói thử thách"
                            },
                            fontSize = 13.sp
                        )
                    }
                    TextButton(onClick = { showTyped = !showTyped }) {
                        Text(if (showTyped) "Ẩn gõ tay" else "Nộp bằng gõ", fontSize = 12.sp)
                    }
                }

                if (showTyped) {
                    TextField(
                    colors = flatTextFieldColors(),
                    shape = FlatFieldShape,
                        value = typed,
                        onValueChange = { typed = it },
                        label = { Text("Gõ bài nói tiếng Anh của bạn") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(onClick = { onSubmitTyped(typed) }, enabled = typed.isNotBlank()) {
                        Text("Chấm & Hoàn thành bài")
                    }
                }
            }
        }

        if (completedBanner != null && challengeResult != null) {
            Surface(shape = RoundedCornerShape(16.dp), color = ScoreGreenBg) {
                Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.CheckCircle, null, tint = ScoreGreen)
                        Spacer(Modifier.width(6.dp))
                        Text("Chúc mừng! Bạn đã hoàn thành bài học!", fontWeight = FontWeight.Bold, color = ScoreGreen, fontSize = 15.sp)
                    }
                    Text(challengeResult.feedbackVi, fontSize = 13.sp)
                    Text("Đã lưu mẫu câu, từ vựng & lỗi hay gặp của bài này vào Trung tâm Ôn tập!", fontSize = 12.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = onOpenReviewCenter) { Text("Ôn tập ngay", fontSize = 12.sp) }
                        FilledTonalButton(onClick = onFinish) { Text("Về Lộ trình", fontSize = 12.sp) }
                    }
                }
            }
            SevenDimensionScoreCard(score = completedBanner, title = "Kết quả Speaking 7 tiêu chí")
        }

        var showSample by remember(lesson.id) { mutableStateOf(false) }
        FilledTonalButton(onClick = { showSample = !showSample }) {
            Text(if (showSample) "Ẩn bài mẫu tham khảo" else "Xem bài mẫu tham khảo", fontSize = 12.sp)
        }
        if (showSample) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = FlatSurface),
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Bài nói mẫu", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        IconButton(onClick = { onPlaySample(ch.sampleAnswerEn) }) {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, null, tint = TealPrimary)
                        }
                    }
                    Text(ch.sampleAnswerEn, fontSize = 14.sp)
                    Text(ch.sampleAnswerVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

/** Thanh tiến độ 9 bước: các đoạn mảnh liền nhau, chạm một đoạn để nhảy tới bước đó. */
@Composable
private fun LessonStepBar(currentStep: Int, onSelectStep: (Int) -> Unit) {
    val section = LessonSectionType.fromStep(currentStep)
    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            LessonSectionType.entries.forEach { sec ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(20.dp)
                        .clickable { onSelectStep(sec.stepNumber) },
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(if (sec.stepNumber <= currentStep) TealPrimary else FlatSurface)
                    )
                }
            }
        }
        Text(
            text = "Bước $currentStep/9 · ${section.titleVi}",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = TealPrimary
        )
    }
}
