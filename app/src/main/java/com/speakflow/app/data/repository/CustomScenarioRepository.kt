package com.speakflow.app.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.speakflow.app.data.model.DialogueTurn
import com.speakflow.app.data.model.DifficultyLevel
import com.speakflow.app.data.model.PersonalBackupBundle
import com.speakflow.app.data.model.PracticePhrase
import com.speakflow.app.data.model.ScenarioCategory
import com.speakflow.app.data.model.SpeakingScenario
import com.speakflow.app.data.model.UserProgress
import com.speakflow.app.engine.PhonemeDictionary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File
import java.util.UUID

private val Context.customScenarioDataStore by preferencesDataStore(name = "speakflow_custom_scenarios")

/**
 * Unlimited local storage for user-created personal scenarios & phrases,
 * plus 1-tap JSON backup export to device storage.
 */
class CustomScenarioRepository(private val context: Context) {

    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
    }
    private val scenariosKey = stringPreferencesKey("custom_scenarios_json")

    val customScenariosFlow: Flow<List<SpeakingScenario>> = context.customScenarioDataStore.data.map { prefs ->
        val raw = prefs[scenariosKey]
        if (raw.isNullOrBlank()) {
            emptyList()
        } else {
            runCatching { json.decodeFromString<List<SpeakingScenario>>(raw) }.getOrDefault(emptyList())
        }
    }

    suspend fun addCustomScenario(
        title: String,
        category: ScenarioCategory,
        partnerRole: String,
        contextVi: String,
        englishSentences: List<String>
    ): SpeakingScenario {
        val cleanSentences = englishSentences
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .ifEmpty { listOf("Could we align on the next steps and timeline for this week?") }

        val scenarioId = "custom_${UUID.randomUUID().toString().take(8)}"
        val phrases = cleanSentences.mapIndexed { idx, sentence ->
            val words = sentence.split(Regex("\\s+"))
                .map { PhonemeDictionary.normalizeWord(it) }
                .filter { it.length >= 4 }
                .distinct()
                .take(4)
            PracticePhrase(
                id = "${scenarioId}_p$idx",
                english = sentence,
                ipa = PhonemeDictionary.sentenceToIpa(sentence),
                vietnameseMeaning = "Câu luyện cá nhân #${idx + 1}",
                naturalNote = "Tập đọc nối âm mượt mà theo cụm từ (chunking) và nhấn rõ từ khóa chính.",
                linkedSpeechTip = "Chú ý bật đủ âm cuối (-s, -t, -d, -ed) ở các từ: ${words.joinToString(", ")}.",
                focusWords = words
            )
        }

        val turns = cleanSentences.mapIndexed { idx, sentence ->
            val keywords = sentence.split(Regex("\\s+"))
                .map { PhonemeDictionary.normalizeWord(it) }
                .filter { it.length >= 4 }
                .distinct()
                .take(6)
            DialogueTurn(
                id = "${scenarioId}_t$idx",
                aiPrompt = if (idx == 0) {
                    "Let's practice \"$title\"! How would you open this conversation?"
                } else {
                    "Got it — and how would you follow up on that point?"
                },
                aiPromptVi = if (idx == 0) {
                    "Bắt đầu luyện tình huống \"$title\"! Bạn sẽ mở lời như thế nào?"
                } else {
                    "Rõ rồi — bạn sẽ triển khai ý tiếp theo như thế nào?"
                },
                suggestedNaturalResponse = sentence,
                alternativeNaturalResponse = sentence,
                expectedKeywords = keywords,
                naturalUpgradeTip = "Mẹo: Giữ tốc độ 120–150 từ/phút và nhấn trọng âm rõ ở các từ nội dung chính."
            )
        }

        val newScenario = SpeakingScenario(
            id = scenarioId,
            title = title.trim(),
            subtitleVi = contextVi.trim().ifBlank { "Kịch bản luyện nói cá nhân (${cleanSentences.size} câu)" },
            category = category,
            level = DifficultyLevel.B2_FLUENT,
            estimatedMinutes = (cleanSentences.size * 2).coerceIn(3, 15),
            partnerRole = partnerRole.trim().ifBlank { "Speaking Partner" },
            contextVi = contextVi.trim().ifBlank { "Tình huống luyện nói cá nhân hóa." },
            shadowingPhrases = phrases,
            dialogueTurns = turns,
            freeTalkPromptEn = "Speak freely for 60 seconds about \"$title\" using your own words and natural transitions.",
            freeTalkPromptVi = "Nói tự do 60 giây về chủ đề \"$title\" bằng giọng điệu tự nhiên nhất.",
            keyExpressions = cleanSentences.take(3).map { it.take(42) to "Câu mẫu cá nhân" },
            isCustom = true
        )

        context.customScenarioDataStore.edit { prefs ->
            val current = prefs[scenariosKey]?.let {
                runCatching { json.decodeFromString<List<SpeakingScenario>>(it) }.getOrDefault(emptyList())
            } ?: emptyList()
            prefs[scenariosKey] = json.encodeToString(listOf(newScenario) + current)
        }
        return newScenario
    }

    suspend fun deleteCustomScenario(scenarioId: String) {
        context.customScenarioDataStore.edit { prefs ->
            val current = prefs[scenariosKey]?.let {
                runCatching { json.decodeFromString<List<SpeakingScenario>>(it) }.getOrDefault(emptyList())
            } ?: return@edit
            prefs[scenariosKey] = json.encodeToString(current.filterNot { it.id == scenarioId })
        }
    }

    suspend fun exportPersonalBackup(progress: UserProgress): File = withContext(Dispatchers.IO) {
        val customs = customScenariosFlow.first()
        val bundle = PersonalBackupBundle(
            exportedAtEpochMs = System.currentTimeMillis(),
            progress = progress,
            customScenarios = customs
        )
        val outFile = File(context.filesDir, "speakflow_personal_backup.json")
        outFile.writeText(json.encodeToString(bundle))
        outFile
    }
}
