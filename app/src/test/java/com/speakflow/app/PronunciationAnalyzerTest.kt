package com.speakflow.app

import com.speakflow.app.data.model.WordAssessmentStatus
import com.speakflow.app.engine.PhonemeDictionary
import com.speakflow.app.engine.PronunciationAnalyzer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PronunciationAnalyzerTest {

    @Test
    fun perfectSentenceScoresHigh() {
        val target = "Yesterday I wrapped up the client report"
        val report = PronunciationAnalyzer.analyzeShadowing(
            targetText = target,
            spokenText = target,
            durationMs = 3_200L,
            hesitationPercent = 12
        )
        assertTrue("Expected overall >= 90, got ${report.overallScore}", report.overallScore >= 90)
        assertTrue(report.topIssues.isEmpty())
    }

    @Test
    fun detectsMissingEndingSoundAndGeneratesVietnameseTip() {
        val report = PronunciationAnalyzer.analyzeShadowing(
            targetText = "No major blockers on my end",
            spokenText = "No major blocker on my end",
            durationMs = 2_600L,
            hesitationPercent = 15
        )
        val blockerFeedback = report.wordFeedbacks.first { it.expectedWord == "blockers" }
        assertTrue(
            blockerFeedback.status == WordAssessmentStatus.MISPRONOUNCED ||
                blockerFeedback.similarity < 1.0f
        )
        val (category, tip) = PhonemeDictionary.diagnoseErrorVi("blockers", "blocker")
        assertTrue(category.contains("âm cuối", ignoreCase = true))
        assertTrue(tip.contains("blockers"))
    }

    @Test
    fun detectsTextbookPhrasingAndSuggestsNaturalEnglish() {
        val tip = PronunciationAnalyzer.detectNaturalnessTip("I want to ask about the deadline")
        assertTrue(tip != null && tip.contains("wondering", ignoreCase = true))
    }

    @Test
    fun ipaLookupCoversOfficeItAndProcurementVocabulary() {
        assertEquals("/ˈskedʒuːl/", PhonemeDictionary.lookupIpa("schedule"))
        assertEquals("/ˈkɑːliːɡ/", PhonemeDictionary.lookupIpa("colleague"))
        assertEquals("/kæʃ/", PhonemeDictionary.lookupIpa("cache"))
        assertEquals("/ˈskiːmə/", PhonemeDictionary.lookupIpa("schema"))
        assertEquals("/prəˈkjʊrmənt/", PhonemeDictionary.lookupIpa("procurement"))
        assertEquals("/kwoʊˈteɪʃən/", PhonemeDictionary.lookupIpa("quotation"))
        assertTrue(PhonemeDictionary.sentenceToIpa("Check the cache latency").contains("kæʃ"))
    }
}
