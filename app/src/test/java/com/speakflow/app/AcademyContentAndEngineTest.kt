package com.speakflow.app

import com.speakflow.app.data.model.AcademyCurriculumIndex
import com.speakflow.app.data.model.AcademyExercise
import com.speakflow.app.data.model.AcademyExerciseType
import com.speakflow.app.data.model.AcademyLesson
import com.speakflow.app.data.model.AcademyPillarId
import com.speakflow.app.data.model.AcademyProgressState
import com.speakflow.app.data.model.AssessmentMethod
import com.speakflow.app.data.model.LessonProgressStatus
import com.speakflow.app.data.model.PersonalBackupBundle
import com.speakflow.app.data.model.SevenDimensionScore
import com.speakflow.app.data.model.SpeakingLevelId
import com.speakflow.app.data.repository.AcademyRepository
import com.speakflow.app.data.repository.completeAcademyLesson
import com.speakflow.app.data.repository.markReviewItemPracticed
import com.speakflow.app.data.repository.recordLessonSectionVisit
import com.speakflow.app.engine.AcademyAssessmentEngine
import com.speakflow.app.engine.AcademyRecommendationEngine
import com.speakflow.app.engine.RecommendationKind
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class AcademyContentAndEngineTest {

    private val academyDir = File("src/main/assets/academy")

    private val index: AcademyCurriculumIndex by lazy {
        AcademyRepository.parseIndex(File(academyDir, "curriculum_index.json").readText())
    }

    private val allLessons: List<AcademyLesson> by lazy {
        index.lessons.map { it.lessonFile }.distinct().flatMap { bundleFile ->
            AcademyRepository.parseLessonBundle(File(academyDir, bundleFile).readText()).lessons
        }
    }

    @Test
    fun curriculumIndexAndBundlesAreCompleteAndConsistent() {
        assertEquals("7 TOEIC-referenced speaking levels", 7, index.levels.size)
        assertEquals(SpeakingLevelId.entries.toList(), index.levels.map { it.id })
        assertEquals("25 core topics + 6 scenario-pack topics", 31, index.topics.size)
        index.topics.forEach { topic ->
            assertTrue("${topic.id} has at least 1 lesson", topic.lessonIds.isNotEmpty())
        }
        assertEquals("all 5 pillars represented", AcademyPillarId.entries.toSet(), index.topics.map { it.pillarId }.toSet())
        assertEquals("25 core lessons + 150 pack lessons indexed", 175, index.lessons.size)

        val bundled = allLessons
        assertEquals("175 lessons across bundles", 175, bundled.size)
        assertEquals("unique lesson IDs", bundled.size, bundled.map { it.id }.toSet().size)
        assertEquals("index matches bundles", index.lessons.map { it.id }.toSet(), bundled.map { it.id }.toSet())

        // Every topic referenced by a lesson exists
        val topicIds = index.topics.map { it.id }.toSet()
        bundled.forEach { lesson ->
            assertTrue("${lesson.id} topicId exists", lesson.topicId in topicIds)
            assertTrue("${lesson.id} objectives non-empty", lesson.learningObjectivesVi.isNotEmpty())
            assertTrue("${lesson.id} warmUp prompt non-blank", lesson.warmUp.openQuestionEn.isNotBlank())
            assertTrue("${lesson.id} expressions >= 3", lesson.expressions.size >= 3)
            assertTrue("${lesson.id} vocabulary >= 4", lesson.vocabulary.size >= 4)
            assertTrue("${lesson.id} dialogue >= 4 lines", lesson.modelDialogue.lines.size >= 4)
            assertTrue("${lesson.id} listening exercises non-empty", lesson.listeningExercises.isNotEmpty())
            assertTrue("${lesson.id} speaking exercises non-empty", lesson.speakingExercises.isNotEmpty())
            assertTrue("${lesson.id} common mistakes non-empty", lesson.commonMistakes.isNotEmpty())
            assertTrue("${lesson.id} quick review non-empty", lesson.quickReviewExercises.isNotEmpty())
            assertTrue("${lesson.id} final challenge checkpoints", lesson.finalChallenge.requiredCheckpointsVi.isNotEmpty())
        }

        // All 17 exercise types exist across the curriculum
        val allExercises = bundled.flatMap { l ->
            l.listeningExercises + l.speakingExercises + l.quickReviewExercises + l.commonMistakes.map { it.fixExercise }
        }
        assertEquals("unique exercise IDs", allExercises.size, allExercises.map { it.id }.toSet().size)
        val presentTypes = allExercises.map { it.type }.toSet()
        assertEquals("all 17 exercise types covered", AcademyExerciseType.entries.toSet(), presentTypes)
    }

    @Test
    fun objectiveFillAndOrderingExercisesEvaluateAccurately() {
        val mcq = AcademyExercise(
            id = "t_mcq",
            type = AcademyExerciseType.MULTIPLE_CHOICE,
            instructionVi = "Chọn câu đúng",
            options = listOf("I am agree with you.", "I couldn't agree more.", "According to me yes."),
            expectedAnswer = "I couldn't agree more.",
            explanationVi = "Diễn đạt tán thành tự nhiên."
        )
        val pass = AcademyAssessmentEngine.evaluateExercise(mcq, selectedOption = "I couldn't agree more.")
        assertTrue(pass.isPassed)
        assertEquals(100, pass.score)
        assertEquals(listOf(AssessmentMethod.OBJECTIVE_KEY), pass.dimensionScore.methodsUsed)

        val fail = AcademyAssessmentEngine.evaluateExercise(mcq, selectedOption = "I am agree with you.")
        assertFalse(fail.isPassed)
        assertEquals(25, fail.score)

        val fill = AcademyExercise(
            id = "t_fill",
            type = AcademyExerciseType.FILL_IN_THE_BLANK,
            instructionVi = "Điền cụm từ",
            expectedAnswer = "walk you through",
            alternativeAnswers = listOf("take you through")
        )
        val altPass = AcademyAssessmentEngine.evaluateExercise(fill, userText = "Take you through")
        assertTrue(altPass.isPassed)

        val order = AcademyExercise(
            id = "t_order",
            type = AcademyExerciseType.SENTENCE_ORDERING,
            instructionVi = "Sắp xếp câu",
            orderingItems = listOf("Could you", "give me", "an update?"),
            expectedAnswer = "Could you give me an update?"
        )
        val partialOrder = AcademyAssessmentEngine.evaluateExercise(
            order,
            submittedOrdering = listOf("Could you", "an update?", "give me")
        )
        assertFalse(partialOrder.isPassed)
        assertEquals(33, partialOrder.score)
    }

    @Test
    fun speakingShadowingVietlishAndFinalChallengeEvaluation() {
        val shadow = AcademyExercise(
            id = "t_shadow",
            type = AcademyExerciseType.SHADOWING,
            instructionVi = "Đọc đuổi",
            promptEn = "Let's circle back on this tomorrow morning.",
            expectedAnswer = "Let's circle back on this tomorrow morning."
        )
        val shadowRes = AcademyAssessmentEngine.evaluateExercise(
            shadow,
            userText = "Let's circle back on this tomorrow morning.",
            durationMs = 2600L,
            hesitationPercent = 5
        )
        assertTrue(shadowRes.isPassed)
        assertNotNull(shadowRes.pronunciationReport)
        assertTrue(AssessmentMethod.ASR_IPA_ALIGNMENT in shadowRes.dimensionScore.methodsUsed)

        val errorFix = AcademyExercise(
            id = "t_err",
            type = AcademyExerciseType.ERROR_CORRECTION,
            instructionVi = "Sửa lỗi người Việt",
            mechanicalVietlishExample = "We will discuss about the budget.",
            expectedAnswer = "We'll discuss the budget in detail.",
            alternativeAnswers = listOf("Let's discuss the budget together."),
            requiredKeywordGroups = listOf(listOf("discuss"), listOf("budget"))
        )
        val vietlishAttempt = AcademyAssessmentEngine.evaluateExercise(
            errorFix,
            userText = "We will discuss about the budget."
        )
        assertFalse("mechanical Vietlish repetition should fail error correction", vietlishAttempt.isPassed)

        val fixedAttempt = AcademyAssessmentEngine.evaluateExercise(
            errorFix,
            userText = "Let's discuss the budget during the meeting."
        )
        assertTrue("natural correction should pass", fixedAttempt.isPassed)

        val lesson = allLessons.first()
        val finalRes = AcademyAssessmentEngine.evaluateFinalChallenge(
            challenge = lesson.finalChallenge,
            spokenText = lesson.finalChallenge.sampleAnswerEn,
            durationMs = 22_000L,
            hesitationPercent = 8,
            selfCheckPassedCount = lesson.finalChallenge.selfCheckCriteriaVi.size
        )
        assertTrue("sample answer should pass final challenge", finalRes.isPassed)
        assertTrue(AssessmentMethod.ASR_IPA_ALIGNMENT in finalRes.dimensionScore.methodsUsed)
        assertTrue(AssessmentMethod.HEURISTIC_RUBRIC in finalRes.dimensionScore.methodsUsed)
        assertTrue(AssessmentMethod.SELF_ASSESSMENT in finalRes.dimensionScore.methodsUsed)
    }

    @Test
    fun progressReducersRecommendationsAndV1BackupCompatibilityWork() {
        val lesson1 = allLessons.first { it.id == "L1_U1_INTRO" }
        val lesson2 = allLessons.first { it.id == "L1_U2_ROUTINE" }
        val lesson3 = allLessons.first { it.id == "L1_U3_HEALTH_HOBBIES" }
        val day = 20_400L

        var state = AcademyProgressState(currentLevel = SpeakingLevelId.FOUNDATION)
        state = recordLessonSectionVisit(state, lesson1.id, sectionStep = 4)
        assertEquals(LessonProgressStatus.IN_PROGRESS, state.lessonRecords[lesson1.id]?.status)

        val recsMidLesson = AcademyRecommendationEngine.buildRecommendations(state, index, day)
        assertTrue(recsMidLesson.any { it.kind == RecommendationKind.RESUME_LESSON && it.lessonId == lesson1.id })

        val dims = SevenDimensionScore(85, 78, 82, 80, 84, 88, 83)
        state = completeAcademyLesson(state, lesson1, finalScore = 84, dimensionScore = dims, durationSec = 420L, todayEpochDay = day)
        assertEquals(LessonProgressStatus.COMPLETED, state.lessonRecords[lesson1.id]?.status)
        assertTrue("review items populated after completion", state.reviewQueue.isNotEmpty())

        // Mark due review practiced
        val firstReview = state.reviewQueue.first()
        state = markReviewItemPracticed(state, firstReview.id, passed = true, todayEpochDay = day + 1)
        val updatedReview = state.reviewQueue.first { it.id == firstReview.id }
        assertEquals(1, updatedReview.masteryLevel)
        assertTrue(updatedReview.nextReviewEpochDay > day + 1)

        // Nhóm "Cơ bản" gộp Foundation + Elementary: hoàn thành mức 1 thì gợi ý bài kế tiếp trong cùng nhóm
        state = completeAcademyLesson(state, lesson2, finalScore = 88, dimensionScore = dims, durationSec = 390L, todayEpochDay = day)
        state = completeAcademyLesson(state, lesson3, finalScore = 90, dimensionScore = dims, durationSec = 410L, todayEpochDay = day)
        val recsSameGroup = AcademyRecommendationEngine.buildRecommendations(state, index, day)
        assertTrue(recsSameGroup.none { it.kind == RecommendationKind.LEVEL_UP_READY })
        assertTrue(recsSameGroup.any { it.kind == RecommendationKind.NEXT_LESSON })

        // Hoàn thành toàn bộ nhóm Cơ bản thì gợi ý lên nhóm Trung cấp
        val remainingBasic = allLessons.filter {
            it.levelId.group == com.speakflow.app.data.model.LevelGroup.BASIC &&
                state.lessonRecords[it.id]?.status != LessonProgressStatus.COMPLETED
        }
        assertTrue("Basic group has many lessons left", remainingBasic.size > 50)
        for (lesson in remainingBasic) {
            state = completeAcademyLesson(state, lesson, finalScore = 88, dimensionScore = dims, durationSec = 400L, todayEpochDay = day)
        }
        val recsLevelUp = AcademyRecommendationEngine.buildRecommendations(state, index, day)
        assertTrue(recsLevelUp.any { it.kind == RecommendationKind.LEVEL_UP_READY && it.targetLevel == SpeakingLevelId.PRE_INTERMEDIATE })

        // Backward compatibility: older v1 JSON (with schemaVersion = 1 or omitted) without academyProgress decodes cleanly
        val v1Json = """
            {
              "schemaVersion": 1,
              "exportedAtEpochMs": 1700000000000,
              "progress": {
                "completedSessions": 3,
                "averageScore": 81,
                "streakDays": 2
              },
              "customScenarios": []
            }
        """.trimIndent()
        val legacyJsonWithoutVersion = """
            {
              "exportedAtEpochMs": 1700000000000,
              "progress": {
                "completedSessions": 4,
                "averageScore": 85
              },
              "customScenarios": []
            }
        """.trimIndent()
        val parser = Json { ignoreUnknownKeys = true }
        val decodedV1 = parser.decodeFromString<PersonalBackupBundle>(v1Json)
        assertEquals(1, decodedV1.schemaVersion)
        assertEquals(3, decodedV1.progress.completedSessions)
        assertEquals(null, decodedV1.academyProgress)

        val decodedLegacy = parser.decodeFromString<PersonalBackupBundle>(legacyJsonWithoutVersion)
        assertEquals(PersonalBackupBundle.CURRENT_SCHEMA_VERSION, decodedLegacy.schemaVersion)
        assertEquals(4, decodedLegacy.progress.completedSessions)
        assertEquals(null, decodedLegacy.academyProgress)
    }
}
