package com.speakflow.app.ui.components

import com.speakflow.app.ui.theme.FlatFieldShape
import com.speakflow.app.ui.theme.flatTextFieldColors
import com.speakflow.app.ui.theme.FlatSurface
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.speakflow.app.data.model.AcademyExercise
import com.speakflow.app.data.model.AcademyExerciseType
import com.speakflow.app.data.model.SevenDimensionScore
import com.speakflow.app.engine.ExerciseEvaluationResult
import com.speakflow.app.ui.theme.IndigoContainer
import com.speakflow.app.ui.theme.IndigoSecondary
import com.speakflow.app.ui.theme.ScoreAmber
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.ScoreRedBg
import com.speakflow.app.ui.theme.TealContainer
import com.speakflow.app.ui.theme.TealPrimary
import kotlin.random.Random

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AcademyExerciseCard(
    exercise: AcademyExercise,
    result: ExerciseEvaluationResult?,
    isListeningThis: Boolean,
    isProcessing: Boolean,
    partialText: String,
    roleplayTurnIndex: Int,
    timedRemainingSec: Int,
    isTimedRunningThis: Boolean,
    onPlayAudio: (text: String, assetPath: String?, slow: Boolean) -> Unit,
    onSubmitObjective: (userText: String, selectedOption: String, ordering: List<String>) -> Unit,
    onToggleSpeakingMic: () -> Unit,
    onResetRoleplay: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = FlatSurface),
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // Header badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    if (!exercise.practiceTag.isNullOrBlank()) {
                        Surface(shape = RoundedCornerShape(8.dp), color = TealContainer) {
                            Text(
                                text = exercise.practiceTag,
                                color = TealPrimary,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Surface(shape = RoundedCornerShape(8.dp), color = IndigoContainer) {
                        Text(
                            text = exercise.type.labelVi,
                            color = IndigoSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                if (result != null) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (result.isPassed) ScoreGreenBg else ScoreAmberBg
                    ) {
                        Text(
                            text = "${result.score}/100",
                            color = if (result.isPassed) ScoreGreen else ScoreAmber,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Text(
                text = exercise.instructionVi,
                style = MaterialTheme.typography.titleMedium,
                fontSize = 15.sp
            )

            if (exercise.promptEn.isNotBlank()) {
                Text(
                    text = exercise.promptEn,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            if (exercise.promptVi.isNotBlank()) {
                Text(
                    text = exercise.promptVi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Audio playback bar when audioTextEn is provided
            val audioPrompt = exercise.audioTextEn
            if (!audioPrompt.isNullOrBlank()) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilledTonalButton(
                        onClick = { onPlayAudio(audioPrompt, exercise.audioAssetPath, false) },
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (exercise.audioAssetPath != null) "Nghe audio" else "Nghe mẫu (TTS)",
                            fontSize = 12.sp
                        )
                    }
                    FilledTonalButton(
                        onClick = { onPlayAudio(audioPrompt, exercise.audioAssetPath, true) },
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("0.72x", fontSize = 12.sp)
                    }
                }
            }

            // Type-specific interaction body
            when (exercise.type) {
                AcademyExerciseType.MULTIPLE_CHOICE,
                AcademyExerciseType.LISTEN_AND_CHOOSE,
                AcademyExerciseType.CONVERSATION_COMPLETION,
                AcademyExerciseType.VOCABULARY_IN_CONTEXT -> {
                    var selected by remember(exercise.id) { mutableStateOf("") }
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        exercise.options.forEach { option ->
                            val isSelected = selected == option
                            val isCorrectOpt = result != null && option.equals(exercise.expectedAnswer, ignoreCase = true)
                            val bgColor = when {
                                result != null && isCorrectOpt -> ScoreGreenBg
                                result != null && isSelected && !isCorrectOpt -> ScoreRedBg
                                isSelected -> TealContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = bgColor,
                                border = if (isSelected) BorderStroke(1.5.dp, TealPrimary) else null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selected = option
                                        onSubmitObjective("", option, emptyList())
                                    }
                            ) {
                                Text(
                                    text = option,
                                    fontSize = 14.sp,
                                    fontWeight = if (isSelected || isCorrectOpt) FontWeight.SemiBold else FontWeight.Normal,
                                    modifier = Modifier.padding(11.dp)
                                )
                            }
                        }
                    }
                }

                AcademyExerciseType.FILL_IN_THE_BLANK -> {
                    var input by remember(exercise.id) { mutableStateOf("") }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        TextField(
                    colors = flatTextFieldColors(),
                    shape = FlatFieldShape,
                            value = input,
                            onValueChange = { input = it },
                            placeholder = { Text("Nhập từ / cụm từ...", fontSize = 13.sp) },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        Button(
                            onClick = { onSubmitObjective(input, "", emptyList()) },
                            enabled = input.isNotBlank()
                        ) {
                            Text("Kiểm tra", fontSize = 13.sp)
                        }
                    }
                }

                AcademyExerciseType.SENTENCE_ORDERING,
                AcademyExerciseType.DIALOGUE_ORDERING -> {
                    val shuffled = remember(exercise.id) {
                        exercise.orderingItems.shuffled(Random(exercise.id.hashCode()))
                    }
                    val picked = remember(exercise.id) { mutableStateListOf<String>() }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text("Thứ tự bạn chọn:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(4.dp))
                            if (picked.isEmpty()) {
                                Text("Chạm các mảnh bên dưới để xếp theo thứ tự đúng...", fontSize = 12.sp, color = Color.Gray)
                            } else {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    picked.forEachIndexed { idx, item ->
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = TealContainer,
                                            modifier = Modifier.clickable { picked.removeAt(idx) }
                                        ) {
                                            Text(
                                                text = "${idx + 1}. $item",
                                                fontSize = 13.sp,
                                                color = TealPrimary,
                                                fontWeight = FontWeight.Medium,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        shuffled.filter { it !in picked }.forEach { item ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = FlatSurface,
                                modifier = Modifier.clickable { picked.add(item) }
                            ) {
                                Text(
                                    text = item,
                                    fontSize = 13.sp,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { onSubmitObjective("", "", picked.toList()) },
                            enabled = picked.size == exercise.orderingItems.size
                        ) {
                            Text("Kiểm tra thứ tự", fontSize = 13.sp)
                        }
                        TextButton(onClick = { picked.clear() }) {
                            Text("Xếp lại", fontSize = 12.sp)
                        }
                    }
                }

                // Speaking & Mixed Speaking/Text Modes
                else -> {
                    if (exercise.rolePlayTurns.isNotEmpty()) {
                        val turn = exercise.rolePlayTurns.getOrElse(roleplayTurnIndex) { exercise.rolePlayTurns.last() }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = IndigoContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Lượt ${roleplayTurnIndex + 1}/${exercise.rolePlayTurns.size} · ${exercise.rolePlayPartnerVi ?: "Đối tác"}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = IndigoSecondary
                                    )
                                    IconButton(onClick = onResetRoleplay, modifier = Modifier.size(24.dp)) {
                                        Icon(Icons.Rounded.Refresh, contentDescription = "Chơi lại", modifier = Modifier.size(16.dp))
                                    }
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "\"${turn.partnerLineEn}\"",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = { onPlayAudio(turn.partnerLineEn, null, false) },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Nghe", tint = TealPrimary, modifier = Modifier.size(16.dp))
                                    }
                                }
                                Text(turn.partnerLineVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("🎯 Nhiệm vụ: ${turn.learnerGoalVi}", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = TealPrimary)
                            }
                        }
                    }

                    if (exercise.suggestedStructureVi.isNotEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = ScoreAmberBg.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text("📌 Gợi ý cấu trúc trả lời:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                exercise.suggestedStructureVi.forEach { step ->
                                    Text(step, fontSize = 12.sp)
                                }
                            }
                        }
                    }

                    if (isTimedRunningThis) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, tint = ScoreRed, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "Đang đếm ngược: ${timedRemainingSec}s",
                                color = ScoreRed,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }

                    if (isListeningThis && partialText.isNotBlank()) {
                        Text(
                            text = "Bạn đang nói: \"$partialText\"",
                            fontSize = 13.sp,
                            color = TealPrimary,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    var typedFallback by remember(exercise.id) { mutableStateOf("") }
                    var showTypedInput by remember(exercise.id) { mutableStateOf(false) }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = onToggleSpeakingMic,
                            enabled = !isProcessing,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isListeningThis) ScoreRed else TealPrimary
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = if (isListeningThis) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = when {
                                    isProcessing -> "Đang chấm..."
                                    isListeningThis -> "Dừng & Chấm"
                                    else -> "Nhấn để nói"
                                },
                                fontSize = 13.sp
                            )
                        }

                        TextButton(onClick = { showTypedInput = !showTypedInput }) {
                            Text(if (showTypedInput) "Ẩn ô gõ" else "Gõ thử", fontSize = 12.sp)
                        }
                    }

                    if (showTypedInput) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextField(
                    colors = flatTextFieldColors(),
                    shape = FlatFieldShape,
                                value = typedFallback,
                                onValueChange = { typedFallback = it },
                                placeholder = { Text("Nhập câu tiếng Anh của bạn...", fontSize = 12.sp) },
                                modifier = Modifier.weight(1f),
                                maxLines = 3
                            )
                            FilledTonalButton(
                                onClick = { onSubmitObjective(typedFallback, "", emptyList()) },
                                enabled = typedFallback.isNotBlank()
                            ) {
                                Text("Chấm", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }

            // Evaluation Feedback & Reference Samples
            if (result != null) {
                ExerciseFeedbackPanel(
                    exercise = exercise,
                    result = result,
                    onPlaySuggestion = { text -> onPlayAudio(text, null, false) }
                )
            }
        }
    }
}

@Composable
fun ExerciseFeedbackPanel(
    exercise: AcademyExercise,
    result: ExerciseEvaluationResult,
    onPlaySuggestion: (String) -> Unit
) {
    val bg = if (result.isPassed) ScoreGreenBg.copy(alpha = 0.65f) else ScoreAmberBg.copy(alpha = 0.65f)
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bg,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (result.isPassed) Icons.Rounded.CheckCircle else Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = if (result.isPassed) ScoreGreen else ScoreAmber,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = result.feedbackVi,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            val report = result.pronunciationReport
            if (report != null && report.wordFeedbacks.isNotEmpty() && report.targetText.isNotBlank()) {
                WordPronunciationHeatmap(
                    feedbacks = report.wordFeedbacks,
                    onWordTap = { fb -> onPlaySuggestion(fb.expectedWord) }
                )
            }

            if (!exercise.mechanicalVietlishExample.isNullOrBlank()) {
                Text(
                    text = "⚠️ Tránh nói máy móc: \"${exercise.mechanicalVietlishExample}\"",
                    fontSize = 12.sp,
                    color = ScoreRed
                )
            }

            val suggestion = result.naturalSuggestionEn
            if (!suggestion.isNullOrBlank()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "✨ Mẫu tự nhiên: \"$suggestion\"",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TealPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { onPlaySuggestion(suggestion) }, modifier = Modifier.size(26.dp)) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Nghe mẫu", tint = TealPrimary, modifier = Modifier.size(16.dp))
                    }
                }
            }

            if (exercise.alternativeAnswers.isNotEmpty()) {
                Text(
                    text = "💬 Cách diễn đạt khác: ${exercise.alternativeAnswers.joinToString("  |  ")}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (result.missedConceptHintsVi.isNotEmpty()) {
                Text(
                    text = "💡 Gợi ý ý còn thiếu: ${result.missedConceptHintsVi.joinToString(", ")}",
                    fontSize = 11.sp,
                    color = ScoreAmber
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SevenDimensionScoreCard(
    score: SevenDimensionScore,
    title: String = "Đánh giá Speaking 7 tiêu chí",
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = FlatSurface),
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "${score.overall}/100",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TealPrimary
                )
            }

            val rows = listOf(
                "Độ trôi chảy (Fluency)" to score.fluency,
                "Phát âm (Pronunciation)" to score.pronunciation,
                "Từ vựng (Vocabulary)" to score.vocabulary,
                "Ngữ pháp (Grammar)" to score.grammar,
                "Tính mạch lạc (Coherence)" to score.coherence,
                "Hoàn thành mục tiêu (Task)" to score.taskAchievement,
                "Độ tự nhiên (Naturalness)" to score.naturalness
            )
            rows.forEach { (label, value) ->
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(label, fontSize = 12.sp)
                        Text("$value%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TealPrimary)
                    }
                    LinearProgressIndicator(
                        progress = { (value / 100f).coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth().height(6.dp),
                        color = when {
                            value >= 80 -> ScoreGreen
                            value >= 65 -> TealPrimary
                            else -> ScoreAmber
                        }
                    )
                }
            }

            if (score.methodsUsed.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    score.methodsUsed.forEach { method ->
                        Surface(shape = RoundedCornerShape(6.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                            Text(
                                text = "Đo bằng: ${method.labelVi}",
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
