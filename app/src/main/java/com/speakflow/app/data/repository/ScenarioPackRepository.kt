package com.speakflow.app.data.repository

import android.content.Context
import com.speakflow.app.data.model.SpeakingScenario
import com.speakflow.app.engine.PhonemeDictionary
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class ScenarioPack(
    val schemaVersion: Int = 1,
    val scenarios: List<SpeakingScenario> = emptyList()
)

/**
 * Gói 150 tình huống "Nói nhanh" (50 mỗi nhóm Cơ bản / Trung cấp / Nâng cao) nạp từ
 * assets/scenarios/speaknow_pack.json. IPA để trống trong file và được sinh khi nạp.
 */
object ScenarioPackRepository {

    const val ASSET_PATH = "scenarios/speaknow_pack.json"
    const val SUPPORTED_SCHEMA = 1

    private val json = Json { ignoreUnknownKeys = true }

    fun load(context: Context): List<SpeakingScenario> = try {
        val raw = context.assets.open(ASSET_PATH).bufferedReader().use { it.readText() }
        parse(raw)
    } catch (_: Exception) {
        emptyList()
    }

    fun parse(raw: String): List<SpeakingScenario> {
        val pack = json.decodeFromString(ScenarioPack.serializer(), raw)
        require(pack.schemaVersion <= SUPPORTED_SCHEMA) { "Unsupported scenario pack schema ${pack.schemaVersion}" }
        return pack.scenarios.map { sc ->
            sc.copy(
                shadowingPhrases = sc.shadowingPhrases.map { p ->
                    if (p.ipa.isBlank()) p.copy(ipa = PhonemeDictionary.sentenceToIpa(p.english)) else p
                }
            )
        }
    }
}
