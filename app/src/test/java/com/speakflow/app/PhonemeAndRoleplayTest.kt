package com.speakflow.app

import com.speakflow.app.data.model.DialogueTurn
import com.speakflow.app.engine.PhonemeDictionary
import com.speakflow.app.engine.isRelevantAnswer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PhonemeAndRoleplayTest {

    private val turn = DialogueTurn(
        id = "t", aiPrompt = "q", aiPromptVi = "q", suggestedNaturalResponse = "a",
        alternativeNaturalResponse = "a", expectedKeywords = listOf("deadline", "friday"),
        naturalUpgradeTip = ""
    )

    @Test
    fun approximateIpaHandlesCommonSpellingPatterns() {
        assertTrue(PhonemeDictionary.lookupIpa("bridge").contains("dʒ"))
        assertTrue(PhonemeDictionary.lookupIpa("knock").startsWith("/n"))
        assertTrue(PhonemeDictionary.lookupIpa("centre").contains("s"))
    }

    @Test
    fun thTipOnlyWhenSpokenWordLosesTheSound() {
        val (category, _) = PhonemeDictionary.diagnoseErrorVi("think", "sink")
        assertTrue(category.contains("TH"))
        // Same /θ/ in both words: no TH blame, falls back to the generic tip.
        val (generic, _) = PhonemeDictionary.diagnoseErrorVi("think", "thank")
        assertEquals("Phát âm & Trọng âm", generic)
    }

    @Test
    fun clusterTipOnlyWhenClusterIsLost() {
        val (category, _) = PhonemeDictionary.diagnoseErrorVi("strong", "song")
        assertTrue(category.contains("Cụm phụ âm"))
    }

    @Test
    fun relevantAnswerNeedsKeywordOrEnoughWords() {
        assertTrue(isRelevantAnswer(turn, "We can finish by Friday"))
        assertTrue(isRelevantAnswer(turn, "I think we should talk about this a bit more later"))
        assertFalse(isRelevantAnswer(turn, "Yes okay"))
        assertTrue(isRelevantAnswer(turn.copy(expectedKeywords = emptyList()), "Yes"))
    }
}
