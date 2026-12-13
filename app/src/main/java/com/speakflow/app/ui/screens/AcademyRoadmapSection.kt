package com.speakflow.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.speakflow.app.data.model.AcademyLessonSummary
import com.speakflow.app.data.model.AcademyPillarId
import com.speakflow.app.data.model.LessonProgressRecord
import com.speakflow.app.data.model.LessonProgressStatus
import com.speakflow.app.data.model.SpeakingLevelId
import com.speakflow.app.engine.LearningRecommendation
import com.speakflow.app.engine.RecommendationKind
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.IndigoContainer
import com.speakflow.app.ui.theme.IndigoSecondary
import com.speakflow.app.ui.theme.ScoreAmber
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.ScoreGreen
import com.speakflow.app.ui.theme.ScoreGreenBg
import com.speakflow.app.ui.theme.TealContainer
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.AcademyDashboardUiState

fun LazyListScope.academyRoadmapItems(
    dash: AcademyDashboardUiState,
    isLessonUnlocked: (AcademyLessonSummary) -> Boolean,
    onSelectLevel: (SpeakingLevelId) -> Unit,
    onToggleUnlockAll: () -> Unit,
    onSelectPillar: (AcademyPillarId?) -> Unit,
    onOpenLesson: (lessonId: String, step: Int?) -> Unit,
    onOpenReviewCenter: () -> Unit,
    onOpenProgress: () -> Unit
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
    val currentSpec = index.levels.firstOrNull { it.id == state.currentLevel }

    // 1. Practice-First Resume / Quick Start Card + Review/Progress Pills
    item(key = "acad_quick_actions") {
        val primaryRec = dash.recommendations.firstOrNull()
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            if (primaryRec != null) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = TealContainer.copy(alpha = 0.65f)),
                    border = BorderStroke(1.dp, TealPrimary.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("⚡ Tiếp tục nói ngay (Practice First)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TealPrimary)
                        Text(primaryRec.titleVi, style = MaterialTheme.typography.titleMedium)
                        Text(primaryRec.reasonVi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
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

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(
                    onClick = onOpenReviewCenter,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Rounded.Replay, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Ôn tập (${dash.dueReviewCount})", fontSize = 12.sp)
                }
                OutlinedButton(
                    onClick = onOpenProgress,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Rounded.BarChart, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Tiến độ 7 kỹ năng", fontSize = 12.sp)
                }
            }
        }
    }

    // 2. Learning Level Selection (TOEIC 350 - 990)
    item(key = "acad_level_selector") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Tầng trình độ (Tham chiếu TOEIC 350–990)", style = MaterialTheme.typography.titleMedium)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SpeakingLevelId.entries, key = { it.name }) { lvl ->
                    FilterChip(
                        selected = state.currentLevel == lvl,
                        onClick = { onSelectLevel(lvl) },
                        label = { Text("${lvl.shortTitle} · ${lvl.toeicRange}", fontSize = 12.sp) }
                    )
                }
            }

            if (currentSpec != null) {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, BorderSubtle)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "${currentSpec.id.shortTitle} (${currentSpec.id.cefrHint}) · TOEIC ${currentSpec.id.toeicRange}",
                            fontWeight = FontWeight.Bold,
                            color = TealPrimary,
                            fontSize = 14.sp
                        )
                        Text("🎯 Mục tiêu: ${currentSpec.learningObjectives.firstOrNull().orEmpty()}", fontSize = 12.sp)
                        Text(
                            text = "⏱ Phản xạ mục tiêu: ≤ ${currentSpec.targetResponseSpeedSec}s · ${currentSpec.targetWpmRange} · ${currentSpec.conversationLengthDesc}",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    // 3. Smart Recommendations Strip (if more than 1)
    if (dash.recommendations.size > 1) {
        item(key = "acad_recs") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Gợi ý cá nhân hóa cho bạn", style = MaterialTheme.typography.titleMedium)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(dash.recommendations.drop(1), key = { it.id }) { rec ->
                        RecommendationMiniCard(
                            rec = rec,
                            onClick = {
                                when (rec.kind) {
                                    RecommendationKind.DUE_REVIEW -> onOpenReviewCenter()
                                    RecommendationKind.LEVEL_UP_READY -> rec.targetLevel?.let(onSelectLevel)
                                    else -> rec.lessonId?.let { onOpenLesson(it, rec.startStep) }
                                }
                            }
                        )
                    }
                }
            }
        }
    }

    // 4. Pillar filter & Unlock-all toggle + Lessons for current level
    item(key = "acad_roadmap_header") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Lộ trình bài học · ${state.currentLevel.shortTitle}", style = MaterialTheme.typography.titleMedium)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Mở tất cả", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.width(4.dp))
                    Switch(checked = state.unlockAllLessons, onCheckedChange = { onToggleUnlockAll() })
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                item {
                    FilterChip(
                        selected = dash.selectedPillarFilter == null,
                        onClick = { onSelectPillar(null) },
                        label = { Text("Trong tầng này", fontSize = 11.sp) }
                    )
                }
                items(AcademyPillarId.entries, key = { it.name }) { pillar ->
                    FilterChip(
                        selected = dash.selectedPillarFilter == pillar,
                        onClick = { onSelectPillar(pillar) },
                        label = { Text(pillar.titleVi, fontSize = 11.sp) }
                    )
                }
            }
        }
    }

    val roadmapLessons = if (dash.selectedPillarFilter == null) {
        index.lessons.filter { it.levelId == state.currentLevel }.sortedBy { it.orderInLevel }
    } else {
        index.lessons.filter { it.pillarId == dash.selectedPillarFilter }.sortedBy { it.levelId.order * 10 + it.orderInLevel }
    }

    items(roadmapLessons, key = { it.id }) { summary ->
        val record = state.lessonRecords[summary.id]
        val unlocked = isLessonUnlocked(summary)
        AcademyLessonCard(
            summary = summary,
            record = record,
            isUnlocked = unlocked,
            onClick = { if (unlocked) onOpenLesson(summary.id, null) }
        )
    }

    // 5. Full 25-topic Curriculum Catalog overview
    item(key = "acad_topic_catalog") {
        val topicsToShow = if (dash.selectedPillarFilter == null) {
            index.topics.take(8)
        } else {
            index.topics.filter { it.pillarId == dash.selectedPillarFilter }
        }
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, BorderSubtle)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Danh mục ${index.topics.size} chủ đề giao tiếp (5 trụ cột)", style = MaterialTheme.typography.titleMedium)
                topicsToShow.forEach { topic ->
                    val statusTag = if (topic.lessonIds.isNotEmpty()) "${topic.lessonIds.size} bài sẵn sàng" else "Mở rộng sắp tới"
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("• ${topic.titleVi}", fontSize = 12.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                        Text(statusTag, fontSize = 11.sp, color = if (topic.lessonIds.isNotEmpty()) TealPrimary else MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun RecommendationMiniCard(
    rec: LearningRecommendation,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, BorderSubtle),
        modifier = Modifier.width(235.dp).clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.AutoAwesome, null, tint = IndigoSecondary, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text(rec.actionLabelVi, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = IndigoSecondary)
            }
            Text(rec.titleVi, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 2)
            Text(rec.reasonVi, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
        }
    }
}

@Composable
private fun AcademyLessonCard(
    summary: AcademyLessonSummary,
    record: LessonProgressRecord?,
    isUnlocked: Boolean,
    onClick: () -> Unit
) {
    val status = record?.status ?: LessonProgressStatus.UNLOCKED
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) Color.White else Color(0xFFF8FAFC)
        ),
        border = BorderStroke(1.dp, if (status == LessonProgressStatus.COMPLETED) ScoreGreen.copy(alpha = 0.45f) else BorderSubtle),
        modifier = Modifier.fillMaxWidth().clickable(enabled = isUnlocked, onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(shape = RoundedCornerShape(8.dp), color = IndigoContainer) {
                    Text(
                        text = "${summary.levelId.shortTitle} · ${summary.pillarId.titleVi}",
                        color = IndigoSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                when {
                    !isUnlocked -> Icon(Icons.Rounded.Lock, contentDescription = "Đã khóa", tint = Color.Gray, modifier = Modifier.size(18.dp))
                    status == LessonProgressStatus.COMPLETED -> Surface(shape = RoundedCornerShape(8.dp), color = ScoreGreenBg) {
                        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.CheckCircle, null, tint = ScoreGreen, modifier = Modifier.size(13.dp))
                            Spacer(Modifier.width(3.dp))
                            Text("${record?.bestScore ?: 0}/100", color = ScoreGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    status == LessonProgressStatus.IN_PROGRESS -> Surface(shape = RoundedCornerShape(8.dp), color = ScoreAmberBg) {
                        Text(
                            text = "Bước ${record?.lastSectionStep ?: 1}/9",
                            color = ScoreAmber,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    else -> Icon(Icons.Rounded.LockOpen, contentDescription = "Sẵn sàng", tint = TealPrimary, modifier = Modifier.size(16.dp))
                }
            }

            Text(summary.title, style = MaterialTheme.typography.titleMedium)
            Text(summary.subtitleVi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "9 bước thực hành · ~${summary.estimatedMinutes} phút",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (isUnlocked) {
                    Button(
                        onClick = onClick,
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                        shape = RoundedCornerShape(10.dp),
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
                } else {
                    Text("Hoàn thành bài trước để mở", fontSize = 11.sp, color = Color.Gray)
                }
            }
        }
    }
}
