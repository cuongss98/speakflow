package com.speakflow.app

import com.speakflow.app.data.repository.CurriculumRepository
import com.speakflow.app.data.repository.sanitizeScenarios
import org.junit.Assert.assertEquals
import org.junit.Test

class BackupImportTest {

    private val base = CurriculumRepository.scenarios.first().copy(id = "custom_a", isCustom = true)

    @Test
    fun dropsScenariosWithoutPhrasesOrTurns() {
        val kept = sanitizeScenarios(
            listOf(
                base,
                base.copy(id = "custom_no_phrases", shadowingPhrases = emptyList()),
                base.copy(id = "custom_no_turns", dialogueTurns = emptyList()),
                base.copy(id = " ")
            )
        )
        assertEquals(listOf("custom_a"), kept.map { it.id })
    }

    @Test
    fun keepsFirstOfDuplicateIdsAndSkipsTakenIds() {
        val builtInId = CurriculumRepository.scenarios.first().id
        val kept = sanitizeScenarios(
            listOf(
                base.copy(title = "first"),
                base.copy(title = "second"),
                base.copy(id = "custom_b"),
                base.copy(id = builtInId),
                base.copy(id = "custom_existing")
            ),
            takenIds = setOf(builtInId, "custom_existing")
        )
        assertEquals(listOf("custom_a", "custom_b"), kept.map { it.id })
        assertEquals("first", kept.first().title)
    }
}
