package com.speakflow.app.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BusinessCenter
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Coffee
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.OfflineBolt
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import com.speakflow.app.ui.viewmodel.AcademyViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.speakflow.app.data.model.PracticeMode
import com.speakflow.app.data.model.ScenarioCategory
import com.speakflow.app.data.model.SpeakingScenario
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.IndigoSecondary
import com.speakflow.app.ui.theme.ScoreRed
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.SpeakFlowViewModel

@Composable
fun HomeScreen(
    viewModel: SpeakFlowViewModel,
    academyViewModel: AcademyViewModel,
    onOpenScenario: (String, PracticeMode) -> Unit,
    onOpenAcademyLesson: (String, Int?) -> Unit,
    onOpenAcademyReview: () -> Unit,
    onOpenAcademyProgress: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    val allScenarios by viewModel.allScenarios.collectAsState()
    val activeRoleplayMode by viewModel.roleplayEngine.activeModeLabel.collectAsState()
    val academyDash by academyViewModel.dashboardState.collectAsState()

    var homeModeTab by remember { mutableIntStateOf(0) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredScenarios = allScenarios.filter { scenario ->
        val matchesCategory = uiState.selectedCategoryFilter == null || scenario.category == uiState.selectedCategoryFilter
        val q = searchQuery.trim()
        val matchesQuery = q.isEmpty() ||
            scenario.title.contains(q, ignoreCase = true) ||
            scenario.subtitleVi.contains(q, ignoreCase = true) ||
            scenario.contextTagVi.contains(q, ignoreCase = true) ||
            scenario.category.labelVi.contains(q, ignoreCase = true)
        matchesCategory && matchesQuery
    }

    val groupedByTopic = remember(filteredScenarios) {
        filteredScenarios.groupBy { it.category }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            HeroBanner(
                streakDays = progress.streakDays,
                avgScore = progress.averageScore,
                speakingMinutes = (progress.totalSpeakingSeconds / 60L).toInt(),
                troubleWordCount = progress.troubleWords.size,
                activeModeLabel = activeRoleplayMode
            )
        }

        item {
            TabRow(selectedTabIndex = homeModeTab) {
                Tab(
                    selected = homeModeTab == 0,
                    onClick = { homeModeTab = 0 },
                    text = { Text("Lộ trình 350–990", fontSize = 13.sp, fontWeight = FontWeight.SemiBold) }
                )
                Tab(
                    selected = homeModeTab == 1,
                    onClick = { homeModeTab = 1 },
                    text = { Text("Tình huống nhanh (${allScenarios.size})", fontSize = 13.sp, fontWeight = FontWeight.SemiBold) }
                )
            }
        }

        if (homeModeTab == 0) {
            academyRoadmapItems(
                dash = academyDash,
                isLessonUnlocked = academyViewModel::isLessonUnlocked,
                onSelectLevel = academyViewModel::selectLevel,
                onToggleUnlockAll = academyViewModel::toggleUnlockAll,
                onSelectPillar = academyViewModel::setPillarFilter,
                onOpenLesson = onOpenAcademyLesson,
                onOpenReviewCenter = onOpenAcademyReview,
                onOpenProgress = onOpenAcademyProgress
            )
        } else {
        item {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Thư viện tình huống",
                        style = MaterialTheme.typography.titleLarge
                    )
                    FilledTonalButton(
                        onClick = { showCreateDialog = true },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Tạo bài riêng", fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Tìm bài theo chủ đề, ngữ cảnh (VD: sân bay, PR, RFQ...)", fontSize = 13.sp) },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = uiState.selectedCategoryFilter == null,
                            onClick = { viewModel.setCategoryFilter(null) },
                            label = { Text("Tất cả (${allScenarios.size})") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = uiState.selectedCategoryFilter == ScenarioCategory.DAILY_LIFE,
                            onClick = { viewModel.setCategoryFilter(ScenarioCategory.DAILY_LIFE) },
                            label = { Text("Đời thường") },
                            leadingIcon = { Icon(Icons.Rounded.Coffee, null, modifier = Modifier.size(16.dp)) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = uiState.selectedCategoryFilter == ScenarioCategory.WORKPLACE,
                            onClick = { viewModel.setCategoryFilter(ScenarioCategory.WORKPLACE) },
                            label = { Text("Công sở") },
                            leadingIcon = { Icon(Icons.Rounded.BusinessCenter, null, modifier = Modifier.size(16.dp)) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = uiState.selectedCategoryFilter == ScenarioCategory.TECH_IT,
                            onClick = { viewModel.setCategoryFilter(ScenarioCategory.TECH_IT) },
                            label = { Text("Công nghệ IT") },
                            leadingIcon = { Icon(Icons.Rounded.Code, null, modifier = Modifier.size(16.dp)) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = uiState.selectedCategoryFilter == ScenarioCategory.PROCUREMENT,
                            onClick = { viewModel.setCategoryFilter(ScenarioCategory.PROCUREMENT) },
                            label = { Text("Thu mua") },
                            leadingIcon = { Icon(Icons.Rounded.LocalShipping, null, modifier = Modifier.size(16.dp)) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = uiState.selectedCategoryFilter == ScenarioCategory.CUSTOM,
                            onClick = { viewModel.setCategoryFilter(ScenarioCategory.CUSTOM) },
                            label = { Text("Cá nhân") },
                            leadingIcon = { Icon(Icons.Rounded.Person, null, modifier = Modifier.size(16.dp)) }
                        )
                    }
                }
            }
        }

        groupedByTopic.forEach { (category, topicScenarios) ->
            item(key = "header_${category.name}") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${category.labelVi} · ${category.labelEn}",
                        style = MaterialTheme.typography.titleMedium,
                        color = TealPrimary
                    )
                    Text(
                        text = "${topicScenarios.size} bài",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            items(topicScenarios, key = { it.id }) { scenario ->
                ScenarioCard(
                    scenario = scenario,
                    onStartShadowing = { onOpenScenario(scenario.id, PracticeMode.SHADOWING) },
                    onStartRoleplay = { onOpenScenario(scenario.id, PracticeMode.ROLEPLAY) },
                    onDelete = if (scenario.isCustom) {
                        { viewModel.deleteCustomScenario(scenario.id) }
                    } else null
                )
            }
        }
        }

        item { Spacer(Modifier.height(12.dp)) }
    }

    if (showCreateDialog) {
        CreateCustomScenarioDialog(
            onDismiss = { showCreateDialog = false },
            onSave = { title, cat, role, ctx, sentences ->
                showCreateDialog = false
                viewModel.createCustomScenario(title, cat, role, ctx, sentences) { created ->
                    onOpenScenario(created.id, PracticeMode.SHADOWING)
                }
            }
        )
    }
}

@Composable
private fun CreateCustomScenarioDialog(
    onDismiss: () -> Unit,
    onSave: (String, ScenarioCategory, String, String, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(ScenarioCategory.CUSTOM) }
    var partnerRole by remember { mutableStateOf("International Colleague") }
    var contextVi by remember { mutableStateOf("") }
    var sentences by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tạo kịch bản cá nhân (Không giới hạn)", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Tên tình huống (VD: Đàm phán hợp đồng Q4)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(ScenarioCategory.entries) { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat.labelVi, fontSize = 11.sp) }
                        )
                    }
                }
                OutlinedTextField(
                    value = partnerRole,
                    onValueChange = { partnerRole = it },
                    label = { Text("Vai đối thoại (VD: Supplier / CTO)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = sentences,
                    onValueChange = { sentences = it },
                    label = { Text("Các câu tiếng Anh muốn luyện (mỗi dòng 1 câu)") },
                    placeholder = { Text("Could we review the unit cost breakdown?\nWe rolled back the release to restore stability.") },
                    minLines = 3,
                    maxLines = 6,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = contextVi,
                    onValueChange = { contextVi = it },
                    label = { Text("Ghi chú ngắn (tùy chọn)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(title, category, partnerRole, contextVi, sentences) },
                enabled = title.isNotBlank() && sentences.isNotBlank()
            ) {
                Text("Tạo & Luyện ngay")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        }
    )
}

@Composable
private fun HeroBanner(
    streakDays: Int,
    avgScore: Int,
    speakingMinutes: Int,
    troubleWordCount: Int,
    activeModeLabel: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.linearGradient(listOf(TealPrimary, Color(0xFF115E59), IndigoSecondary)),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(18.dp)
    ) {
        Column {
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White.copy(alpha = 0.18f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.OfflineBolt,
                        contentDescription = null,
                        tint = Color(0xFF99F6E4),
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Personal Full Edition · $activeModeLabel",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            Text(
                text = "SpeakFlow AI Coach",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Full offline không giới hạn · Đời thường, Công sở, IT & Thu mua.",
                color = Color.White.copy(alpha = 0.88f),
                fontSize = 13.sp,
                lineHeight = 18.sp
            )

            Spacer(Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                HeroStat("Chuỗi ngày", "${streakDays}d")
                HeroStat("Điểm TB", if (avgScore > 0) "$avgScore" else "--")
                HeroStat("Đã nói", "${speakingMinutes}p")
                HeroStat("Từ cần sửa", "$troubleWordCount")
            }
        }
    }
}

@Composable
private fun HeroStat(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(label, color = Color.White.copy(alpha = 0.78f), fontSize = 11.sp)
    }
}

@Composable
private fun ScenarioCard(
    scenario: SpeakingScenario,
    onStartShadowing: () -> Unit,
    onStartRoleplay: () -> Unit,
    onDelete: (() -> Unit)? = null
) {
    val (badgeBg, badgeFg) = when (scenario.category) {
        ScenarioCategory.DAILY_LIFE -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        ScenarioCategory.WORKPLACE -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        ScenarioCategory.TECH_IT -> Color(0xFFDBEAFE) to Color(0xFF1E40AF)
        ScenarioCategory.PROCUREMENT -> Color(0xFFFEF3C7) to Color(0xFF92400E)
        ScenarioCategory.CUSTOM -> Color(0xFFF3E8FF) to Color(0xFF6B21A8)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, BorderSubtle)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(shape = RoundedCornerShape(8.dp), color = badgeBg) {
                    val contextPart = if (scenario.contextTagVi.isNotBlank()) " · ${scenario.contextTagVi}" else ""
                    Text(
                        text = "${scenario.category.labelVi}$contextPart · ${scenario.level.label.substringBefore(" ")}",
                        color = badgeFg,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "~${scenario.estimatedMinutes} phút",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (onDelete != null) {
                        IconButton(onClick = onDelete, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Xóa bài", tint = ScoreRed, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(scenario.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(2.dp))
            Text(
                text = scenario.subtitleVi,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(10.dp))
            val previewExpr = scenario.keyExpressions.take(2).joinToString("  •  ") { "\"${it.first}\"" }
            Text(
                text = "Cụm tự nhiên: $previewExpr",
                fontSize = 12.sp,
                color = TealPrimary,
                fontWeight = FontWeight.Medium
            )

            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartShadowing,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Sửa phát âm", fontSize = 13.sp)
                }
                OutlinedButton(
                    onClick = onStartRoleplay,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Nhập vai AI", fontSize = 13.sp)
                }
            }
        }
    }
}
