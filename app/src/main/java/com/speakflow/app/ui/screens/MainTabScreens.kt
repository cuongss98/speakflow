package com.speakflow.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.speakflow.app.data.model.PracticeMode
import com.speakflow.app.data.model.SnBook
import com.speakflow.app.ui.theme.FlatSurface
import com.speakflow.app.ui.theme.TealContainer
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.SpeakFlowViewModel
import com.speakflow.app.ui.viewmodel.SpeakNowViewModel

/** Tab "Nói nhanh": gộp thư viện tình huống và khóa Speak Now. */
@Composable
fun QuickSpeakScreen(
    viewModel: SpeakFlowViewModel,
    speakNowViewModel: SpeakNowViewModel,
    onOpenScenario: (String, PracticeMode) -> Unit,
    onOpenSpeakNowLesson: (SnBook, Int) -> Unit
) {
    var section by rememberSaveable { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize()) {
        FlatSegmented(
            options = listOf("Tình huống", "Khóa Speak Now"),
            selectedIndex = section,
            onSelect = { section = it },
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp)
        )
        Box(Modifier.weight(1f)) {
            if (section == 0) {
                ScenarioLibraryScreen(viewModel = viewModel, onOpenScenario = onOpenScenario)
            } else {
                SpeakNowCourseScreen(viewModel = speakNowViewModel, onOpenLesson = onOpenSpeakNowLesson)
            }
        }
    }
}

/** Tab "Tôi": tiến độ, ôn tập và các công cụ phụ. */
@Composable
fun MeScreen(
    dueReviewCount: Int,
    onOpenProgress: () -> Unit,
    onOpenReview: () -> Unit,
    onOpenPronunciationBank: () -> Unit,
    onOpenModels: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Tôi", style = MaterialTheme.typography.titleLarge)
        MeRow(
            icon = Icons.Rounded.BarChart,
            title = "Tiến độ học",
            subtitle = "Điểm 7 kỹ năng và thành tích",
            onClick = onOpenProgress
        )
        MeRow(
            icon = Icons.Rounded.Replay,
            title = "Ôn tập",
            subtitle = if (dueReviewCount > 0) "$dueReviewCount mục đến hạn ôn" else "Chưa có mục nào đến hạn",
            onClick = onOpenReview
        )
        MeRow(
            icon = Icons.Rounded.AutoStories,
            title = "Sổ lỗi phát âm",
            subtitle = "Các từ bạn hay phát âm sai",
            onClick = onOpenPronunciationBank
        )
        MeRow(
            icon = Icons.Rounded.Memory,
            title = "Mô hình AI và sao lưu",
            subtitle = "Tải mô hình, xuất và nhập dữ liệu",
            onClick = onOpenModels
        )
    }
}

@Composable
private fun MeRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(FlatSurface)
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(TealContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = TealPrimary, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(
            Icons.Rounded.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/** Bộ chọn phẳng nhiều ô, thay cho TabRow/viền. */
@Composable
fun FlatSegmented(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(FlatSurface)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        options.forEachIndexed { index, label ->
            val isSelected = index == selectedIndex
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (isSelected) TealPrimary else Color.Transparent)
                    .clickable { onSelect(index) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    fontSize = 14.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
