package com.speakflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.speakflow.app.data.model.AcademyLessonSummary
import com.speakflow.app.data.model.LessonProgressRecord
import com.speakflow.app.data.model.LessonProgressStatus
import com.speakflow.app.data.model.LevelGroup
import com.speakflow.app.data.model.SpeakingLevelId
import com.speakflow.app.engine.RecommendationKind
import com.speakflow.app.ui.theme.FlatSurface
import com.speakflow.app.ui.theme.ScoreAmber
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.TealContainer
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.AcademyDashboardUiState

/**
 * Lộ trình học: gợi ý tiếp tục, chọn 1 trong 3 nhóm (Cơ bản / Trung cấp / Nâng cao)
 * và danh sách bài của nhóm đó. Mọi bài đều mở sẵn.
 */
fun LazyListScope.academyRoadmapItems(
    dash: AcademyDashboardUiState,
    onSelectLevel: (SpeakingLevelId) -> Unit,
    onOpenLesson: (lessonId: String, step: Int?) -> Unit,
    onOpenReviewCenter: () -> Unit
) {
    val index = dash.index
    if (dash.isLoading) {
        item(key = "acad_loading") {
            Row(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()
            }
        }
        return
    }
    if (index == null) {
        item(key = "acad_error") {
            Text(
                text = dash.loadError ?: "Không tải được lộ trình học.",
                color = Color.Red,
                fontSize = 13.sp
            )
        }
        return
    }

    val state = dash.progressState
    val currentGroup = state.currentLevel.group

    // 1. Gợi ý tiếp tục học (1 nút chính)
    val primaryRec = dash.recommendations.firstOrNull()
    if (primaryRec != null) {
        item(key = "acad_quick_actions") {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = TealContainer.copy(alpha = 0.65f))
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Tiếp tục học", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TealPrimary)
                    Text(primaryRec.titleVi, style = MaterialTheme.typography.titleMedium)
                    Text(primaryRec.reasonVi, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Button(
                        onClick = {
                            when (primaryRec.kind) {
                                RecommendationKind.DUE_REVIEW -> onOpenReviewCenter()
                                RecommendationKind.LEVEL_UP_READY -> primaryRec.targetLevel?.let(onSelectLevel)
                                else -> primaryRec.lessonId?.let { onOpenLesson(it, primaryRec.startStep) }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.PlayArrow, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(primaryRec.actionLabelVi, fontSize = 13.sp)
                    }
                }
            }
        }
    }

    // 2. Chọn nhóm trình độ
    item(key = "acad_level_selector") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            FlatSegmented(
                options = LevelGroup.entries.map { it.titleVi },
                selectedIndex = currentGroup.ordinal,
                onSelect = { i ->
                    val group = LevelGroup.entries[i]
                    if (group != currentGroup) onSelectLevel(group.levels.first())
                }
            )
            Text(
                text = currentGroup.descriptionVi,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    // 3. Bài học của nhóm (gộp các mức bên trong), mở sẵn toàn bộ
    val groupLessons = index.lessons
        .filter { it.levelId.group == currentGroup }
        .sortedBy { it.levelId.order * 1000 + it.orderInLevel }

    items(groupLessons, key = { it.id }) { summary ->
        AcademyLessonCard(
            summary = summary,
            record = state.lessonRecords[summary.id],
            onClick = { onOpenLesson(summary.id, null) }
        )
    }
}

@Composable
private fun AcademyLessonCard(
    summary: AcademyLessonSummary,
    record: LessonProgressRecord?,
    onClick: () -> Unit
) {
    val status = record?.status ?: LessonProgressStatus.UNLOCKED
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = FlatSurface),
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = summary.pillarId.titleVi,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TealPrimary,
                    modifier = Modifier.weight(1f)
                )
                when (status) {
                    LessonProgressStatus.COMPLETED -> Surface(shape = RoundedCornerShape(8.dp), color = ScoreGreenBg) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.CheckCircle, null, tint = ScoreGreen, modifier = Modifier.size(13.dp))
                            Spacer(Modifier.width(3.dp))
                            Text(
                                text = "${record?.bestScore ?: 0}/100",
                                color = ScoreGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    LessonProgressStatus.IN_PROGRESS -> Surface(shape = RoundedCornerShape(8.dp), color = ScoreAmberBg) {
                        Text(
                            text = "Bước ${record?.lastSectionStep ?: 1}/9",
                            color = ScoreAmber,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    else -> Unit
                }
            }

            Text(summary.title, style = MaterialTheme.typography.titleMedium)
            Text(
                text = summary.subtitleVi,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "9 bước · ~${summary.estimatedMinutes} phút",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(
                    onClick = onClick,
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
                ) {
                    Text(
                        text = when (status) {
                            LessonProgressStatus.COMPLETED -> "Luyện lại"
                            LessonProgressStatus.IN_PROGRESS -> "Học tiếp"
                            else -> "Nói ngay"
                        },
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}
