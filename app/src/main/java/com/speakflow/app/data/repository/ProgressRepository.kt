package com.speakflow.app.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.speakflow.app.data.model.PronunciationReport
import com.speakflow.app.data.model.TroubleWord
import com.speakflow.app.data.model.UserProgress
import com.speakflow.app.data.model.WordAssessmentStatus
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.progressDataStore by preferencesDataStore(name = "speakflow_progress")

/**
 * 100% Offline local persistence for speaking stats, streak, and Pronunciation Trouble Words.
 */
class ProgressRepository(private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }
    private val progressKey = stringPreferencesKey("user_progress_json")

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

    private val corruptKey = stringPreferencesKey("user_progress_json_corrupt")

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
