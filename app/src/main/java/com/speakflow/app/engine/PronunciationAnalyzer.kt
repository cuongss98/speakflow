package com.speakflow.app.engine

import com.speakflow.app.data.model.PronunciationIssue
import com.speakflow.app.data.model.PronunciationReport
import com.speakflow.app.data.model.WordAssessmentStatus
import com.speakflow.app.data.model.WordFeedback
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * 100% On-device Pronunciation, Fluency & Naturalness Analyzer.
 * Uses Needleman-Wunsch dynamic programming alignment between target phrase
 * and recognized transcript + phonetic similarity + fluency metrics.
 */
object PronunciationAnalyzer {

    private val fillerWords = setOf("um", "uh", "er", "ah", "hmm", "basically", "actually")

    private val textbookToNaturalRules: List<Pair<Regex, String>> = listOf(
        Regex("\\bi want to ask\\b", RegexOption.IGNORE_CASE) to
            "Tự nhiên hơn: thay \"I want to ask\" bằng \"I was wondering if...\" hoặc \"Could I quickly check...\"",
        Regex("\\bplease tell me\\b", RegexOption.IGNORE_CASE) to
            "Tự nhiên hơn: thay \"Please tell me\" bằng \"Could you let me know...\" (lịch sự hơn nơi công sở).",
        Regex("\\bi think we should\\b", RegexOption.IGNORE_CASE) to
            "Tự nhiên hơn: bạn có thể dùng \"How about we...\" hoặc \"It might make sense to...\" nghe mềm mại hơn.",
        Regex("\\bi am very busy\\b", RegexOption.IGNORE_CASE) to
            "Tự nhiên hơn: thay \"I am very busy\" bằng \"I'm pretty swamped right now\" hoặc \"My plate is a bit full this week\".",
        Regex("\\bi don't know\\b", RegexOption.IGNORE_CASE) to
            "Tự nhiên hơn (công sở): dùng \"I'm not 100% sure on that — let me double-check and get back to you.\"",
        Regex("\\bno problem\\b", RegexOption.IGNORE_CASE) to
            "Cách nói tự nhiên: \"No problem\" / \"Happy to help!\" / \"Sure thing!\" đều rất tự nhiên.",
        Regex("\\bgive me\\b", RegexOption.IGNORE_CASE) to
            "Tự nhiên hơn: khi gọi đồ hay nhờ đồng nghiệp, dùng \"Could I get...\" hoặc \"Could you send over...\" thay cho \"Give me\"."
    )

    fun analyzeShadowing(
        targetText: String,
        spokenText: String,
        durationMs: Long,
        hesitationPercent: Int
    ): PronunciationReport {
        val targetTokens = tokenize(targetText)
        val spokenTokens = tokenize(spokenText)

        if (targetTokens.isEmpty()) {
            return analyzeFreeTalk(spokenText, durationMs, hesitationPercent)
        }

        val aligned = alignWords(targetTokens, spokenTokens)
        val feedbacks = mutableListOf<WordFeedback>()
        val issues = mutableListOf<PronunciationIssue>()

        var exactOrNearCount = 0
        var similaritySum = 0f

        for ((exp, spk) in aligned) {
            when {
                exp != null && spk != null -> {
                    val sim = PhonemeDictionary.wordSimilarity(exp, spk)
                    val ipa = PhonemeDictionary.lookupIpa(exp)
                    if (sim >= 0.84f) {
                        exactOrNearCount++
                        similaritySum += 1f
                        feedbacks += WordFeedback(
                            expectedWord = exp,
                            spokenWord = spk,
                            expectedIpa = ipa,
                            status = WordAssessmentStatus.CORRECT,
                            similarity = sim
                        )
                    } else {
                        similaritySum += sim * 0.7f
                        val (cat, tip) = PhonemeDictionary.diagnoseErrorVi(exp, spk)
                        feedbacks += WordFeedback(
                            expectedWord = exp,
                            spokenWord = spk,
                            expectedIpa = ipa,
                            status = WordAssessmentStatus.MISPRONOUNCED,
                            similarity = sim,
                            coachingTipVi = tip
                        )
                        issues += PronunciationIssue(
                            word = exp,
                            ipa = ipa,
                            categoryVi = cat,
                            tipVi = tip
                        )
                    }
                }
                exp != null && spk == null -> {
                    val ipa = PhonemeDictionary.lookupIpa(exp)
                    val (cat, tip) = PhonemeDictionary.diagnoseErrorVi(exp, null)
                    feedbacks += WordFeedback(
                        expectedWord = exp,
                        spokenWord = null,
                        expectedIpa = ipa,
                        status = WordAssessmentStatus.MISSING,
                        similarity = 0f,
                        coachingTipVi = tip
                    )
                    issues += PronunciationIssue(
                        word = exp,
                        ipa = ipa,
                        categoryVi = cat,
                        tipVi = tip
                    )
                }
                exp == null && spk != null -> {
                    feedbacks += WordFeedback(
                        expectedWord = spk,
                        spokenWord = spk,
                        expectedIpa = PhonemeDictionary.lookupIpa(spk),
                        status = WordAssessmentStatus.EXTRA,
                        similarity = 0f,
                        coachingTipVi = "Từ thừa \"$spk\" không có trong câu mẫu."
                    )
                }
            }
        }

        val totalTarget = targetTokens.size.coerceAtLeast(1)
        val accuracyScore = ((similaritySum / totalTarget) * 100f).roundToInt().coerceIn(0, 100)
        val spokenExpectedCount = feedbacks.count {
            it.status == WordAssessmentStatus.CORRECT || it.status == WordAssessmentStatus.MISPRONOUNCED
        }
        val completenessScore = ((spokenExpectedCount.toFloat() / totalTarget) * 100f)
            .roundToInt()
            .coerceIn(0, 100)

        val wpm = computeWpm(spokenTokens.size, durationMs)
        val fillerCount = spokenTokens.count { PhonemeDictionary.normalizeWord(it) in fillerWords }
        val fluencyScore = computeFluencyScore(wpm, hesitationPercent, fillerCount, spokenTokens.size)

        val overallScore = (accuracyScore * 0.50f + fluencyScore * 0.30f + completenessScore * 0.20f)
            .roundToInt()
            .coerceIn(0, 100)

        val naturalTip = detectNaturalnessTip(spokenText)

        return PronunciationReport(
            targetText = targetText,
            spokenText = spokenText,
            overallScore = overallScore,
            accuracyScore = accuracyScore,
            fluencyScore = fluencyScore,
            completenessScore = completenessScore,
            estimatedWpm = wpm,
            fillerWordCount = fillerCount,
            hesitationPercent = hesitationPercent,
            wordFeedbacks = feedbacks,
            topIssues = issues.distinctBy { it.word.lowercase() }.take(4),
            naturalnessTipVi = naturalTip,
            durationMs = durationMs
        )
    }

    fun analyzeFreeTalk(
        spokenText: String,
        durationMs: Long,
        hesitationPercent: Int
    ): PronunciationReport {
        val tokens = tokenize(spokenText)
        val wpm = computeWpm(tokens.size, durationMs)
        val fillerCount = tokens.count { PhonemeDictionary.normalizeWord(it) in fillerWords }
        val fluencyScore = computeFluencyScore(wpm, hesitationPercent, fillerCount, tokens.size)

        // Highlight tricky words that appeared in user's speech for quick IPA review
        val feedbacks = tokens.map { token ->
            WordFeedback(
                expectedWord = token,
                spokenWord = token,
                expectedIpa = PhonemeDictionary.lookupIpa(token),
                status = WordAssessmentStatus.CORRECT,
                similarity = 1f
            )
        }

        val lengthScore = when {
            tokens.size >= 45 -> 95
            tokens.size >= 25 -> 84
            tokens.size >= 12 -> 72
            tokens.isNotEmpty() -> 55
            else -> 0
        }

        val overall = if (tokens.isEmpty()) 0 else (fluencyScore * 0.65f + lengthScore * 0.35f).roundToInt()
        val tip = detectNaturalnessTip(spokenText) ?: when {
            wpm in 115..155 && hesitationPercent <= 25 ->
                "Nhịp độ nói rất tự nhiên ($wpm từ/phút)! Hãy thử thêm các cụm nối như \"To be honest\", \"On top of that\", \"That said\"."
            wpm < 100 && tokens.isNotEmpty() ->
                "Tốc độ hơi chậm ($wpm từ/phút). Hãy tập nói theo cụm từ (chunking) thay vì ngắt từng từ đơn lẻ."
            wpm > 165 ->
                "Bạn nói khá nhanh ($wpm từ/phút). Hãy giảm nhẹ tốc độ và dừng 0.3 giây ở cuối mỗi ý để rõ âm đuôi hơn."
            else ->
                "Thử nói dài hơn ít nhất 3–4 câu liên tục để luyện phản xạ trôi chảy nhé!"
        }

        return PronunciationReport(
            targetText = "",
            spokenText = spokenText,
            overallScore = overall,
            accuracyScore = if (tokens.isEmpty()) 0 else 85,
            fluencyScore = fluencyScore,
            completenessScore = lengthScore,
            estimatedWpm = wpm,
            fillerWordCount = fillerCount,
            hesitationPercent = hesitationPercent,
            wordFeedbacks = feedbacks,
            topIssues = emptyList(),
            naturalnessTipVi = tip,
            durationMs = durationMs
        )
    }

    fun detectNaturalnessTip(text: String): String? {
        for ((regex, tip) in textbookToNaturalRules) {
            if (regex.containsMatchIn(text)) return tip
        }
        return null
    }

    private fun computeWpm(wordCount: Int, durationMs: Long): Int {
        if (wordCount == 0 || durationMs < 600L) return 0
        val minutes = durationMs / 60_000.0
        return (wordCount / minutes).roundToInt().coerceIn(20, 240)
    }

    private fun computeFluencyScore(
        wpm: Int,
        hesitationPercent: Int,
        fillerCount: Int,
        wordCount: Int
    ): Int {
        if (wordCount == 0) return 0
        // Ideal natural English speaking pace: 115 - 155 WPM
        val paceScore = when {
            wpm in 110..160 -> 96
            wpm in 90..109 || wpm in 161..180 -> 84
            wpm in 70..89 || wpm in 181..200 -> 72
            else -> 60
        }
        val hesitationPenalty = ((hesitationPercent - 20).coerceAtLeast(0) * 0.55f).roundToInt()
        val fillerPenalty = (fillerCount * 5).coerceAtMost(20)
        return (paceScore - hesitationPenalty - fillerPenalty).coerceIn(25, 100)
    }

    private val contractionMap = mapOf(
        "i'm" to listOf("i", "am"),
        "don't" to listOf("do", "not"),
        "doesn't" to listOf("does", "not"),
        "didn't" to listOf("did", "not"),
        "can't" to listOf("cannot"),
        "won't" to listOf("will", "not"),
        "it's" to listOf("it", "is"),
        "that's" to listOf("that", "is"),
        "we're" to listOf("we", "are"),
        "they're" to listOf("they", "are"),
        "you're" to listOf("you", "are"),
        "i've" to listOf("i", "have"),
        "we've" to listOf("we", "have"),
        "i'll" to listOf("i", "will"),
        "we'll" to listOf("we", "will"),
        "isn't" to listOf("is", "not"),
        "aren't" to listOf("are", "not"),
        "let's" to listOf("let", "us"),
        "what's" to listOf("what", "is")
    )

    private fun tokenize(text: String): List<String> {
        return text.trim()
            .replace(Regex("[-—–]+"), " ")
            .split(Regex("\\s+"))
            .map { it.replace(Regex("^[^a-zA-Z']+|[^a-zA-Z']+$"), "") }
            .filter { it.isNotBlank() }
            .flatMap { token ->
                contractionMap[token.lowercase()] ?: listOf(token)
            }
    }

    /**
     * Needleman-Wunsch sequence alignment between expected and spoken words.
     */
    private fun alignWords(
        expected: List<String>,
        spoken: List<String>
    ): List<Pair<String?, String?>> {
        val m = expected.size
        val n = spoken.size
        val gapPenalty = -0.35f
        val dp = Array(m + 1) { FloatArray(n + 1) }

        for (i in 1..m) dp[i][0] = i * gapPenalty
        for (j in 1..n) dp[0][j] = j * gapPenalty

        for (i in 1..m) {
            for (j in 1..n) {
                val sim = PhonemeDictionary.wordSimilarity(expected[i - 1], spoken[j - 1])
                val matchScore = if (sim >= 0.45f) sim else -0.30f
                val diag = dp[i - 1][j - 1] + matchScore
                val up = dp[i - 1][j] + gapPenalty
                val left = dp[i][j - 1] + gapPenalty
                dp[i][j] = max(diag, max(up, left))
            }
        }

        val result = ArrayList<Pair<String?, String?>>(m + n)
        var i = m
        var j = n
        while (i > 0 || j > 0) {
            if (i > 0 && j > 0) {
                val sim = PhonemeDictionary.wordSimilarity(expected[i - 1], spoken[j - 1])
                val matchScore = if (sim >= 0.45f) sim else -0.30f
                if (dp[i][j] == dp[i - 1][j - 1] + matchScore) {
                    result.add(expected[i - 1] to spoken[j - 1])
                    i--
                    j--
                    continue
                }
            }
            if (i > 0 && dp[i][j] == dp[i - 1][j] + gapPenalty) {
                result.add(expected[i - 1] to null)
                i--
            } else {
                result.add(null to spoken[j - 1])
                j--
            }
        }
        result.reverse()
        return result
    }
}
