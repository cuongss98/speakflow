package com.speakflow.app.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class SpeakingLevelId(
    val order: Int,
    val toeicRange: String,
    val shortTitle: String,
    val titleVi: String,
    val cefrHint: String
) {
    // shortTitle là tên nhóm hiển thị cho người học (Cơ bản / Trung cấp / Nâng cao).
    FOUNDATION(1, "350–450", "Cơ bản", "Nền tảng phản xạ", "A1–A2"),
    ELEMENTARY(2, "451–550", "Cơ bản", "Giao tiếp quen thuộc", "A2"),
    PRE_INTERMEDIATE(3, "551–650", "Trung cấp", "Hội thoại hằng ngày", "A2–B1"),
    INTERMEDIATE(4, "651–750", "Trung cấp", "Giao tiếp công việc", "B1"),
    UPPER_INTERMEDIATE(5, "751–850", "Nâng cao", "Hội thoại linh hoạt", "B2"),
    ADVANCED(6, "851–920", "Nâng cao", "Giao tiếp chuyên nghiệp", "B2–C1"),
    PROFICIENT(7, "921–990", "Nâng cao", "Diễn đạt tự nhiên & chuyên sâu", "C1–C2");

    val group: LevelGroup
        get() = when (this) {
            FOUNDATION, ELEMENTARY -> LevelGroup.BASIC
            PRE_INTERMEDIATE, INTERMEDIATE -> LevelGroup.MID
            UPPER_INTERMEDIATE, ADVANCED, PROFICIENT -> LevelGroup.ADVANCED
        }

    companion object {
        fun fromOrder(order: Int): SpeakingLevelId =
            entries.firstOrNull { it.order == order } ?: PRE_INTERMEDIATE
    }
}

/** Ba nhóm trình độ hiển thị cho người học; 7 mức chi tiết được gộp bên trong. */
enum class LevelGroup(val titleVi: String, val descriptionVi: String) {
    BASIC("Cơ bản", "Câu ngắn, tình huống quen thuộc"),
    MID("Trung cấp", "Hội thoại hằng ngày và công việc"),
    ADVANCED("Nâng cao", "Trao đổi linh hoạt, chuyên nghiệp");

    /** Các mức chi tiết thuộc nhóm, theo thứ tự tăng dần. */
    val levels: List<SpeakingLevelId>
        get() = SpeakingLevelId.entries.filter { it.group == this }

    val next: LevelGroup?
        get() = entries.getOrNull(ordinal + 1)
}

@Serializable
data class SpeakingLevelSpec(
    val id: SpeakingLevelId,
    val learningObjectives: List<String>,
    val speakingCompetencies: List<String>,
    val vocabularyRange: String,
    val sentenceComplexity: String,
    val listeningComprehension: String,
    val targetResponseSpeedSec: Int,
    val targetWpmRange: String,
    val conversationLengthDesc: String,
    val recommendedFreeSpeakSec: Int,
    val realLifeScenarios: List<String>,
    val expectedOutcomes: List<String>
)

@Serializable
enum class AcademyPillarId(val titleEn: String, val titleVi: String) {
    DAILY_COMMUNICATION("Daily Communication", "Giao tiếp Đời sống"),
    WORKPLACE_ENGLISH("Workplace English", "Tiếng Anh Công sở"),
    PROFESSIONAL_COMMUNICATION("Professional Communication", "Giao tiếp Chuyên nghiệp"),
    CAREER_DEVELOPMENT("Career Development", "Phát triển Sự nghiệp"),
    ADVANCED_COMMUNICATION("Advanced Communication", "Giao tiếp Chuyên sâu & Phản biện")
}

@Serializable
data class AcademyTopic(
    val id: String,
    val pillarId: AcademyPillarId,
    val titleEn: String,
    val titleVi: String,
    val descriptionVi: String,
    val lessonIds: List<String> = emptyList()
)

@Serializable
data class AcademyLessonSummary(
    val id: String,
    val topicId: String,
    val pillarId: AcademyPillarId,
    val levelId: SpeakingLevelId,
    val orderInLevel: Int,
    val difficulty: Int,
    val title: String,
    val subtitleVi: String,
    val estimatedMinutes: Int,
    val prerequisiteIds: List<String> = emptyList(),
    val lessonFile: String
)

@Serializable
data class AcademyCurriculumIndex(
    val schemaVersion: Int = 1,
    val levels: List<SpeakingLevelSpec>,
    val topics: List<AcademyTopic>,
    val lessons: List<AcademyLessonSummary>
)

@Serializable
enum class ExpressionRegister(val labelVi: String) {
    FORMAL("Trang trọng"),
    NEUTRAL("Trung tính"),
    INFORMAL("Thân mật")
}

@Serializable
enum class LessonSectionType(val stepNumber: Int, val titleVi: String) {
    WARM_UP(1, "Khởi động phản xạ"),
    EXPRESSIONS(2, "Mẫu câu thực tế"),
    VOCABULARY(3, "Từ vựng ngữ cảnh"),
    MODEL_DIALOGUE(4, "Hội thoại mẫu"),
    LISTENING(5, "Luyện nghe"),
    SPEAKING_PRACTICE(6, "Thực hành nói A–F"),
    COMMON_MISTAKES(7, "Lỗi người Việt hay gặp"),
    QUICK_REVIEW(8, "Ôn nhanh phản xạ"),
    FINAL_CHALLENGE(9, "Thử thách giao tiếp");

    companion object {
        fun fromStep(step: Int): LessonSectionType =
            entries.firstOrNull { it.stepNumber == step } ?: WARM_UP
    }
}

@Serializable
data class AcademyDialogueLine(
    val speaker: String,
    val english: String,
    val vietnamese: String,
    val audioAssetPath: String? = null
)

@Serializable
data class LessonWarmUp(
    val situationVi: String,
    val openQuestionEn: String,
    val openQuestionVi: String,
    val sampleAnswerEn: String,
    val sampleAnswerVi: String,
    val activationPromptsEn: List<String>,
    val miniDialogue: List<AcademyDialogueLine> = emptyList()
)

@Serializable
data class AcademyExpression(
    val id: String,
    val english: String,
    val ipa: String,
    val vietnamese: String,
    val contextVi: String,
    val exampleEn: String,
    val exampleVi: String,
    val alternatives: List<String>,
    val register: ExpressionRegister,
    val pronunciationTipVi: String
)

@Serializable
data class AcademyVocabulary(
    val id: String,
    val phrase: String,
    val ipa: String,
    val meaningVi: String,
    val exampleEn: String,
    val exampleVi: String,
    val collocations: List<String>,
    val vietnameseMistakeVi: String
)

@Serializable
data class AcademyModelDialogue(
    val contextVi: String,
    val characters: List<String>,
    val lines: List<AcademyDialogueLine>,
    val importantExpressions: List<String>,
    val naturalAlternatives: List<String>,
    val naturalnessNotesVi: List<String>
)

@Serializable
enum class AcademyExerciseType(val labelVi: String, val isSpeaking: Boolean) {
    MULTIPLE_CHOICE("Trắc nghiệm tình huống", false),
    FILL_IN_THE_BLANK("Điền từ / cụm từ", false),
    SENTENCE_ORDERING("Sắp xếp câu", false),
    LISTEN_AND_CHOOSE("Nghe & chọn phản hồi đúng", false),
    LISTEN_AND_REPEAT("Practice A · Nghe & lặp lại", true),
    READ_ALOUD("Practice B · Đọc thành tiếng", true),
    TRANSLATION_PRACTICE("Practice C · Tư duy Việt → Anh", true),
    QUESTION_AND_ANSWER("Practice D · Hỏi & phản xạ nhanh", true),
    CONVERSATION_COMPLETION("Hoàn thành hội thoại", false),
    DIALOGUE_ORDERING("Sắp xếp thứ tự hội thoại", false),
    ROLE_PLAY("Practice E · Nhập vai tình huống", true),
    FREE_SPEAKING("Practice F · Nói tự do có cấu trúc", true),
    SITUATION_RESPONSE("Phản xạ xử lý tình huống", true),
    VOCABULARY_IN_CONTEXT("Từ vựng trong ngữ cảnh", false),
    ERROR_CORRECTION("Sửa lỗi diễn đạt người Việt", true),
    SHADOWING("Shadowing nối âm & ngữ điệu", true),
    TIMED_SPEAKING_CHALLENGE("Thử thách nói giới hạn thời gian", true)
}

@Serializable
data class RolePlayTurnSpec(
    val partnerLineEn: String,
    val partnerLineVi: String,
    val learnerGoalVi: String,
    val suggestedEn: String,
    val expectedKeywords: List<String>
)

@Serializable
data class AcademyExercise(
    val id: String,
    val type: AcademyExerciseType,
    val practiceTag: String? = null,
    val instructionVi: String,
    val difficulty: Int = 2,
    val promptEn: String = "",
    val promptVi: String = "",
    val audioTextEn: String? = null,
    val audioAssetPath: String? = null,
    val options: List<String> = emptyList(),
    val orderingItems: List<String> = emptyList(),
    val expectedAnswer: String = "",
    val alternativeAnswers: List<String> = emptyList(),
    val requiredKeywordGroups: List<List<String>> = emptyList(),
    val mechanicalVietlishExample: String? = null,
    val rolePlayRoleVi: String? = null,
    val rolePlayPartnerVi: String? = null,
    val rolePlayObjectiveVi: String? = null,
    val rolePlayTurns: List<RolePlayTurnSpec> = emptyList(),
    val suggestedStructureVi: List<String> = emptyList(),
    val targetDurationSec: Int = 45,
    val explanationVi: String = "",
    val scoringCriteriaVi: List<String> = emptyList(),
    val relatedVocabIds: List<String> = emptyList(),
    val relatedExpressionIds: List<String> = emptyList()
)

@Serializable
data class AcademyCommonMistake(
    val id: String,
    val categoryVi: String,
    val incorrectEn: String,
    val correctEn: String,
    val naturalEn: String,
    val explanationVi: String,
    val fixExercise: AcademyExercise
)

@Serializable
data class FinalSpeakingChallenge(
    val id: String,
    val scenarioVi: String,
    val promptEn: String,
    val promptVi: String,
    val targetDurationSec: Int,
    val requiredCheckpointsVi: List<String>,
    val requiredKeywordGroups: List<List<String>>,
    val recommendedExpressions: List<String>,
    val sampleAnswerEn: String,
    val sampleAnswerVi: String,
    val selfCheckCriteriaVi: List<String>
)

@Serializable
data class AcademyLesson(
    val id: String,
    val topicId: String,
    val pillarId: AcademyPillarId,
    val levelId: SpeakingLevelId,
    val difficulty: Int,
    val estimatedMinutes: Int,
    val title: String,
    val subtitleVi: String,
    val learningObjectivesVi: List<String>,
    val realLifeScenarioVi: String,
    val expectedSpeakingOutcomeVi: String,
    val warmUp: LessonWarmUp,
    val expressions: List<AcademyExpression>,
    val vocabulary: List<AcademyVocabulary>,
    val modelDialogue: AcademyModelDialogue,
    val listeningExercises: List<AcademyExercise>,
    val speakingExercises: List<AcademyExercise>,
    val commonMistakes: List<AcademyCommonMistake>,
    val quickReviewExercises: List<AcademyExercise>,
    val finalChallenge: FinalSpeakingChallenge
)

@Serializable
data class AcademyLessonBundle(
    val schemaVersion: Int = 1,
    val lessons: List<AcademyLesson>
)

@Serializable
enum class AssessmentMethod(val labelVi: String) {
    OBJECTIVE_KEY("Đáp án đối chiếu"),
    ASR_IPA_ALIGNMENT("Nhận diện giọng nói & IPA"),
    HEURISTIC_RUBRIC("Phân tích cấu trúc & ngữ cảnh"),
    SELF_ASSESSMENT("Tự đánh giá theo tiêu chí")
}

@Serializable
data class SevenDimensionScore(
    val fluency: Int,
    val pronunciation: Int,
    val vocabulary: Int,
    val grammar: Int,
    val coherence: Int,
    val taskAchievement: Int,
    val naturalness: Int,
    val methodsUsed: List<AssessmentMethod> = emptyList()
) {
    val overall: Int
        get() = ((fluency + pronunciation + vocabulary + grammar + coherence + taskAchievement + naturalness) / 7f)
            .toInt()
            .coerceIn(0, 100)
}

@Serializable
enum class LessonProgressStatus(val labelVi: String) {
    UNLOCKED("Sẵn sàng"),
    IN_PROGRESS("Đang học"),
    COMPLETED("Hoàn thành")
}

@Serializable
data class ExerciseAttemptRecord(
    val exerciseId: String,
    val lessonId: String,
    val type: AcademyExerciseType,
    val score: Int,
    val userResponse: String,
    val timestampEpochMs: Long
)

@Serializable
data class LessonProgressRecord(
    val lessonId: String,
    val status: LessonProgressStatus = LessonProgressStatus.UNLOCKED,
    val lastSectionStep: Int = 1,
    val bestScore: Int = 0,
    val lastScore: Int = 0,
    val practiceCount: Int = 0,
    val totalTimeSec: Long = 0L,
    val lastPracticedEpochMs: Long = 0L,
    val lastDimensionScore: SevenDimensionScore? = null
)

@Serializable
enum class ReviewItemKind(val labelVi: String) {
    EXPRESSION("Mẫu câu"),
    VOCABULARY("Từ vựng"),
    COMMON_MISTAKE("Lỗi người Việt"),
    WEAK_TOPIC("Chủ đề cần củng cố")
}

@Serializable
data class ReviewItem(
    val id: String,
    val lessonId: String,
    val kind: ReviewItemKind,
    val promptVi: String,
    val targetEn: String,
    val ipaOrHint: String = "",
    val noteVi: String = "",
    val wrongCount: Int = 0,
    val masteryLevel: Int = 0,
    val nextReviewEpochDay: Long = 0L
)

@Serializable
data class AcademyAchievement(
    val id: String,
    val titleVi: String,
    val descriptionVi: String,
    val unlockedAtEpochMs: Long = 0L
)

@Serializable
data class AcademyProgressState(
    val currentLevel: SpeakingLevelId = SpeakingLevelId.PRE_INTERMEDIATE,
    val unlockAllLessons: Boolean = false,
    val activeLessonId: String? = null,
    val lessonRecords: Map<String, LessonProgressRecord> = emptyMap(),
    val recentAttempts: List<ExerciseAttemptRecord> = emptyList(),
    val masteredVocabIds: Set<String> = emptySet(),
    val masteredExpressionIds: Set<String> = emptySet(),
    val reviewQueue: List<ReviewItem> = emptyList(),
    val dailyPracticeSeconds: Map<Long, Long> = emptyMap(),
    val speakingPracticeCount: Int = 0,
    val cumulativeDimensions: SevenDimensionScore? = null,
    val unlockedAchievements: List<AcademyAchievement> = emptyList()
)
