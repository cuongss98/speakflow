package com.speakflow.app.engine

import com.speakflow.app.data.model.AcademyCurriculumIndex
import com.speakflow.app.data.model.AcademyExercise
import com.speakflow.app.data.model.AcademyExerciseType
import com.speakflow.app.data.model.AcademyLesson
import com.speakflow.app.data.model.AcademyProgressState
import com.speakflow.app.data.model.AssessmentMethod
import com.speakflow.app.data.model.FinalSpeakingChallenge
import com.speakflow.app.data.model.LessonProgressStatus
import com.speakflow.app.data.model.LessonSectionType
import com.speakflow.app.data.model.PronunciationReport
import com.speakflow.app.data.model.SevenDimensionScore
import com.speakflow.app.data.model.SpeakingLevelId
import kotlin.math.roundToInt

data class ExerciseEvaluationResult(
    val exerciseId: String,
    val type: AcademyExerciseType,
    val score: Int,
    val isPassed: Boolean,
    val dimensionScore: SevenDimensionScore,
    val pronunciationReport: PronunciationReport? = null,
    val feedbackVi: String,
    val naturalSuggestionEn: String? = null,
    val missedConceptHintsVi: List<String> = emptyList()
)

enum class RecommendationKind {
    RESUME_LESSON,
    DUE_REVIEW,
    WEAK_DIMENSION_DRILL,
    TOPIC_REINFORCEMENT,
    NEXT_LESSON,
    LEVEL_UP_READY
}

data class LearningRecommendation(
    val id: String,
    val kind: RecommendationKind,
    val titleVi: String,
    val reasonVi: String,
    val actionLabelVi: String,
    val lessonId: String? = null,
    val startStep: Int = 1,
    val targetLevel: SpeakingLevelId? = null
)

/**
 * Evaluates all 17 reusable exercise types and computes transparent 7-dimension speaking scores
 * using a combination of objective answer keys, on-device STT + IPA alignment, heuristic rubrics,
 * and optional learner self-assessment.
 */
object AcademyAssessmentEngine {

    private val discourseMarkers = listOf(
        "first", "second", "third", "also", "additionally", "on top of that",
        "however", "though", "although", "on the other hand", "that said",
        "because", "since", "so", "therefore", "as a result",
        "for example", "for instance", "actually", "honestly", "to be honest",
        "in my opinion", "from my perspective", "to wrap up", "overall", "in short"
    )

    private val vietlishPatterns: List<Pair<Regex, String>> = listOf(
        Regex("\\bi very (like|love|enjoy|want|need)\\b", RegexOption.IGNORE_CASE) to
            "Tránh nói \"I very like/want...\". Hãy dùng \"I really like...\" hoặc \"I'd really love to...\".",
        Regex("\\bdiscuss about\\b", RegexOption.IGNORE_CASE) to
            "\"discuss\" không đi với \"about\" — chỉ nói \"discuss the project\" hoặc \"talk about the project\".",
        Regex("\\bexplain me\\b", RegexOption.IGNORE_CASE) to
            "Dùng \"explain to me\" thay vì \"explain me\".",
        Regex("\\bmore better\\b", RegexOption.IGNORE_CASE) to
            "Chỉ dùng \"much better\" (không dùng \"more better\").",
        Regex("\\baccording to me\\b", RegexOption.IGNORE_CASE) to
            "Người bản xứ nói \"In my opinion\" hoặc \"From my point of view\" thay cho \"According to me\".",
        Regex("\\bi am agree\\b", RegexOption.IGNORE_CASE) to
            "\"agree\" là động từ: nói \"I agree\" hoặc \"I completely agree\", không dùng \"I am agree\".",
        Regex("\\bthank you very much for listen\\b", RegexOption.IGNORE_CASE) to
            "Sau giới từ \"for\" dùng V-ing: \"Thank you for listening\"."
    )

    fun evaluateExercise(
        exercise: AcademyExercise,
        userText: String = "",
        selectedOption: String = "",
        submittedOrdering: List<String> = emptyList(),
        durationMs: Long = 0L,
        hesitationPercent: Int = 18,
        selfCheckPassedCount: Int? = null,
        selfCheckTotalCount: Int? = null
    ): ExerciseEvaluationResult {
        return when (exercise.type) {
            AcademyExerciseType.MULTIPLE_CHOICE,
            AcademyExerciseType.LISTEN_AND_CHOOSE,
            AcademyExerciseType.CONVERSATION_COMPLETION,
            AcademyExerciseType.VOCABULARY_IN_CONTEXT ->
                evaluateObjectiveSelection(exercise, selectedOption.ifBlank { userText })

            AcademyExerciseType.FILL_IN_THE_BLANK ->
                evaluateFillBlank(exercise, userText.ifBlank { selectedOption })

            AcademyExerciseType.SENTENCE_ORDERING,
            AcademyExerciseType.DIALOGUE_ORDERING ->
                evaluateOrdering(exercise, submittedOrdering)

            AcademyExerciseType.LISTEN_AND_REPEAT,
            AcademyExerciseType.READ_ALOUD,
            AcademyExerciseType.SHADOWING ->
                evaluatePronunciationTarget(exercise, userText, durationMs, hesitationPercent)

            AcademyExerciseType.TRANSLATION_PRACTICE,
            AcademyExerciseType.QUESTION_AND_ANSWER,
            AcademyExerciseType.SITUATION_RESPONSE,
            AcademyExerciseType.ERROR_CORRECTION ->
                evaluateOpenSpeakingOrText(exercise, userText, durationMs, hesitationPercent)

            AcademyExerciseType.ROLE_PLAY,
            AcademyExerciseType.FREE_SPEAKING,
            AcademyExerciseType.TIMED_SPEAKING_CHALLENGE ->
                evaluateExtendedSpeaking(
                    exercise = exercise,
                    userText = userText,
                    durationMs = durationMs,
                    hesitationPercent = hesitationPercent,
                    selfCheckPassed = selfCheckPassedCount,
                    selfCheckTotal = selfCheckTotalCount
                )
        }
    }

    fun evaluateFinalChallenge(
        challenge: FinalSpeakingChallenge,
        spokenText: String,
        durationMs: Long,
        hesitationPercent: Int,
        selfCheckPassedCount: Int
    ): ExerciseEvaluationResult {
        val synthetic = AcademyExercise(
            id = challenge.id,
            type = AcademyExerciseType.TIMED_SPEAKING_CHALLENGE,
            instructionVi = challenge.scenarioVi,
            promptEn = challenge.promptEn,
            promptVi = challenge.promptVi,
            expectedAnswer = challenge.sampleAnswerEn,
            requiredKeywordGroups = challenge.requiredKeywordGroups,
            targetDurationSec = challenge.targetDurationSec,
            scoringCriteriaVi = challenge.selfCheckCriteriaVi
        )
        return evaluateExtendedSpeaking(
            exercise = synthetic,
            userText = spokenText,
            durationMs = durationMs,
            hesitationPercent = hesitationPercent,
            selfCheckPassed = selfCheckPassedCount,
            selfCheckTotal = challenge.selfCheckCriteriaVi.size
        )
    }

    private fun evaluateObjectiveSelection(
        exercise: AcademyExercise,
        chosen: String
    ): ExerciseEvaluationResult {
        val normChosen = normalizeCompare(chosen)
        val accepted = (listOf(exercise.expectedAnswer) + exercise.alternativeAnswers)
            .map(::normalizeCompare)
            .filter { it.isNotEmpty() }
        val isCorrect = normChosen.isNotEmpty() && normChosen in accepted
        val score = if (isCorrect) 100 else 25
        val dims = SevenDimensionScore(
            fluency = if (isCorrect) 85 else 55,
            pronunciation = 80,
            vocabulary = score,
            grammar = score,
            coherence = score,
            taskAchievement = score,
            naturalness = score,
            methodsUsed = listOf(AssessmentMethod.OBJECTIVE_KEY)
        )
        val feedback = if (isCorrect) {
            "Chính xác! ${exercise.explanationVi}"
        } else {
            "Chưa khớp phương án tối ưu. Đáp án tự nhiên là: \"${exercise.expectedAnswer}\". ${exercise.explanationVi}"
        }
        return ExerciseEvaluationResult(
            exerciseId = exercise.id,
            type = exercise.type,
            score = score,
            isPassed = isCorrect,
            dimensionScore = dims,
            feedbackVi = feedback.trim(),
            naturalSuggestionEn = exercise.expectedAnswer
        )
    }

    private fun evaluateFillBlank(
        exercise: AcademyExercise,
        answer: String
    ): ExerciseEvaluationResult {
        val norm = normalizeCompare(answer)
        val candidates = (listOf(exercise.expectedAnswer) + exercise.alternativeAnswers)
            .filter { it.isNotBlank() }
        val exact = candidates.any { normalizeCompare(it) == norm }
        val near = !exact && norm.isNotEmpty() && candidates.any {
            PhonemeDictionary.wordSimilarity(it, answer) >= 0.85f
        }
        val score = when {
            exact -> 100
            near -> 82
            else -> 25
        }
        val dims = SevenDimensionScore(
            fluency = score,
            pronunciation = 80,
            vocabulary = score,
            grammar = score,
            coherence = score,
            taskAchievement = score,
            naturalness = score,
            methodsUsed = listOf(AssessmentMethod.OBJECTIVE_KEY)
        )
        val feedback = when {
            exact -> "Chuẩn xác! ${exercise.explanationVi}"
            near -> "Gần đúng rồi (chú ý chính tả). Cụm chuẩn là \"${exercise.expectedAnswer}\". ${exercise.explanationVi}"
            else -> "Chưa đúng. Đáp án phù hợp: \"${exercise.expectedAnswer}\". ${exercise.explanationVi}"
        }
        return ExerciseEvaluationResult(
            exerciseId = exercise.id,
            type = exercise.type,
            score = score,
            isPassed = score >= 70,
            dimensionScore = dims,
            feedbackVi = feedback.trim(),
            naturalSuggestionEn = exercise.expectedAnswer
        )
    }

    private fun evaluateOrdering(
        exercise: AcademyExercise,
        submitted: List<String>
    ): ExerciseEvaluationResult {
        val expected = exercise.orderingItems
        if (expected.isEmpty()) {
            return evaluateObjectiveSelection(exercise, submitted.joinToString(" "))
        }
        var matches = 0
        var firstMismatchIndex = -1
        for (i in expected.indices) {
            val sub = submitted.getOrNull(i)
            if (sub != null && normalizeCompare(sub) == normalizeCompare(expected[i])) {
                matches++
            } else if (firstMismatchIndex == -1) {
                firstMismatchIndex = i
            }
        }
        val score = ((matches.toFloat() / expected.size.toFloat()) * 100f).roundToInt().coerceIn(0, 100)
        val dims = SevenDimensionScore(
            fluency = score,
            pronunciation = 80,
            vocabulary = score,
            grammar = score,
            coherence = score,
            taskAchievement = score,
            naturalness = score,
            methodsUsed = listOf(AssessmentMethod.OBJECTIVE_KEY)
        )
        val feedback = if (score == 100) {
            "Sắp xếp hoàn hảo! ${exercise.explanationVi}"
        } else {
            val hintPos = if (firstMismatchIndex >= 0) "Vị trí số ${firstMismatchIndex + 1} chưa khớp. " else ""
            "${hintPos}Thứ tự tự nhiên là: \"${expected.joinToString(" ")}\". ${exercise.explanationVi}"
        }
        return ExerciseEvaluationResult(
            exerciseId = exercise.id,
            type = exercise.type,
            score = score,
            isPassed = score >= 75,
            dimensionScore = dims,
            feedbackVi = feedback.trim(),
            naturalSuggestionEn = expected.joinToString(" ")
        )
    }

    private fun evaluatePronunciationTarget(
        exercise: AcademyExercise,
        spokenText: String,
        durationMs: Long,
        hesitationPercent: Int
    ): ExerciseEvaluationResult {
        val target = exercise.expectedAnswer.ifBlank { exercise.promptEn }
        if (spokenText.isBlank()) {
            return emptySpeechResult(exercise, target)
        }
        val report = PronunciationAnalyzer.analyzeShadowing(
            targetText = target,
            spokenText = spokenText,
            durationMs = durationMs.coerceAtLeast(1200L),
            hesitationPercent = hesitationPercent
        )
        val methods = listOf(AssessmentMethod.ASR_IPA_ALIGNMENT)
        val dims = SevenDimensionScore(
            fluency = report.fluencyScore,
            pronunciation = report.accuracyScore,
            vocabulary = report.completenessScore,
            grammar = report.accuracyScore,
            coherence = ((report.fluencyScore + report.completenessScore) / 2),
            taskAchievement = report.overallScore,
            naturalness = if (report.naturalnessTipVi == null) {
                ((report.accuracyScore + report.fluencyScore) / 2)
            } else {
                (report.accuracyScore - 8).coerceIn(40, 100)
            },
            methodsUsed = methods
        )
        val issueSummary = if (report.topIssues.isEmpty()) {
            "Phát âm rõ ràng và giữ nhịp rất tốt!"
        } else {
            "Cần chú ý lại: " + report.topIssues.joinToString("; ") { "${it.word} (${it.ipa})" }
        }
        return ExerciseEvaluationResult(
            exerciseId = exercise.id,
            type = exercise.type,
            score = report.overallScore,
            isPassed = report.overallScore >= 70,
            dimensionScore = dims,
            pronunciationReport = report,
            feedbackVi = "$issueSummary ${report.naturalnessTipVi.orEmpty()}".trim(),
            naturalSuggestionEn = target
        )
    }

    private fun evaluateOpenSpeakingOrText(
        exercise: AcademyExercise,
        userText: String,
        durationMs: Long,
        hesitationPercent: Int
    ): ExerciseEvaluationResult {
        if (userText.isBlank()) {
            return emptySpeechResult(exercise, exercise.expectedAnswer)
        }
        val clean = userText.trim()
        val lower = clean.lowercase()
        val hasAudioDuration = durationMs > 0L

        val vietlishTip = detectVietlishOrMechanical(clean, exercise.mechanicalVietlishExample)
        val groupCoverage = computeKeywordGroupCoverage(lower, exercise.requiredKeywordGroups)
        val candidates = (listOf(exercise.expectedAnswer) + exercise.alternativeAnswers).filter { it.isNotBlank() }
        val bestRefSimilarity = candidates.maxOfOrNull { tokenOverlapSimilarity(clean, it) } ?: 0.5f

        val isErrorFix = exercise.type == AcademyExerciseType.ERROR_CORRECTION
        val repeatedMechanical = exercise.mechanicalVietlishExample?.let {
            tokenOverlapSimilarity(clean, it) >= 0.85f && bestRefSimilarity < 0.75f
        } == true

        val taskScore = when {
            isErrorFix && repeatedMechanical -> 35
            exercise.requiredKeywordGroups.isNotEmpty() ->
                ((groupCoverage * 0.65f + bestRefSimilarity * 0.35f) * 100f).roundToInt().coerceIn(30, 100)
            else -> (bestRefSimilarity * 100f).roundToInt().coerceIn(35, 100)
        }

        val vocabScore = ((groupCoverage * 0.6f + bestRefSimilarity * 0.4f) * 100f).roundToInt().coerceIn(35, 100)
        val grammarScore = when {
            vietlishTip != null || repeatedMechanical -> (taskScore - 22).coerceIn(30, 72)
            else -> ((taskScore * 0.85f) + 15f).roundToInt().coerceIn(45, 100)
        }
        val naturalnessScore = when {
            repeatedMechanical -> 35
            vietlishTip != null -> 58
            else -> ((bestRefSimilarity * 0.5f + groupCoverage * 0.5f) * 100f).roundToInt().coerceIn(45, 100)
        }

        val report = if (hasAudioDuration) {
            PronunciationAnalyzer.analyzeFreeTalk(clean, durationMs, hesitationPercent)
        } else null

        val fluencyScore = report?.fluencyScore ?: if (clean.split(Regex("\\s+")).size >= 6) 80 else 65
        val pronScore = report?.accuracyScore ?: 75
        val coherenceScore = ((taskScore + grammarScore) / 2)

        val methods = buildList {
            if (hasAudioDuration) add(AssessmentMethod.ASR_IPA_ALIGNMENT)
            add(AssessmentMethod.HEURISTIC_RUBRIC)
        }

        val dims = SevenDimensionScore(
            fluency = fluencyScore,
            pronunciation = pronScore,
            vocabulary = vocabScore,
            grammar = grammarScore,
            coherence = coherenceScore,
            taskAchievement = taskScore,
            naturalness = naturalnessScore,
            methodsUsed = methods
        )

        val feedback = buildString {
            when {
                repeatedMechanical -> append("Câu của bạn vẫn còn mang cách dịch sát nghĩa Việt → Anh. ")
                dims.overall >= 82 -> append("Diễn đạt tự nhiên và đúng trọng tâm! ")
                dims.overall >= 65 -> append("Ý chính đã rõ ràng, xem gợi ý bên dưới để nói mượt kiểu bản xứ hơn. ")
                else -> append("Bạn cần bổ sung từ khóa chính của tình huống để câu trả lời đầy đủ hơn. ")
            }
            if (vietlishTip != null) append(vietlishTip).append(" ")
            if (exercise.explanationVi.isNotBlank()) append(exercise.explanationVi)
        }.trim()

        val missed = findMissedConceptHints(lower, exercise.requiredKeywordGroups)

        return ExerciseEvaluationResult(
            exerciseId = exercise.id,
            type = exercise.type,
            score = dims.overall,
            isPassed = dims.overall >= 65 && !repeatedMechanical,
            dimensionScore = dims,
            pronunciationReport = report,
            feedbackVi = feedback,
            naturalSuggestionEn = exercise.expectedAnswer.ifBlank { exercise.alternativeAnswers.firstOrNull() },
            missedConceptHintsVi = missed
        )
    }

    private fun evaluateExtendedSpeaking(
        exercise: AcademyExercise,
        userText: String,
        durationMs: Long,
        hesitationPercent: Int,
        selfCheckPassed: Int?,
        selfCheckTotal: Int?
    ): ExerciseEvaluationResult {
        if (userText.isBlank()) {
            return emptySpeechResult(exercise, exercise.expectedAnswer)
        }
        val clean = userText.trim()
        val lower = clean.lowercase()
        val words = clean.split(Regex("\\s+")).filter { it.isNotBlank() }
        val hasAudioDuration = durationMs > 0L

        val report = if (hasAudioDuration) {
            PronunciationAnalyzer.analyzeFreeTalk(clean, durationMs, hesitationPercent)
        } else null

        val groupCoverage = computeKeywordGroupCoverage(lower, exercise.requiredKeywordGroups)
        val candidates = (listOf(exercise.expectedAnswer) + exercise.alternativeAnswers).filter { it.isNotBlank() }
        val refOverlap = candidates.maxOfOrNull { tokenOverlapSimilarity(clean, it) } ?: 0.5f

        val markerHits = discourseMarkers.count { lower.contains(it) }
        val lengthFactor = (words.size.toFloat() / 32f).coerceIn(0.25f, 1f)
        val vietlishTip = detectVietlishOrMechanical(clean, exercise.mechanicalVietlishExample)

        val taskScore = if (exercise.requiredKeywordGroups.isNotEmpty()) {
            ((groupCoverage * 0.72f + lengthFactor * 0.28f) * 100f).roundToInt().coerceIn(30, 100)
        } else {
            ((lengthFactor * 0.6f + refOverlap * 0.4f) * 100f).roundToInt().coerceIn(35, 100)
        }

        val coherenceScore = ((lengthFactor * 0.55f + (markerHits.coerceAtMost(3) / 3f) * 0.45f) * 100f)
            .roundToInt()
            .coerceIn(35, 100)
        val vocabScore = ((groupCoverage * 0.55f + refOverlap * 0.25f + lengthFactor * 0.20f) * 100f)
            .roundToInt()
            .coerceIn(35, 100)
        val grammarScore = if (vietlishTip != null) 62 else (72 + (words.size.coerceAtMost(24))).coerceIn(50, 96)
        val naturalnessScore = when {
            vietlishTip != null -> 60
            markerHits >= 2 && groupCoverage >= 0.5f -> 90
            else -> ((refOverlap * 0.4f + groupCoverage * 0.4f + lengthFactor * 0.2f) * 100f).roundToInt().coerceIn(45, 95)
        }

        val fluencyScore = report?.fluencyScore ?: (55 + words.size.coerceAtMost(35)).coerceIn(45, 92)
        val pronScore = report?.accuracyScore ?: 75

        val methods = buildList {
            if (hasAudioDuration) add(AssessmentMethod.ASR_IPA_ALIGNMENT)
            add(AssessmentMethod.HEURISTIC_RUBRIC)
            if (selfCheckPassed != null && (selfCheckTotal ?: 0) > 0) {
                add(AssessmentMethod.SELF_ASSESSMENT)
            }
        }

        val selfAdjust = if (selfCheckPassed != null && (selfCheckTotal ?: 0) > 0) {
            val ratio = selfCheckPassed.toFloat() / selfCheckTotal!!.toFloat()
            ((ratio - 0.5f) * 12f).roundToInt()
        } else 0

        val dims = SevenDimensionScore(
            fluency = fluencyScore,
            pronunciation = pronScore,
            vocabulary = vocabScore,
            grammar = grammarScore,
            coherence = coherenceScore,
            taskAchievement = (taskScore + selfAdjust).coerceIn(25, 100),
            naturalness = naturalnessScore,
            methodsUsed = methods
        )

        val feedback = buildString {
            append("Bạn đã nói ${words.size} từ")
            if (report != null && report.estimatedWpm > 0) {
                append(" (${report.estimatedWpm} từ/phút)")
            }
            append(". ")
            if (markerHits == 0 && words.size >= 10) {
                append("Mẹo mạch lạc: thêm từ nối như \"First\", \"Also\", \"Actually\", \"Because...\" để bài nói mượt hơn. ")
            }
            if (vietlishTip != null) {
                append(vietlishTip).append(" ")
            }
            if (groupCoverage < 0.6f && exercise.requiredKeywordGroups.isNotEmpty()) {
                append("Hãy cố gắng lồng ghép đủ các ý chính của tình huống nhé.")
            } else if (dims.overall >= 80) {
                append("Hoàn thành nhiệm vụ giao tiếp rất tự tin và tự nhiên!")
            }
        }.trim()

        return ExerciseEvaluationResult(
            exerciseId = exercise.id,
            type = exercise.type,
            score = dims.overall,
            isPassed = dims.overall >= 62,
            dimensionScore = dims,
            pronunciationReport = report,
            feedbackVi = feedback,
            naturalSuggestionEn = exercise.expectedAnswer.ifBlank { exercise.alternativeAnswers.firstOrNull() },
            missedConceptHintsVi = findMissedConceptHints(lower, exercise.requiredKeywordGroups)
        )
    }

    private fun emptySpeechResult(exercise: AcademyExercise, suggestion: String?): ExerciseEvaluationResult {
        val dims = SevenDimensionScore(
            fluency = 0,
            pronunciation = 0,
            vocabulary = 0,
            grammar = 0,
            coherence = 0,
            taskAchievement = 0,
            naturalness = 0,
            methodsUsed = listOf(AssessmentMethod.HEURISTIC_RUBRIC)
        )
        return ExerciseEvaluationResult(
            exerciseId = exercise.id,
            type = exercise.type,
            score = 0,
            isPassed = false,
            dimensionScore = dims,
            feedbackVi = "Chưa ghi nhận câu trả lời. Hãy nhấn micro để nói hoặc nhập câu trả lời của bạn.",
            naturalSuggestionEn = suggestion?.takeIf { it.isNotBlank() }
        )
    }

    fun detectVietlishOrMechanical(text: String, mechanicalExample: String?): String? {
        for ((regex, tip) in vietlishPatterns) {
            if (regex.containsMatchIn(text)) return tip
        }
        val analyzerTip = PronunciationAnalyzer.detectNaturalnessTip(text)
        if (analyzerTip != null) return analyzerTip
        if (!mechanicalExample.isNullOrBlank() && tokenOverlapSimilarity(text, mechanicalExample) >= 0.85f) {
            return "Cách nói \"$mechanicalExample\" hơi giống dịch từng từ; hãy thử mẫu câu tự nhiên gợi ý."
        }
        return null
    }

    private fun computeKeywordGroupCoverage(lowerText: String, groups: List<List<String>>): Float {
        if (groups.isEmpty()) return 0.75f
        val hits = groups.count { synonymGroup ->
            synonymGroup.any { kw -> lowerText.contains(kw.lowercase()) }
        }
        return hits.toFloat() / groups.size.toFloat()
    }

    private fun findMissedConceptHints(lowerText: String, groups: List<List<String>>): List<String> {
        return groups.filter { synonymGroup ->
            synonymGroup.none { kw -> lowerText.contains(kw.lowercase()) }
        }.mapNotNull { it.firstOrNull() }.take(4)
    }

    private fun tokenOverlapSimilarity(a: String, b: String): Float {
        val ta = tokenize(a).toSet()
        val tb = tokenize(b).toSet()
        if (ta.isEmpty() || tb.isEmpty()) return 0f
        val intersection = ta.intersect(tb).size.toFloat()
        val union = ta.union(tb).size.toFloat()
        val jaccard = intersection / union
        val recall = intersection / tb.size.toFloat()
        return (jaccard * 0.45f + recall * 0.55f).coerceIn(0f, 1f)
    }

    private fun tokenize(text: String): List<String> =
        text.lowercase()
            .replace("’", "'")
            .replace(Regex("[^a-z0-9'\\s]"), " ")
            .split(Regex("\\s+"))
            .filter { it.isNotBlank() }

    private fun normalizeCompare(text: String): String =
        tokenize(text).joinToString(" ")
}

/**
 * Pure local adaptive recommendation engine: inspects completion state, due spaced-review items,
 * and 7-dimension speaking profile to suggest the highest-impact next activity.
 */
object AcademyRecommendationEngine {

    fun buildRecommendations(
        state: AcademyProgressState,
        index: AcademyCurriculumIndex,
        todayEpochDay: Long
    ): List<LearningRecommendation> {
        val recs = mutableListOf<LearningRecommendation>()

        // 1. Resume active lesson in progress
        val activeId = state.activeLessonId
        if (activeId != null) {
            val activeRecord = state.lessonRecords[activeId]
            val summary = index.lessons.firstOrNull { it.id == activeId }
            if (summary != null && activeRecord?.status == LessonProgressStatus.IN_PROGRESS) {
                val section = LessonSectionType.fromStep(activeRecord.lastSectionStep)
                recs += LearningRecommendation(
                    id = "rec_resume_$activeId",
                    kind = RecommendationKind.RESUME_LESSON,
                    titleVi = "Tiếp tục: ${summary.title}",
                    reasonVi = "Bạn đang học dở ở bước ${section.stepNumber}/9 (${section.titleVi}).",
                    actionLabelVi = "Học tiếp",
                    lessonId = activeId,
                    startStep = activeRecord.lastSectionStep
                )
            }
        }

        // 2. Due spaced-review items
        val dueReviews = state.reviewQueue.filter { it.nextReviewEpochDay <= todayEpochDay || it.wrongCount >= 2 }
        if (dueReviews.isNotEmpty()) {
            recs += LearningRecommendation(
                id = "rec_due_review",
                kind = RecommendationKind.DUE_REVIEW,
                titleVi = "Ôn nhanh ${dueReviews.size} mẫu câu & lỗi cần nhớ",
                reasonVi = "Lặp lại ngắt quãng giúp bật phản xạ nói ngay mà không cần dịch trong đầu.",
                actionLabelVi = "Mở Ôn tập"
            )
        }

        // 3. Dimension weakness coaching
        val dims = state.cumulativeDimensions
        if (dims != null) {
            when {
                dims.fluency < 70 -> {
                    val targetLesson = findLessonByTopicHint(index, state.currentLevel, listOf("routine", "update", "opinion", "debate"))
                    recs += LearningRecommendation(
                        id = "rec_weak_fluency",
                        kind = RecommendationKind.WEAK_DIMENSION_DRILL,
                        titleVi = "Tăng tốc độ phản xạ & Độ trôi chảy (${dims.fluency}/100)",
                        reasonVi = "Điểm trôi chảy đang thấp hơn mục tiêu. Hãy luyện Practice D (Hỏi-Đáp) và Thử thách 60s.",
                        actionLabelVi = "Luyện phản xạ",
                        lessonId = targetLesson?.id,
                        startStep = LessonSectionType.SPEAKING_PRACTICE.stepNumber
                    )
                }
                dims.naturalness < 72 || dims.grammar < 72 -> {
                    val targetLesson = findLessonByTopicHint(index, state.currentLevel, listOf("colleague", "intro", "mistake", "negoti"))
                    recs += LearningRecommendation(
                        id = "rec_weak_naturalness",
                        kind = RecommendationKind.WEAK_DIMENSION_DRILL,
                        titleVi = "Chuyển từ câu dịch Việt → Anh tự nhiên",
                        reasonVi = "Cải thiện độ tự nhiên (${dims.naturalness}/100) bằng Practice C & mục Lỗi người Việt.",
                        actionLabelVi = "Sửa diễn đạt",
                        lessonId = targetLesson?.id,
                        startStep = LessonSectionType.COMMON_MISTAKES.stepNumber
                    )
                }
                dims.pronunciation < 72 -> {
                    val targetLesson = index.lessons.firstOrNull { it.levelId == state.currentLevel }
                    recs += LearningRecommendation(
                        id = "rec_weak_pron",
                        kind = RecommendationKind.WEAK_DIMENSION_DRILL,
                        titleVi = "Củng cố phát âm & nối âm (${dims.pronunciation}/100)",
                        reasonVi = "Nghe chậm và lặp lại theo cụm ở Practice A để rõ âm cuối hơn.",
                        actionLabelVi = "Luyện phát âm",
                        lessonId = targetLesson?.id,
                        startStep = LessonSectionType.SPEAKING_PRACTICE.stepNumber
                    )
                }
            }
        }

        // 4. Low-scoring completed lesson reinforcement
        val weakCompleted = state.lessonRecords.values
            .filter { it.status == LessonProgressStatus.COMPLETED && it.bestScore in 1..72 }
            .minByOrNull { it.bestScore }
        if (weakCompleted != null) {
            val summary = index.lessons.firstOrNull { it.id == weakCompleted.lessonId }
            if (summary != null) {
                recs += LearningRecommendation(
                    id = "rec_reinforce_${summary.id}",
                    kind = RecommendationKind.TOPIC_REINFORCEMENT,
                    titleVi = "Luyện lại: ${summary.title}",
                    reasonVi = "Điểm cao nhất hiện tại là ${weakCompleted.bestScore}/100 — luyện thêm Role-play để vững phản xạ.",
                    actionLabelVi = "Luyện lại",
                    lessonId = summary.id,
                    startStep = LessonSectionType.SPEAKING_PRACTICE.stepNumber
                )
            }
        }

        // 5. Next lesson in current level or Level-Up readiness
        val currentGroup = state.currentLevel.group
        val currentLevelLessons = index.lessons
            .filter { it.levelId.group == currentGroup }
            .sortedBy { it.levelId.order * 1000 + it.orderInLevel }
        val nextUnfinished = currentLevelLessons.firstOrNull { summary ->
            state.lessonRecords[summary.id]?.status != LessonProgressStatus.COMPLETED &&
                summary.id != activeId
        }
        if (nextUnfinished != null) {
            recs += LearningRecommendation(
                id = "rec_next_${nextUnfinished.id}",
                kind = RecommendationKind.NEXT_LESSON,
                titleVi = "Bài tiếp theo (${state.currentLevel.shortTitle}): ${nextUnfinished.title}",
                reasonVi = nextUnfinished.subtitleVi,
                actionLabelVi = "Bắt đầu nói",
                lessonId = nextUnfinished.id,
                startStep = LessonSectionType.WARM_UP.stepNumber
            )
        } else if (currentLevelLessons.isNotEmpty() && currentGroup.next != null) {
            val nextGroup = currentGroup.next!!
            val nextLevel = nextGroup.levels.first()
            recs += LearningRecommendation(
                id = "rec_level_up_${nextLevel.name}",
                kind = RecommendationKind.LEVEL_UP_READY,
                titleVi = "Sẵn sàng lên nhóm ${nextGroup.titleVi}",
                reasonVi = "Bạn đã hoàn thành toàn bộ bài ở nhóm ${currentGroup.titleVi}!",
                actionLabelVi = "Nâng cấp",
                targetLevel = nextLevel
            )
        }

        return recs.distinctBy { it.id }.take(4)
    }

    private fun findLessonByTopicHint(
        index: AcademyCurriculumIndex,
        level: SpeakingLevelId,
        hints: List<String>
    ) = index.lessons.filter { it.levelId == level }.firstOrNull { l ->
        hints.any { h -> l.id.contains(h, ignoreCase = true) || l.title.contains(h, ignoreCase = true) }
    } ?: index.lessons.firstOrNull { it.levelId == level }
}
