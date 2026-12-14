package com.speakflow.app.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.speakflow.app.data.model.SnActivity
import com.speakflow.app.data.model.SnBook
import com.speakflow.app.data.model.SnCourse
import com.speakflow.app.data.model.SnLesson
import com.speakflow.app.data.model.SnLine
import com.speakflow.app.data.model.SnTrack
import com.speakflow.app.data.model.SnUnit
import com.speakflow.app.ui.theme.BorderSubtle
import com.speakflow.app.ui.theme.IndigoContainer
import com.speakflow.app.ui.theme.ScoreAmberBg
import com.speakflow.app.ui.theme.TealContainer
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.SpeakNowLoad
import com.speakflow.app.ui.viewmodel.SpeakNowViewModel

// ---------------------------------------------------------------------------------------------
// Course overview: book selector, then the units (8 × 4 lessons in Speak Now, 11 × 1 in Speaking Naturally)
// ---------------------------------------------------------------------------------------------

@Composable
fun SpeakNowCourseScreen(viewModel: SpeakNowViewModel, onOpenLesson: (SnBook, Int) -> Unit) {
    val load by viewModel.load.collectAsState()
    val book by viewModel.book.collectAsState()
    Column(Modifier.fillMaxSize()) {
        BookSelector(book, viewModel::selectBook)
        when (val state = load) {
            SpeakNowLoad.Loading -> CenteredBox { CircularProgressIndicator() }
            is SpeakNowLoad.Failed -> CenteredBox {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Không đọc được dữ liệu ${state.book.title}", fontWeight = FontWeight.SemiBold)
                    Text(state.message, style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.padding(4.dp))
                    Button(onClick = viewModel::reload) { Text("Thử lại") }
                }
            }
            is SpeakNowLoad.Ready -> CourseList(state.course) { lesson -> onOpenLesson(state.book, lesson) }
        }
    }
}

@Composable
private fun BookSelector(selected: SnBook, onSelect: (SnBook) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()) // eight books do not fit a narrow phone
            .padding(start = 16.dp, end = 16.dp, top = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SnBook.entries.forEach { b ->
            FilterChip(selected = b == selected, onClick = { onSelect(b) }, label = { Text(b.title) })
        }
    }
}

@Composable
private fun CourseList(course: SnCourse, onOpenLesson: (Int) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(course.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            val lessons = course.units.sumOf { it.lessons.size }
            val tracks = course.units.sumOf { u -> u.lessons.sumOf { it.tracks.size } }
            Text(
                "${course.units.size} unit · $lessons bài · $tracks bài nghe – có audio gốc, chạy offline",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        items(course.units, key = { it.unit }) { unit ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, BorderSubtle),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = TealContainer, shape = RoundedCornerShape(8.dp)) {
                            Text(
                                "Unit ${unit.unit}",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                color = TealPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        Text(unit.topic ?: "", fontWeight = FontWeight.SemiBold)
                        if (unit.video != null) {
                            Spacer(Modifier.weight(1f))
                            Text("🎬 video", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    Spacer(Modifier.padding(4.dp))
                    unit.lessons.forEach { lesson ->
                        LessonRow(lesson, onClick = { onOpenLesson(lesson.lesson) })
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonRow(lesson: SnLesson, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("${lesson.lesson}.", modifier = Modifier.width(32.dp), fontWeight = FontWeight.Bold, color = TealPrimary)
        Column(Modifier.weight(1f)) {
            Text(lesson.title ?: "Lesson ${lesson.lesson}")
            Text(lessonSummary(lesson), style = MaterialTheme.typography.bodySmall)
        }
        Icon(Icons.Rounded.PlayArrow, contentDescription = null, tint = TealPrimary)
    }
}

private fun lessonSummary(lesson: SnLesson): String =
    lesson.tracks.groupingBy { it.activityType }.eachCount().entries
        .sortedBy { it.key.ordinal }
        .joinToString(" · ") { "${it.value} ${it.key.labelVi.lowercase()}" }
        .let { base -> lesson.vocabulary?.drills?.size?.takeIf { it > 0 }?.let { "$base · $it câu ngắn" } ?: base }
        .ifBlank { "Tài liệu đọc & mẫu câu (không có audio)" }

// ---------------------------------------------------------------------------------------------
// Lesson detail: tracks with audio, transcript, pronunciation items, vocabulary drills
// ---------------------------------------------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpeakNowLessonScreen(viewModel: SpeakNowViewModel, book: SnBook, lessonNumber: Int, onBack: () -> Unit) {
    val load by viewModel.load.collectAsState()
    val playback by viewModel.playback.collectAsState()
    LaunchedEffect(book) { viewModel.selectBook(book) } // e.g. after process death the default book is loaded
    DisposableEffect(lessonNumber) { onDispose { viewModel.stopAudio() } }

    val course = (load as? SpeakNowLoad.Ready)?.takeIf { it.book == book }?.course
    val unit = course?.units?.firstOrNull { u -> u.lessons.any { it.lesson == lessonNumber } }
    val lesson = unit?.lessons?.firstOrNull { it.lesson == lessonNumber }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("${book.title} · Lesson $lessonNumber", style = MaterialTheme.typography.labelMedium)
                        Text(lesson?.title ?: "", style = MaterialTheme.typography.titleMedium)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { padding ->
        if (lesson == null) {
            CenteredBox(Modifier.padding(padding)) {
                if (load is SpeakNowLoad.Failed) Text("Không đọc được dữ liệu ${book.title}")
                else if (course == null) CircularProgressIndicator()
                else Text("Không tìm thấy bài $lessonNumber")
            }
            return@Scaffold
        }
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(padding).fillMaxSize()
        ) {
            item { SpeedSelector(playback.speed, viewModel::setSpeed) }
            playback.error?.let { item { Text(it, color = MaterialTheme.colorScheme.error) } }
            items(lesson.tracks, key = { it.id }) { track ->
                TrackCard(
                    track,
                    isPlaying = playback.playingId == viewModel.playerId(track),
                    onToggle = { viewModel.toggleTrack(track) }
                )
            }
            lesson.vocabulary?.takeIf { it.drills.isNotEmpty() }?.let { vocab ->
                item { DrillsCard(vocab.drills) }
            }
            lesson.readingWriting?.let { rw ->
                item { ExpandableTextCard("Đọc – viết (worksheet)", rw.text, rw.answers) }
            }
            unit?.let { unitMaterials(it, monospace = book == SnBook.SPEAK_NOW_2) }
        }
    }
}

@Composable
private fun SpeedSelector(speed: Float, onSpeed: (Float) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Tốc độ:", style = MaterialTheme.typography.bodyMedium)
        listOf(0.75f, 1f).forEach { s ->
            FilterChip(selected = speed == s, onClick = { onSpeed(s) }, label = { Text(if (s == 1f) "1.0×" else "${s}×") })
        }
    }
}

@Composable
private fun TrackCard(track: SnTrack, isPlaying: Boolean, onToggle: () -> Unit) {
    var showText by rememberSaveable(track.id) { mutableStateOf(false) }
    var showAnswer by rememberSaveable(track.id + "_ans") { mutableStateOf(false) }
    val tag = when (track.activityType) {
        SnActivity.CONVERSATION -> TealContainer
        SnActivity.PRONUNCIATION, SnActivity.PHRASES -> IndigoContainer
        else -> ScoreAmberBg
    }
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderSubtle),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(color = tag, shape = RoundedCornerShape(8.dp)) {
                    Text(
                        listOfNotNull(track.activityType.labelVi, track.part).joinToString(" "),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelMedium
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    "tr. ${track.page} · ${formatDuration(track.durationMs)}",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f)
                )
                FilledTonalIconButton(onClick = onToggle) {
                    Icon(
                        if (isPlaying) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                        contentDescription = if (isPlaying) "Dừng" else "Nghe"
                    )
                }
            }
            track.instruction?.let {
                Spacer(Modifier.padding(2.dp))
                Text(it, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            }
            TextButton(onClick = { showText = !showText }) {
                Icon(if (showText) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null)
                val what = if (track.activityType == SnActivity.PHRASES) "cụm câu" else "lời thoại"
                Text(if (showText) "Ẩn $what" else "Hiện $what")
            }
            if (showText) {
                when (track.activityType) {
                    SnActivity.PRONUNCIATION, SnActivity.PHRASES -> track.groups.forEach { group ->
                        group.heading?.let { Text(it, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 6.dp)) }
                        group.items.forEach { Text("• $it", modifier = Modifier.padding(start = 8.dp, top = 2.dp)) }
                    }
                    else -> Transcript(track.turns)
                }
            }
            if (track.extraSentences.isNotEmpty()) {
                HorizontalDivider(Modifier.padding(vertical = 8.dp), color = BorderSubtle)
                TextButton(onClick = { showAnswer = !showAnswer }) {
                    val n = track.extraSentences.size
                    Text(if (showAnswer) "Ẩn đáp án $n câu thêm" else "Xem đáp án $n câu thêm")
                }
                if (showAnswer) track.extraSentences.forEach { LineText(it) }
            }
        }
    }
}

@Composable
private fun Transcript(turns: List<SnLine>) {
    var lastItem: Int? = null
    turns.forEach { line ->
        if (line.item != null && line.item != lastItem) {
            Text("Phần ${line.item}", style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(top = 6.dp))
            lastItem = line.item
        }
        LineText(line)
    }
}

@Composable
private fun LineText(line: SnLine) {
    Row(Modifier.padding(vertical = 3.dp)) {
        line.speaker?.let {
            Text("$it:", fontWeight = FontWeight.SemiBold, color = TealPrimary, modifier = Modifier.width(84.dp))
        }
        Text(line.text, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun DrillsCard(drills: List<SnLine>) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderSubtle),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Câu thoại ngắn (${drills.size})", fontWeight = FontWeight.SemiBold)
            Text("Từ worksheet từ vựng – dùng để luyện nói câu ngắn.", style = MaterialTheme.typography.bodySmall)
            val shown = if (expanded) drills else drills.take(4)
            shown.forEach { LineText(it) }
            if (drills.size > 4) {
                TextButton(onClick = { expanded = !expanded }) { Text(if (expanded) "Thu gọn" else "Xem tất cả") }
            }
        }
    }
}

/** Unit-level material, shown under every lesson of the unit: video transcript/cloze and grammar. */
private fun LazyListScope.unitMaterials(unit: SnUnit, monospace: Boolean) {
    val video = unit.video
    val hasAny = (video != null && (video.script.isNotEmpty() || video.clozeText != null)) || unit.grammar.isNotEmpty()
    if (!hasAny) return
    item(key = "unit_header") {
        Text(
            "Tài liệu Unit ${unit.unit}${unit.topic?.let { " – $it" } ?: ""}",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
    if (video != null && video.script.isNotEmpty()) {
        item(key = "video_script") { TranscriptCard("Lời thoại video (${formatDuration(video.durationMs)})", video.script) }
    }
    val cloze = video?.clozeText
    if (video != null && cloze != null) {
        item(key = "video_cloze") {
            val answers = video.clozeAnswers.takeIf { it.isNotEmpty() }?.joinToString("\n") { "${it.n}. ${it.answer}" }
            ExpandableTextCard("Video – điền từ (worksheet)", cloze, answers)
        }
    }
    unit.grammar.forEachIndexed { i, doc ->
        item(key = "grammar_$i") {
            val title = doc.title ?: if (doc.id.startsWith("SN")) "Ngữ pháp (worksheet)" else "Ngữ pháp: ${doc.id}"
            ExpandableTextCard(title, doc.text, answers = null, monospace = monospace)
        }
    }
}

@Composable
private fun TranscriptCard(title: String, lines: List<SnLine>) {
    var expanded by rememberSaveable(title) { mutableStateOf(false) }
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderSubtle),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                Modifier.fillMaxWidth().clickable { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null)
            }
            if (expanded) lines.forEach { LineText(it) }
        }
    }
}

@Composable
private fun ExpandableTextCard(title: String, text: String, answers: String?, monospace: Boolean = true) {
    var expanded by rememberSaveable(title) { mutableStateOf(false) }
    var showAnswers by rememberSaveable(title + "_ans") { mutableStateOf(false) }
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderSubtle),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                Modifier.fillMaxWidth().clickable { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null)
            }
            if (expanded) {
                // Worksheet text keeps the PDF layout (columns, blanks), so it is shown monospaced.
                val family = if (monospace) FontFamily.Monospace else FontFamily.Default
                Text(text, fontFamily = family, style = MaterialTheme.typography.bodySmall)
                if (answers != null) {
                    TextButton(onClick = { showAnswers = !showAnswers }) { Text(if (showAnswers) "Ẩn đáp án" else "Xem đáp án") }
                    if (showAnswers) Text(answers, fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun CenteredBox(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) { content() }
}

internal fun formatDuration(ms: Long?): String {
    if (ms == null || ms <= 0) return "--:--"
    val total = (ms + 500) / 1000
    return "%d:%02d".format(total / 60, total % 60)
}
