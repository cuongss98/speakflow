package com.speakflow.app.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.speakflow.app.data.model.AcademyAchievement
import com.speakflow.app.data.model.AcademyLesson
import com.speakflow.app.data.model.AcademyProgressState
import com.speakflow.app.data.model.AssessmentMethod
import com.speakflow.app.data.model.ExerciseAttemptRecord
import com.speakflow.app.data.model.LessonProgressRecord
import com.speakflow.app.data.model.LessonProgressStatus
import com.speakflow.app.data.model.PronunciationReport
import com.speakflow.app.data.model.ReviewItem
import com.speakflow.app.data.model.ReviewItemKind
import com.speakflow.app.data.model.SevenDimensionScore
import com.speakflow.app.data.model.SpeakingLevelId
import com.speakflow.app.data.model.TroubleWord
import com.speakflow.app.data.model.UserProgress
import com.speakflow.app.data.model.WordAssessmentStatus
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.math.roundToInt

private val Context.progressDataStore by preferencesDataStore(name = "speakflow_progress")

/**
 * 100% Offline local persistence for speaking stats, streak, and Pronunciation Trouble Words.
 */
class ProgressRepository(private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }
    private val progressKey = stringPreferencesKey("user_progress_json")
    private val academyKey = stringPreferencesKey("academy_progress_json")

    val progressFlow: Flow<UserProgress> = context.progressDataStore.data.map { prefs ->
        val raw = prefs[progressKey]
        if (raw.isNullOrBlank()) {
            UserProgress()
        } else {
            try {
                json.decodeFromString<UserProgress>(raw)
            } catch (_: Exception) {
                UserProgress()
            }
        }
    }

    val academyStateFlow: Flow<AcademyProgressState> = context.progressDataStore.data.map { prefs ->
        val raw = prefs[academyKey]
        if (raw.isNullOrBlank()) {
            AcademyProgressState()
        } else {
            try {
                json.decodeFromString<AcademyProgressState>(raw)
            } catch (_: Exception) {
                AcademyProgressState()
            }
        }
    }

    private val corruptKey = stringPreferencesKey("user_progress_json_corrupt")
    private val academyCorruptKey = stringPreferencesKey("academy_progress_json_corrupt")

    /**
     * Reads the stored progress. If the stored JSON cannot be decoded (e.g. after a schema
     * change) the raw text is kept under a separate key instead of being overwritten, so
     * the data is not silently lost.
     */
    private fun readForUpdate(prefs: androidx.datastore.preferences.core.MutablePreferences): UserProgress? {
        val raw = prefs[progressKey]
        if (raw.isNullOrBlank()) return null
        return try {
            json.decodeFromString<UserProgress>(raw)
        } catch (_: Exception) {
            prefs[corruptKey] = raw
            null
        }
    }

    suspend fun recordPracticeReport(report: PronunciationReport) {
        context.progressDataStore.edit { prefs ->
            val current = readForUpdate(prefs) ?: UserProgress()
            val updated = applyReport(current, report, LocalDate.now().toEpochDay())
            prefs[progressKey] = json.encodeToString(updated)
        }
    }

    /** Replaces the stored progress (used when restoring a backup). */
    suspend fun replaceProgress(progress: UserProgress) {
        context.progressDataStore.edit { prefs ->
            readForUpdate(prefs) // preserve an undecodable previous value, if any
            prefs[progressKey] = json.encodeToString(progress)
        }
    }

    suspend fun removeTroubleWord(word: String) {
        context.progressDataStore.edit { prefs ->
            val current = readForUpdate(prefs) ?: return@edit
            val updated = current.copy(
                troubleWords = current.troubleWords.filterNot { it.word.equals(word, ignoreCase = true) }
            )
            prefs[progressKey] = json.encodeToString(updated)
        }
    }

    // ==================== ACADEMY PROGRESS TRANSACTIONS ====================

    private fun readAcademyForUpdate(
        prefs: androidx.datastore.preferences.core.MutablePreferences
    ): AcademyProgressState? {
        val raw = prefs[academyKey]
        if (raw.isNullOrBlank()) return null
        return try {
            json.decodeFromString<AcademyProgressState>(raw)
        } catch (_: Exception) {
            prefs[academyCorruptKey] = raw
            null
        }
    }

    suspend fun getAcademyStateSnapshot(): AcademyProgressState = academyStateFlow.first()

    suspend fun setAcademyLevel(level: SpeakingLevelId) {
        context.progressDataStore.edit { prefs ->
            val current = readAcademyForUpdate(prefs) ?: AcademyProgressState()
            prefs[academyKey] = json.encodeToString(current.copy(currentLevel = level))
        }
    }

    suspend fun setUnlockAllLessons(unlockAll: Boolean) {
        context.progressDataStore.edit { prefs ->
            val current = readAcademyForUpdate(prefs) ?: AcademyProgressState()
            prefs[academyKey] = json.encodeToString(current.copy(unlockAllLessons = unlockAll))
        }
    }

    suspend fun saveSectionVisit(lessonId: String, sectionStep: Int) {
        context.progressDataStore.edit { prefs ->
            val current = readAcademyForUpdate(prefs) ?: AcademyProgressState()
            val updated = recordLessonSectionVisit(current, lessonId, sectionStep)
            prefs[academyKey] = json.encodeToString(updated)
        }
    }

    suspend fun saveAcademyExerciseAttempt(
        lesson: AcademyLesson,
        attempt: ExerciseAttemptRecord,
        dimensionScore: SevenDimensionScore,
        durationSec: Long,
        isSpeakingPractice: Boolean
    ) {
        val today = LocalDate.now().toEpochDay()
        context.progressDataStore.edit { prefs ->
            val current = readAcademyForUpdate(prefs) ?: AcademyProgressState()
            val updated = recordAcademyExerciseAttempt(
                state = current,
                lesson = lesson,
                attempt = attempt,
                dimensionScore = dimensionScore,
                durationSec = durationSec,
                isSpeakingPractice = isSpeakingPractice,
                todayEpochDay = today
            )
            prefs[academyKey] = json.encodeToString(updated)
        }
    }

    suspend fun saveLessonCompleted(
        lesson: AcademyLesson,
        finalScore: Int,
        dimensionScore: SevenDimensionScore,
        durationSec: Long
    ) {
        val today = LocalDate.now().toEpochDay()
        context.progressDataStore.edit { prefs ->
            val current = readAcademyForUpdate(prefs) ?: AcademyProgressState()
            val updated = completeAcademyLesson(
                state = current,
                lesson = lesson,
                finalScore = finalScore,
                dimensionScore = dimensionScore,
                durationSec = durationSec,
                todayEpochDay = today
            )
            prefs[academyKey] = json.encodeToString(updated)
        }
    }

    suspend fun saveReviewItemPracticed(itemId: String, passed: Boolean) {
        val today = LocalDate.now().toEpochDay()
        context.progressDataStore.edit { prefs ->
            val current = readAcademyForUpdate(prefs) ?: AcademyProgressState()
            val updated = markReviewItemPracticed(current, itemId, passed, today)
            prefs[academyKey] = json.encodeToString(updated)
        }
    }

    suspend fun replaceAcademyState(state: AcademyProgressState) {
        context.progressDataStore.edit { prefs ->
            readAcademyForUpdate(prefs)
            prefs[academyKey] = json.encodeToString(state)
        }
    }
}

/**
 * Pure progress update, kept outside the DataStore transaction so it can be unit tested.
 */
internal fun applyReport(
    current: UserProgress,
    report: PronunciationReport,
    todayEpochDay: Long
): UserProgress {
    // Free-talk reports have no target text: their accuracy is not measured, so they must
    // not move the average score or the word mastery counters.
    val isScored = report.targetText.isNotBlank()

    val newSessions = current.completedSessions + 1
    val newTotalSeconds = current.totalSpeakingSeconds + (report.durationMs / 1000L).coerceAtLeast(3L)

    // Older saves have no scoredSessions: fall back to completedSessions as the weight.
    val previousScored = if (current.scoredSessions == 0) current.completedSessions else current.scoredSessions
    val newScored = if (isScored) previousScored + 1 else previousScored
    val newAvg = when {
        !isScored -> current.averageScore
        previousScored == 0 -> report.overallScore
        else -> ((current.averageScore * previousScored) + report.overallScore) / newScored
    }

    val newStreak = when {
        current.lastPracticeEpochDay == 0L -> 1
        current.lastPracticeEpochDay == todayEpochDay -> current.streakDays.coerceAtLeast(1)
        current.lastPracticeEpochDay == todayEpochDay - 1 -> current.streakDays + 1
        else -> 1
    }

    val troubleMap = current.troubleWords.associateBy { it.word.lowercase() }.toMutableMap()
    val issueKeys = report.topIssues.map { it.word.lowercase() }.toSet()
    for (issue in report.topIssues) {
        val key = issue.word.lowercase()
        val existing = troubleMap[key]
        troubleMap[key] = if (existing != null) {
            existing.copy(errorCount = existing.errorCount + 1, tipVi = issue.tipVi)
        } else {
            TroubleWord(word = issue.word, ipa = issue.ipa, tipVi = issue.tipVi, errorCount = 1)
        }
    }

    // Mastery: only words truly spoken correctly in a scored report, never in the same
    // report where the word was just flagged as an issue.
    if (isScored) {
        val masteredThisReport = mutableSetOf<String>()
        for (fb in report.wordFeedbacks) {
            if (fb.status != WordAssessmentStatus.CORRECT || fb.similarity < 0.85f) continue
            val key = fb.expectedWord.lowercase()
            if (key in issueKeys || !masteredThisReport.add(key)) continue
            val existing = troubleMap[key] ?: continue
            val updatedMastered = existing.masteredCount + 1
            if (updatedMastered >= 3) {
                troubleMap.remove(key)
            } else {
                troubleMap[key] = existing.copy(masteredCount = updatedMastered)
            }
        }
    }

    return current.copy(
        streakDays = newStreak,
        lastPracticeEpochDay = todayEpochDay,
        completedSessions = newSessions,
        scoredSessions = newScored,
        totalSpeakingSeconds = newTotalSeconds,
        averageScore = newAvg.coerceIn(0, 100),
        troubleWords = troubleMap.values.sortedByDescending { it.errorCount }.take(25)
    )
}

// ==================== PURE ACADEMY PROGRESS REDUCERS (UNIT-TESTED) ====================

internal fun recordLessonSectionVisit(
    state: AcademyProgressState,
    lessonId: String,
    sectionStep: Int
): AcademyProgressState {
    val existing = state.lessonRecords[lessonId] ?: LessonProgressRecord(lessonId = lessonId)
    val nextStatus = if (existing.status == LessonProgressStatus.COMPLETED) {
        LessonProgressStatus.COMPLETED
    } else {
        LessonProgressStatus.IN_PROGRESS
    }
    val updatedRec = existing.copy(
        status = nextStatus,
        lastSectionStep = sectionStep.coerceIn(1, 9)
    )
    return state.copy(
        activeLessonId = if (nextStatus == LessonProgressStatus.IN_PROGRESS) lessonId else state.activeLessonId,
        lessonRecords = state.lessonRecords + (lessonId to updatedRec)
    )
}

internal fun recordAcademyExerciseAttempt(
    state: AcademyProgressState,
    lesson: AcademyLesson,
    attempt: ExerciseAttemptRecord,
    dimensionScore: SevenDimensionScore,
    durationSec: Long,
    isSpeakingPractice: Boolean,
    todayEpochDay: Long
): AcademyProgressState {
    val existing = state.lessonRecords[lesson.id] ?: LessonProgressRecord(lessonId = lesson.id)
    val status = if (existing.status == LessonProgressStatus.COMPLETED) {
        LessonProgressStatus.COMPLETED
    } else {
        LessonProgressStatus.IN_PROGRESS
    }
    val updatedRec = existing.copy(
        status = status,
        bestScore = maxOf(existing.bestScore, attempt.score),
        lastScore = attempt.score,
        practiceCount = existing.practiceCount + 1,
        totalTimeSec = existing.totalTimeSec + durationSec.coerceAtLeast(5L),
        lastPracticedEpochMs = attempt.timestampEpochMs,
        lastDimensionScore = blendDimensions(existing.lastDimensionScore, dimensionScore)
    )

    val updatedDaily = state.dailyPracticeSeconds.toMutableMap()
    updatedDaily[todayEpochDay] = (updatedDaily[todayEpochDay] ?: 0L) + durationSec.coerceAtLeast(5L)

    val updatedQueue = state.reviewQueue.toMutableList()
    if (attempt.score < 70) {
        val reviewId = "ex_${attempt.exerciseId}"
        val idx = updatedQueue.indexOfFirst { it.id == reviewId }
        if (idx >= 0) {
            val prev = updatedQueue[idx]
            updatedQueue[idx] = prev.copy(
                wrongCount = prev.wrongCount + 1,
                nextReviewEpochDay = todayEpochDay
            )
        } else {
            updatedQueue += ReviewItem(
                id = reviewId,
                lessonId = lesson.id,
                kind = ReviewItemKind.WEAK_TOPIC,
                promptVi = attempt.type.labelVi + " · " + lesson.title,
                targetEn = attempt.userResponse.ifBlank { lesson.title },
                noteVi = "Điểm gần nhất: ${attempt.score}/100 — nên luyện lại để tăng phản xạ.",
                wrongCount = 1,
                nextReviewEpochDay = todayEpochDay
            )
        }
    }

    val updatedState = state.copy(
        activeLessonId = if (status == LessonProgressStatus.IN_PROGRESS) lesson.id else state.activeLessonId,
        lessonRecords = state.lessonRecords + (lesson.id to updatedRec),
        recentAttempts = (listOf(attempt) + state.recentAttempts).take(60),
        reviewQueue = updatedQueue.take(80),
        dailyPracticeSeconds = trimRecentDays(updatedDaily, todayEpochDay),
        speakingPracticeCount = state.speakingPracticeCount + if (isSpeakingPractice) 1 else 0,
        cumulativeDimensions = blendDimensions(state.cumulativeDimensions, dimensionScore)
    )
    return evaluateAcademyAchievements(updatedState, attempt.timestampEpochMs)
}

internal fun completeAcademyLesson(
    state: AcademyProgressState,
    lesson: AcademyLesson,
    finalScore: Int,
    dimensionScore: SevenDimensionScore,
    durationSec: Long,
    todayEpochDay: Long,
    nowEpochMs: Long = System.currentTimeMillis()
): AcademyProgressState {
    val existing = state.lessonRecords[lesson.id] ?: LessonProgressRecord(lessonId = lesson.id)
    val updatedRec = existing.copy(
        status = LessonProgressStatus.COMPLETED,
        lastSectionStep = 9,
        bestScore = maxOf(existing.bestScore, finalScore),
        lastScore = finalScore,
        practiceCount = existing.practiceCount + 1,
        totalTimeSec = existing.totalTimeSec + durationSec.coerceAtLeast(15L),
        lastPracticedEpochMs = nowEpochMs,
        lastDimensionScore = blendDimensions(existing.lastDimensionScore, dimensionScore)
    )

    val queueMap = state.reviewQueue.associateBy { it.id }.toMutableMap()
    for (expr in lesson.expressions) {
        if (expr.id !in queueMap) {
            queueMap[expr.id] = ReviewItem(
                id = expr.id,
                lessonId = lesson.id,
                kind = ReviewItemKind.EXPRESSION,
                promptVi = expr.vietnamese,
                targetEn = expr.english,
                ipaOrHint = expr.ipa,
                noteVi = expr.contextVi,
                nextReviewEpochDay = todayEpochDay + 1L
            )
        }
    }
    for (voc in lesson.vocabulary) {
        if (voc.id !in queueMap) {
            queueMap[voc.id] = ReviewItem(
                id = voc.id,
                lessonId = lesson.id,
                kind = ReviewItemKind.VOCABULARY,
                promptVi = voc.meaningVi,
                targetEn = voc.phrase,
                ipaOrHint = voc.ipa,
                noteVi = voc.vietnameseMistakeVi,
                nextReviewEpochDay = todayEpochDay + 1L
            )
        }
    }
    for (mistake in lesson.commonMistakes) {
        if (mistake.id !in queueMap) {
            queueMap[mistake.id] = ReviewItem(
                id = mistake.id,
                lessonId = lesson.id,
                kind = ReviewItemKind.COMMON_MISTAKE,
                promptVi = "Sửa câu hay sai: \"${mistake.incorrectEn}\"",
                targetEn = mistake.naturalEn,
                ipaOrHint = mistake.correctEn,
                noteVi = mistake.explanationVi,
                nextReviewEpochDay = todayEpochDay
            )
        }
    }

    val updatedDaily = state.dailyPracticeSeconds.toMutableMap()
    updatedDaily[todayEpochDay] = (updatedDaily[todayEpochDay] ?: 0L) + durationSec.coerceAtLeast(15L)

    val updatedState = state.copy(
        activeLessonId = if (state.activeLessonId == lesson.id) null else state.activeLessonId,
        lessonRecords = state.lessonRecords + (lesson.id to updatedRec),
        masteredVocabIds = state.masteredVocabIds + lesson.vocabulary.map { it.id },
        masteredExpressionIds = state.masteredExpressionIds + lesson.expressions.map { it.id },
        reviewQueue = queueMap.values.toList().take(120),
        dailyPracticeSeconds = trimRecentDays(updatedDaily, todayEpochDay),
        speakingPracticeCount = state.speakingPracticeCount + 1,
        cumulativeDimensions = blendDimensions(state.cumulativeDimensions, dimensionScore)
    )
    return evaluateAcademyAchievements(updatedState, nowEpochMs)
}

internal fun markReviewItemPracticed(
    state: AcademyProgressState,
    itemId: String,
    passed: Boolean,
    todayEpochDay: Long
): AcademyProgressState {
    val updatedQueue = state.reviewQueue.map { item ->
        if (item.id != itemId) {
            item
        } else if (passed) {
            val nextMastery = (item.masteryLevel + 1).coerceAtMost(5)
            val intervalDays = when (nextMastery) {
                1 -> 1L
                2 -> 3L
                3 -> 7L
                else -> 14L
            }
            item.copy(
                masteryLevel = nextMastery,
                nextReviewEpochDay = todayEpochDay + intervalDays
            )
        } else {
            item.copy(
                masteryLevel = 0,
                wrongCount = item.wrongCount + 1,
                nextReviewEpochDay = todayEpochDay
            )
        }
    }
    return state.copy(
        reviewQueue = updatedQueue,
        speakingPracticeCount = state.speakingPracticeCount + 1
    )
}

private fun blendDimensions(old: SevenDimensionScore?, incoming: SevenDimensionScore): SevenDimensionScore {
    if (old == null) return incoming
    fun mix(a: Int, b: Int) = ((a * 0.65f) + (b * 0.35f)).roundToInt().coerceIn(0, 100)
    return SevenDimensionScore(
        fluency = mix(old.fluency, incoming.fluency),
        pronunciation = mix(old.pronunciation, incoming.pronunciation),
        vocabulary = mix(old.vocabulary, incoming.vocabulary),
        grammar = mix(old.grammar, incoming.grammar),
        coherence = mix(old.coherence, incoming.coherence),
        taskAchievement = mix(old.taskAchievement, incoming.taskAchievement),
        naturalness = mix(old.naturalness, incoming.naturalness),
        methodsUsed = (old.methodsUsed + incoming.methodsUsed).distinct()
    )
}

private fun trimRecentDays(map: MutableMap<Long, Long>, todayEpochDay: Long): Map<Long, Long> {
    val cutoff = todayEpochDay - 30L
    return map.filterKeys { it >= cutoff }
}

private fun evaluateAcademyAchievements(state: AcademyProgressState, nowMs: Long): AcademyProgressState {
    val unlocked = state.unlockedAchievements.associateBy { it.id }.toMutableMap()
    val completedCount = state.lessonRecords.values.count { it.status == LessonProgressStatus.COMPLETED }
    val highScoreCount = state.lessonRecords.values.count { it.bestScore >= 85 }

    fun unlock(id: String, title: String, desc: String) {
        if (id !in unlocked) {
            unlocked[id] = AcademyAchievement(id, title, desc, nowMs)
        }
    }

    if (state.speakingPracticeCount >= 1) {
        unlock("ach_first_speak", "Mở khóa phản xạ đầu tiên", "Hoàn thành bài thực hành nói đầu tiên.")
    }
    if (completedCount >= 1) {
        unlock("ach_first_lesson", "Hoàn thành bài học đầu tiên", "Chinh phục trọn vẹn 1 bài học Speaking 9 bước.")
    }
    if (completedCount >= 5) {
        unlock("ach_five_lessons", "Người nói tự tin", "Hoàn thành 5 bài học giao tiếp thực tế.")
    }
    if (highScoreCount >= 3) {
        unlock("ach_fluency_85", "Phản xạ sắc bén", "Đạt từ 85 điểm trở lên ở 3 bài học.")
    }
    if (state.masteredExpressionIds.size >= 16) {
        unlock("ach_16_expr", "Kho mẫu câu công sở & đời sống", "Thu thập 16+ mẫu câu giao tiếp thực tế.")
    }

    return state.copy(unlockedAchievements = unlocked.values.toList())
}
