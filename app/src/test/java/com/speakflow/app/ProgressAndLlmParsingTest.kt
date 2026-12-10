package com.speakflow.app

import com.speakflow.app.data.model.PronunciationIssue
import com.speakflow.app.data.model.PronunciationReport
import com.speakflow.app.data.model.TroubleWord
import com.speakflow.app.data.model.UserProgress
import com.speakflow.app.data.model.WordAssessmentStatus
import com.speakflow.app.data.model.WordFeedback
import com.speakflow.app.data.repository.applyReport
import com.speakflow.app.engine.extractField
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressAndLlmParsingTest {

    private fun report(
        target: String,
        score: Int,
        feedbacks: List<WordFeedback> = emptyList(),
        issues: List<PronunciationIssue> = emptyList()
    ) = PronunciationReport(
        targetText = target, spokenText = "x", overallScore = score, accuracyScore = score,
        fluencyScore = score, completenessScore = score, estimatedWpm = 120, fillerWordCount = 0,
        hesitationPercent = 10, wordFeedbacks = feedbacks, topIssues = issues,
        naturalnessTipVi = null, durationMs = 5_000L
    )

    private fun correct(word: String) = WordFeedback(word, word, "/$word/", WordAssessmentStatus.CORRECT, 1f)

    @Test
    fun freeTalkDoesNotChangeAverageOrMastery() {
        val current = UserProgress(
            completedSessions = 1, scoredSessions = 1, averageScore = 60,
            troubleWords = listOf(TroubleWord("cache", "/kæʃ/", "tip"))
        )
        val updated = applyReport(current, report("", 100, listOf(correct("cache"))), 100L)
        assertEquals(60, updated.averageScore)
        assertEquals(2, updated.completedSessions)
        assertEquals(0, updated.troubleWords.first().masteredCount)
    }

    @Test
    fun wordFlaggedInSameReportIsNotMastered() {
        val current = UserProgress(troubleWords = listOf(TroubleWord("cache", "/kæʃ/", "tip")))
        val issue = PronunciationIssue("cache", "/kæʃ/", "cat", "tip")
        val updated = applyReport(current, report("cache cache", 70, listOf(correct("cache")), listOf(issue)), 100L)
        val word = updated.troubleWords.first()
        assertEquals(2, word.errorCount)
        assertEquals(0, word.masteredCount)
    }

    @Test
    fun wordIsRemovedAfterThreeCorrectReports() {
        var p = UserProgress(troubleWords = listOf(TroubleWord("cache", "/kæʃ/", "tip")))
        repeat(3) { p = applyReport(p, report("cache", 90, listOf(correct("cache"))), 100L) }
        assertTrue(p.troubleWords.isEmpty())
    }

    @Test
    fun streakIncrementsOnConsecutiveDaysAndResetsAfterGap() {
        var p = applyReport(UserProgress(), report("a", 80), 100L)
        assertEquals(1, p.streakDays)
        p = applyReport(p, report("a", 80), 100L)
        assertEquals(1, p.streakDays)
        p = applyReport(p, report("a", 80), 101L)
        assertEquals(2, p.streakDays)
        p = applyReport(p, report("a", 80), 105L)
        assertEquals(1, p.streakDays)
    }

    @Test
    fun extractFieldReadsMultilineValues() {
        val raw = "REPLY: Sounds good.\nLet's sync tomorrow.\nBETTER: I'd suggest we sync.\nTIP_VI: Nói tự nhiên hơn"
        assertEquals("Sounds good.\nLet's sync tomorrow.", extractField(raw, "REPLY"))
        assertEquals("I'd suggest we sync.", extractField(raw, "BETTER"))
        assertEquals("Nói tự nhiên hơn", extractField(raw, "TIP_VI"))
        assertNull(extractField("no fields here", "REPLY"))
    }
}
