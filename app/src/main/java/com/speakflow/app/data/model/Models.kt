package com.speakflow.app.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class ScenarioCategory(val labelVi: String, val labelEn: String) {
    DAILY_LIFE("Đời thường", "Daily Life"),
    WORKPLACE("Công sở", "Workplace"),
    TECH_IT("Công nghệ IT", "Tech & IT"),
    PROCUREMENT("Thu mua", "Procurement"),
    BUSINESS("Kinh doanh", "Business"),
    TRAVEL("Du lịch", "Travel"),
    SOCIAL("Giao tiếp xã hội", "Social"),
    LOVE("Tình yêu", "Love"),
    FAMILY("Gia đình", "Family"),
    CUSTOM("Cá nhân", "Custom")
}

@Serializable
enum class DifficultyLevel(val label: String) {
    A2_BASIC("A2 · Cơ bản"),
    B1_CONVERSATIONAL("B1 · Giao tiếp"),
    B2_FLUENT("B2 · Lưu loát"),
    C1_EXECUTIVE("C1 · Chuyên nghiệp");

    /** Nhóm trình độ hiển thị cho người học (Cơ bản / Trung cấp / Nâng cao). */
    val group: LevelGroup
        get() = when (this) {
            A2_BASIC -> LevelGroup.BASIC
            B1_CONVERSATIONAL, B2_FLUENT -> LevelGroup.MID
            C1_EXECUTIVE -> LevelGroup.ADVANCED
        }
}

enum class PracticeMode(val titleVi: String, val subtitleVi: String) {
    SHADOWING("Luyện phát âm & Shadowing", "Nghe mẫu, nhại lại và sửa lỗi từng âm vị IPA"),
    ROLEPLAY("Nhập vai hội thoại AI", "Phản xạ đa lượt theo tình huống thực tế"),
    FREE_TALK("Thử thách nói 60s", "Đo tốc độ nói (WPM), độ trôi chảy & độ tự nhiên")
}

@Serializable
data class PracticePhrase(
    val id: String,
    val english: String,
    val ipa: String,
    val vietnameseMeaning: String,
    val naturalNote: String,
    val linkedSpeechTip: String,
    val focusWords: List<String>
)

@Serializable
data class DialogueTurn(
    val id: String,
    val aiPrompt: String,
    val aiPromptVi: String,
    val suggestedNaturalResponse: String,
    val alternativeNaturalResponse: String,
    val expectedKeywords: List<String>,
    val naturalUpgradeTip: String
)

@Serializable
data class SpeakingScenario(
    val id: String,
    val title: String,
    val subtitleVi: String,
    val category: ScenarioCategory,
    val level: DifficultyLevel,
    val estimatedMinutes: Int,
    val partnerRole: String,
    val contextVi: String,
    val shadowingPhrases: List<PracticePhrase>,
    val dialogueTurns: List<DialogueTurn>,
    val freeTalkPromptEn: String,
    val freeTalkPromptVi: String,
    val keyExpressions: List<Pair<String, String>>,
    val contextTagVi: String = "",
    val isCustom: Boolean = false
)

enum class WordAssessmentStatus {
    CORRECT,
    MISPRONOUNCED,
    MISSING,
    EXTRA
}

data class WordFeedback(
    val expectedWord: String,
    val spokenWord: String?,
    val expectedIpa: String,
    val status: WordAssessmentStatus,
    val similarity: Float,
    val coachingTipVi: String? = null
)

data class PronunciationIssue(
    val word: String,
    val ipa: String,
    val categoryVi: String,
    val tipVi: String
)

data class PronunciationReport(
    val targetText: String,
    val spokenText: String,
    val overallScore: Int,
    val accuracyScore: Int,
    val fluencyScore: Int,
    val completenessScore: Int,
    val estimatedWpm: Int,
    val fillerWordCount: Int,
    val hesitationPercent: Int,
    val wordFeedbacks: List<WordFeedback>,
    val topIssues: List<PronunciationIssue>,
    val naturalnessTipVi: String?,
    val durationMs: Long
)

data class RoleplayMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val translationVi: String? = null,
    val pronunciationScore: Int? = null,
    val naturalRewrite: String? = null,
    val coachingNoteVi: String? = null,
    val mispronouncedWords: List<WordFeedback> = emptyList()
)

data class FreeChatPersona(
    val id: String,
    val name: String,
    val roleEn: String,
    val domainLabelVi: String,
    val openingEn: String,
    val openingVi: String,
    val sampleKeywords: List<String>
)

@Serializable
data class TroubleWord(
    val word: String,
    val ipa: String,
    val tipVi: String,
    val errorCount: Int = 1,
    val masteredCount: Int = 0
)

@Serializable
data class UserProgress(
    val streakDays: Int = 1,
    val lastPracticeEpochDay: Long = 0L,
    val scoredSessions: Int = 0,
    val totalSpeakingSeconds: Long = 0L,
    val completedSessions: Int = 0,
    val averageScore: Int = 0,
    val troubleWords: List<TroubleWord> = emptyList()
)

@Serializable
data class PersonalBackupBundle(
    val exportedAtEpochMs: Long,
    val progress: UserProgress,
    val customScenarios: List<SpeakingScenario>,
    val schemaVersion: Int = CURRENT_SCHEMA_VERSION,
    val academyProgress: AcademyProgressState? = null
) {
    companion object {
        const val CURRENT_SCHEMA_VERSION = 2
    }
}

enum class ModelPackCategory(val labelVi: String) {
    STT_OFFLINE("Nhận diện giọng nói Offline (STT)"),
    TTS_NATURAL("Giọng đọc bản xứ Offline (TTS)"),
    LLM_ROLEPLAY("AI Hội thoại Tự do (Local LLM)")
}

data class OfflineModelPack(
    val id: String,
    val name: String,
    val category: ModelPackCategory,
    val sizeMb: Int,
    val minRamGb: Int,
    val descriptionVi: String,
    val downloadUrl: String,
    val fileName: String,
    val isDownloaded: Boolean = false,
    val isDownloading: Boolean = false,
    val progress: Float = 0f,
    val statusMessage: String? = null,
    /** False when the app cannot use this pack yet (download is disabled). */
    val supported: Boolean = true,
    /** True for gated models: the user downloads the file elsewhere and imports it. */
    val requiresManualImport: Boolean = false
)

@Serializable
data class RemoteAppVersion(
    val versionCode: Int,
    val versionName: String,
    val apkUrl: String = DEFAULT_MASTER_APK_URL,
    val releaseNotesVi: String = ""
) {
    companion object {
        const val MASTER_VERSION_URL =
            "https://raw.githubusercontent.com/cuongss98/speakflow/master/version.json"
        const val DEFAULT_MASTER_APK_URL =
            "https://media.githubusercontent.com/media/cuongss98/speakflow/master/app/build/outputs/apk/debug/app-debug.apk"
    }
}
