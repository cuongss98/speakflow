package com.speakflow.app.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.speakflow.app.data.model.PronunciationReport
import com.speakflow.app.data.model.WordAssessmentStatus
import com.speakflow.app.data.model.WordFeedback
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.ScoreAmber
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.ScoreRedBg
import com.speakflow.app.ui.theme.TealPrimary

@Composable
fun MicControlPanel(
    isListening: Boolean,
    amplitude: Float,
    partialText: String,
    hintLabel: String,
    onToggleMic: () -> Unit,
    modifier: Modifier = Modifier,
    isProcessing: Boolean = false
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when {
            isProcessing -> {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                    Text(
                        text = "Đang gửi & phân tích phát âm...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TealPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(Modifier.height(10.dp))
            }
            isListening -> {
                LiveWaveformBars(amplitude = amplitude)
                Spacer(Modifier.height(6.dp))
                Text(
                    text = partialText.ifBlank { "Đang nghe bạn nói tiếng Anh... (nói xong nhấn nút đỏ để Gửi)" },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(10.dp))
            }
            else -> {
                Text(
                    text = hintLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(10.dp))
            }
        }

        val buttonSize by animateDpAsState(
            targetValue = if (isListening) 72.dp else 64.dp,
            animationSpec = tween(180),
            label = "micSize"
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                onClick = { if (!isProcessing) onToggleMic() },
                shape = CircleShape,
                color = when {
                    isProcessing -> Color(0xFF94A3B8)
                    isListening -> ScoreRed
                    else -> TealPrimary
                },
                shadowElevation = 6.dp,
                modifier = Modifier.size(buttonSize)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                        contentDescription = if (isListening) "Dừng và gửi" else "Bắt đầu nói",
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            if (isListening) {
                Button(
                    onClick = onToggleMic,
                    colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Gửi câu nói", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun LiveWaveformBars(amplitude: Float) {
    val multipliers = listOf(0.45f, 0.75f, 1.0f, 0.85f, 0.6f, 0.95f, 0.7f, 0.4f)
    Row(
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.height(34.dp)
    ) {
        multipliers.forEach { mult ->
            val h by animateDpAsState(
                targetValue = (8 + (amplitude.coerceIn(0.08f, 1f) * 26f * mult)).dp,
                animationSpec = tween(90),
                label = "bar"
            )
            Box(
                modifier = Modifier
                    .width(5.dp)
                    .height(h)
                    .clip(RoundedCornerShape(4.dp))
                    .background(TealPrimary)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WordPronunciationHeatmap(
    feedbacks: List<WordFeedback>,
    onWordTap: (WordFeedback) -> Unit,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        feedbacks.forEach { fb ->
            val (bg, fg) = when (fb.status) {
                WordAssessmentStatus.CORRECT -> ScoreGreenBg to ScoreGreen
                WordAssessmentStatus.MISPRONOUNCED -> ScoreRedBg to ScoreRed
                WordAssessmentStatus.MISSING -> ScoreAmberBg to ScoreAmber
                WordAssessmentStatus.EXTRA -> Color(0xFFE2E8F0) to Color(0xFF475569)
            }
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = bg,
                modifier = Modifier.clickable { onWordTap(fb) }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = fb.expectedWord,
                            color = fg,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                        if (fb.status != WordAssessmentStatus.CORRECT) {
                            Spacer(Modifier.width(3.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "Nghe phát âm chuẩn",
                                tint = fg,
                                modifier = Modifier.size(13.dp)
                            )
                        }
                    }
                    if (fb.expectedIpa.isNotBlank()) {
                        Text(
                            text = fb.expectedIpa,
                            color = fg.copy(alpha = 0.8f),
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ScoreSummaryCard(
    report: PronunciationReport,
    modifier: Modifier = Modifier
) {
    val scoreColor = when {
        report.overallScore >= 85 -> ScoreGreen
        report.overallScore >= 65 -> ScoreAmber
        else -> ScoreRed
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Điểm tổng thể", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        text = "${report.overallScore}/100",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = scoreColor
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MiniMetric("Phát âm", "${report.accuracyScore}%")
                    MiniMetric("Trôi chảy", "${report.fluencyScore}%")
                    MiniMetric("Tốc độ", "${report.estimatedWpm} WPM")
                }
            }

            if (report.naturalnessTipVi != null) {
                Spacer(Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                ) {
                    Text(
                        text = "💡 ${report.naturalnessTipVi}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun MiniMetric(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
        Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
