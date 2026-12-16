package com.speakflow.app

import com.speakflow.app.data.model.AcademyLesson
import com.speakflow.app.data.model.LevelGroup
import com.speakflow.app.data.model.SpeakingScenario
import com.speakflow.app.data.repository.AcademyRepository
import com.speakflow.app.data.repository.ScenarioPackRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** Kiểm tra gói 150 tình huống "Nói nhanh" và 150 bài "Học" mở rộng (id PK_*). */
class ScenarioPackContentTest {

    private val pack: List<SpeakingScenario> by lazy {
        ScenarioPackRepository.parse(File("src/main/assets/scenarios/speaknow_pack.json").readText())
    }

    private val packLessons: List<AcademyLesson> by lazy {
        File("src/main/assets/academy").listFiles { f -> f.name.startsWith("lessons_pack_") }!!
            .flatMap { AcademyRepository.parseLessonBundle(it.readText()).lessons }
    }

    @Test
    fun speakNowPackHas50ScenariosPerGroup() {
        assertEquals(150, pack.size)
        assertEquals("unique ids", pack.size, pack.map { it.id }.toSet().size)
        LevelGroup.entries.forEach { g ->
            assertEquals("50 scenarios in $g", 50, pack.count { it.level.group == g })
        }
        pack.forEach { s ->
            assertEquals("${s.id} phrases", 3, s.shadowingPhrases.size)
            assertEquals("${s.id} turns", 3, s.dialogueTurns.size)
            assertEquals("${s.id} key expressions", 3, s.keyExpressions.size)
            assertTrue("${s.id} ipa generated", s.shadowingPhrases.all { it.ipa.startsWith("/") })
            assertTrue("${s.id} keywords", s.dialogueTurns.all { it.expectedKeywords.isNotEmpty() })
        }
    }

    @Test
    fun learnTabHas50LessonsPerGroupAndDiffersFromSpeakNow() {
        assertEquals(150, packLessons.size)
        LevelGroup.entries.forEach { g ->
            assertEquals("50 lessons in $g", 50, packLessons.count { it.levelId.group == g })
        }
        packLessons.forEach { l ->
            assertTrue("${l.id} ipa generated", l.expressions.all { it.ipa.startsWith("/") } && l.vocabulary.all { it.ipa.startsWith("/") })
            l.listeningExercises.filter { it.options.isNotEmpty() }.forEach {
                assertTrue("${it.id} answer among options", it.expectedAnswer in it.options)
            }
            l.quickReviewExercises.filter { it.options.isNotEmpty() }.forEach {
                assertTrue("${it.id} answer among options", it.expectedAnswer in it.options)
            }
        }
        val speakTitles = pack.map { it.title.lowercase() }.toSet()
        val learnTitles = packLessons.map { it.title.lowercase() }.toSet()
        assertTrue("Học and Nói nhanh titles are disjoint", speakTitles.intersect(learnTitles).isEmpty())
    }
}
