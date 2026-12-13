package com.speakflow.app

import com.speakflow.app.data.model.RoleplayMessage
import com.speakflow.app.engine.PronunciationAnalyzer
import com.speakflow.app.engine.buildCompactHistorySnippet
import com.speakflow.app.engine.cleanWhisperTranscript
import com.speakflow.app.engine.formatPromptForModel
import com.speakflow.app.engine.isLikelySilence
import com.speakflow.app.engine.isQwenModelFile
import com.speakflow.app.engine.splitAudioChunks
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WhisperAndLlmStabilityTest {

    @Test
    fun cleanWhisperTranscriptStripsTagsAndNormalizesSpacing() {
        assertEquals("", cleanWhisperTranscript("[BLANK_AUDIO]"))
        assertEquals("", cleanWhisperTranscript("  (music) ♪   ♪  "))
        assertEquals(
            "Hello team, let's review the schedule.",
            cleanWhisperTranscript("  [SPEAKING] Hello   team, (cough) let's review the schedule. ♪ ")
        )
    }

    @Test
    fun isLikelySilenceDetectsEmptyShortOrQuietPcm() {
        assertTrue(isLikelySilence(ShortArray(0)))
        assertTrue(isLikelySilence(ShortArray(1600))) // < 200ms
        assertTrue(isLikelySilence(ShortArray(16_000) { 40 })) // quiet noise
        val speechLike = ShortArray(16_000) { i -> if (i % 2 == 0) 2400 else -2400 }
        assertFalse(isLikelySilence(speechLike))
    }

    @Test
    fun splitAudioChunksCoversLongSpeechWithoutGaps() {
        val single = splitAudioChunks(totalSamples = 160_000, maxChunkSamples = 448_000)
        assertEquals(listOf(0 until 160_000), single)

        val sixtySec = splitAudioChunks(totalSamples = 960_000, maxChunkSamples = 448_000)
        assertEquals(3, sixtySec.size)
        assertEquals(0 until 448_000, sixtySec[0])
        assertEquals(448_000 until 896_000, sixtySec[1])
        assertEquals(896_000 until 960_000, sixtySec[2])
    }

    @Test
    fun pronunciationAnalyzerMatchesWhisperContractionsAndHyphens() {
        val report = PronunciationAnalyzer.analyzeShadowing(
            targetText = "I'm well-known in the team, and let's start.",
            spokenText = "I am well known in the team and let us start",
            durationMs = 5_000L, // 11 expanded tokens in 5s = 132 WPM
            hesitationPercent = 10
        )
        assertEquals(100, report.accuracyScore)
        assertTrue("Expected high score >= 90, got ${report.overallScore}", report.overallScore >= 90)
        assertTrue(report.topIssues.isEmpty())
    }

    @Test
    fun qwenPromptUsesChatMlAndCompactHistoryLimitsContext() {
        assertTrue(isQwenModelFile("Qwen2.5-1.5B-Instruct_multi-prefill-seq_q8_ekv1280.task"))
        assertFalse(isQwenModelFile("Gemma2-2B-IT_multi-prefill-seq_q8_ekv1280.task"))

        val qwenPrompt = formatPromptForModel(
            modelFileName = "Qwen2.5-1.5B-Instruct_multi-prefill-seq_q8_ekv1280.task",
            systemPrompt = "You are a coach.",
            userPrompt = "Hi there"
        )
        assertTrue(qwenPrompt.startsWith("<|im_start|>system"))
        assertTrue(qwenPrompt.contains("<|im_end|>"))
        assertTrue(qwenPrompt.endsWith("<|im_start|>assistant\n"))

        val gemmaPrompt = formatPromptForModel(
            modelFileName = "Gemma2-2B-IT.task",
            systemPrompt = "You are a coach.",
            userPrompt = "Hi there"
        )
        assertFalse(gemmaPrompt.contains("<|im_start|>"))

        val history = (1..8).map { idx ->
            RoleplayMessage(
                id = "m$idx",
                isUser = idx % 2 == 1,
                text = "Turn $idx " + "longword ".repeat(30)
            )
        }
        val snippet = buildCompactHistorySnippet(history, partnerName = "Alex", maxTurns = 3, maxCharsPerTurn = 80)
        val lines = snippet.lines()
        assertEquals(3, lines.size)
        assertTrue(lines.first().contains("Turn 6"))
        assertTrue(lines.last().contains("Turn 8"))
        lines.forEach { line ->
            val content = line.substringAfter(": ")
            assertTrue("Line exceeded maxChars: ${content.length}", content.length <= 80)
        }
    }
}
