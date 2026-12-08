package com.speakflow.app.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.speakflow.app.data.model.PronunciationReport
import com.speakflow.app.data.model.TroubleWord
import com.speakflow.app.data.model.UserProgress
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

    suspend fun recordPracticeReport(report: PronunciationReport) {
        context.progressDataStore.edit { prefs ->
            val current = prefs[progressKey]?.let {
                runCatching { json.decodeFromString<UserProgress>(it) }.getOrNull()
            } ?: UserProgress()

            val newSessions = current.completedSessions + 1
            val newTotalSeconds = current.totalSpeakingSeconds + (report.durationMs / 1000L).coerceAtLeast(3L)
            val newAvg = if (current.completedSessions == 0) {
                report.overallScore
            } else {
                ((current.averageScore * current.completedSessions) + report.overallScore) / newSessions
            }

            // Merge mispronounced words into Trouble Words bank
            val troubleMap = current.troubleWords.associateBy { it.word.lowercase() }.toMutableMap()
            for (issue in report.topIssues) {
                val key = issue.word.lowercase()
                val existing = troubleMap[key]
                troubleMap[key] = if (existing != null) {
                    existing.copy(
                        errorCount = existing.errorCount + 1,
                        tipVi = issue.tipVi
                    )
                } else {
                    TroubleWord(
                        word = issue.word,
                        ipa = issue.ipa,
                        tipVi = issue.tipVi,
                        errorCount = 1
                    )
                }
            }

            // Mark words pronounced correctly as making mastery progress
            for (fb in report.wordFeedbacks) {
                if (fb.similarity >= 0.85f) {
                    val key = fb.expectedWord.lowercase()
                    val existing = troubleMap[key]
                    if (existing != null) {
                        val updatedMastered = existing.masteredCount + 1
                        if (updatedMastered >= 3) {
                            troubleMap.remove(key)
                        } else {
                            troubleMap[key] = existing.copy(masteredCount = updatedMastered)
                        }
                    }
                }
            }

            val updated = current.copy(
                completedSessions = newSessions,
                totalSpeakingSeconds = newTotalSeconds,
                averageScore = newAvg.coerceIn(0, 100),
                troubleWords = troubleMap.values
                    .sortedByDescending { it.errorCount }
                    .take(25)
            )
            prefs[progressKey] = json.encodeToString(updated)
        }
    }

    suspend fun removeTroubleWord(word: String) {
        context.progressDataStore.edit { prefs ->
            val current = prefs[progressKey]?.let {
                runCatching { json.decodeFromString<UserProgress>(it) }.getOrNull()
            } ?: return@edit
            val updated = current.copy(
                troubleWords = current.troubleWords.filterNot { it.word.equals(word, ignoreCase = true) }
            )
            prefs[progressKey] = json.encodeToString(updated)
        }
    }
}
