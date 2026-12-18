package com.speakflow.app

import com.speakflow.app.data.model.SnActivity
import com.speakflow.app.data.model.SnBook
import com.speakflow.app.data.model.SnCourse
import com.speakflow.app.data.repository.SpeakNowRepository
import com.speakflow.app.ui.screens.formatDuration
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** Checks the bundled course content in assets/ (unit tests run with the app module as working dir). */
class SpeakNowContentTest {

    private fun assetDir(book: SnBook) = File("src/main/assets/${book.assetDir}")

    private val courses: Map<SnBook, SnCourse> by lazy {
        SnBook.entries.associateWith { book ->
            SpeakNowRepository.parse(File(assetDir(book), book.courseFile).readText())
        }
    }

    /** Number of audio tracks in each course (CD intro tracks excluded). */
    private val expectedTracks = mapOf(
        SnBook.SPEAK_NOW_2 to 84, SnBook.SPEAK_NOW_3 to 88, SnBook.SPEAKING_NATURALLY to 47,
        SnBook.WORKPLACE_1 to 64, SnBook.WORKPLACE_2 to 85,
        SnBook.FACE2FACE_ELEMENTARY to 54, SnBook.FACE2FACE_INTERMEDIATE to 29, SnBook.FACE2FACE_UPPER to 27,
        SnBook.ALL_CLEAR_1 to 18, SnBook.ALL_CLEAR_2 to 16, SnBook.ALL_CLEAR_3 to 20
    )

    /** The Speak Now books: 8 units of 4 lessons, a video per unit, conversation variants. */
    private val speakNow = listOf(SnBook.SPEAK_NOW_2, SnBook.SPEAK_NOW_3)
    private fun speakNowCourses() = courses.filterKeys { it in speakNow }

    @Test
    fun everyBookIsBundled() {
        SnBook.entries.forEach { book ->
            assertEquals(book.title, courses.getValue(book).title)
            assertTrue("$book has an expected track count", expectedTracks.containsKey(book))
        }
    }

    @Test
    fun speakNowHasEightUnitsOfFourLessons() {
        speakNowCourses().forEach { (book, course) ->
            assertEquals("$book units", 8, course.units.size)
            course.units.forEach { unit ->
                assertEquals("$book unit ${unit.unit}", 4, unit.lessons.size)
                assertFalse("$book unit ${unit.unit} topic", unit.topic.isNullOrBlank())
                unit.lessons.forEach { assertFalse("$book lesson ${it.lesson} title", it.title.isNullOrBlank()) }
            }
            assertEquals("$book lessons", (1..32).toList(), course.units.flatMap { it.lessons }.map { it.lesson })
        }
    }

    @Test
    fun everyTrackHasAudioAndContent() {
        courses.forEach { (book, course) ->
            val tracks = course.units.flatMap { it.lessons }.flatMap { it.tracks }
            assertEquals("$book tracks", expectedTracks.getValue(book), tracks.size)
            assertEquals("$book track ids unique", tracks.size, tracks.map { it.id }.toSet().size)
            tracks.forEach { t ->
                assertTrue("$book ${t.id} audio ${t.audio}", File(assetDir(book), t.audio).isFile)
                assertTrue("$book ${t.id} duration", (t.durationMs ?: 0) > 0)
                assertTrue("$book ${t.id} activity ${t.activity}", t.activityType != SnActivity.OTHER)
                when (t.activityType) {
                    SnActivity.PRONUNCIATION, SnActivity.PHRASES ->
                        assertTrue("$book ${t.id} items", t.groups.sumOf { it.items.size } > 0)
                    else -> assertTrue("$book ${t.id} turns", t.turns.isNotEmpty())
                }
            }
        }
    }

    @Test
    fun everySpeakNowUnitHasItsVideo() {
        speakNowCourses().forEach { (book, course) ->
            course.units.forEach { unit ->
                val video = unit.video ?: error("$book unit ${unit.unit} has no video")
                assertTrue("$book unit ${unit.unit} ${video.file}", File(assetDir(book), video.file).isFile)
                assertTrue("$book unit ${unit.unit} video duration", (video.durationMs ?: 0) > 0)
            }
        }
    }

    @Test
    fun speakNow2VideosHaveClozeAnswers() {
        courses.getValue(SnBook.SPEAK_NOW_2).units.forEach { unit ->
            assertTrue("unit ${unit.unit} cloze answers", unit.video!!.clozeAnswers.isNotEmpty())
        }
    }

    @Test
    fun speakNow3UnitsHaveVideoScriptAndGrammar() {
        courses.getValue(SnBook.SPEAK_NOW_3).units.forEach { unit ->
            assertTrue("unit ${unit.unit} video script", unit.video!!.script.size >= 10)
            assertTrue("unit ${unit.unit} grammar", unit.grammar.isNotEmpty())
            unit.grammar.forEach { assertTrue("unit ${unit.unit} ${it.id}", it.text.isNotBlank()) }
        }
    }

    @Test
    fun conversationVariantsCarryExtraSentences() {
        speakNowCourses().forEach { (book, course) ->
            val variants = course.units.flatMap { it.lessons }.flatMap { it.tracks }.filter { it.variantOf != null }
            assertTrue("$book variants", variants.isNotEmpty())
            variants.forEach { assertTrue("$book ${it.id} extra sentences", it.extraSentences.isNotEmpty()) }
        }
    }

    @Test
    fun speakingNaturallyHasElevenUnitsOfOneLesson() {
        val course = courses.getValue(SnBook.SPEAKING_NATURALLY)
        assertEquals((1..11).toList(), course.units.map { it.unit })
        course.units.forEach { unit ->
            assertEquals("unit ${unit.unit} lessons", listOf(unit.unit), unit.lessons.map { it.lesson })
            assertFalse("unit ${unit.unit} topic", unit.topic.isNullOrBlank())
            assertEquals("unit ${unit.unit} has no video", null, unit.video)
            val tracks = unit.lessons.single().tracks
            assertTrue("unit ${unit.unit} dialogues", tracks.count { it.activityType == SnActivity.CONVERSATION } >= 2)
            assertTrue("unit ${unit.unit} phrases", tracks.any { it.activityType == SnActivity.PHRASES })
            tracks.filter { it.activityType == SnActivity.CONVERSATION }.forEach { t ->
                assertTrue("${t.id} speakers", t.speakers.size >= 2)
                t.turns.forEach { assertTrue("${t.id} empty turn", it.text.isNotBlank()) }
            }
            // reading, discussion and practice texts, each with its own title
            assertTrue("unit ${unit.unit} texts", unit.grammar.size >= 3)
            unit.grammar.forEach {
                assertFalse("unit ${unit.unit} ${it.id} title", it.title.isNullOrBlank())
                assertTrue("unit ${unit.unit} ${it.id} text", it.text.isNotBlank())
            }
        }
    }

    @Test
    fun workplaceHasTwentyFourUnitsOfOneLesson() {
        listOf(SnBook.WORKPLACE_1, SnBook.WORKPLACE_2).forEach { book ->
            val course = courses.getValue(book)
            assertEquals("$book units", (1..24).toList(), course.units.map { it.unit })
            course.units.forEach { unit ->
                assertEquals("$book unit ${unit.unit} lessons", listOf(unit.unit), unit.lessons.map { it.lesson })
                assertFalse("$book unit ${unit.unit} topic", unit.topic.isNullOrBlank())
                // goals, tips and key phrases of the unit, each with its own title
                assertTrue("$book unit ${unit.unit} texts", unit.grammar.size >= 3)
                unit.grammar.forEach {
                    assertFalse("$book unit ${unit.unit} ${it.id} title", it.title.isNullOrBlank())
                    assertTrue("$book unit ${unit.unit} ${it.id} text", it.text.isNotBlank())
                }
                unit.lessons.single().tracks.forEach { t -> t.turns.forEach { assertTrue("$book ${t.id} empty turn", it.text.isNotBlank()) } }
            }
            // the 12 face-to-face units open with the conversation cut from the DVD (V01..V24)
            val video = course.units.flatMap { it.lessons }.flatMap { it.tracks }.filter { it.id.startsWith("V") }
            assertEquals("$book video conversations", 12, video.size)
            video.forEach { assertEquals("$book ${it.id}", SnActivity.CONVERSATION, it.activityType) }
        }
    }

    @Test
    fun face2faceHasOneLessonPerUnitOfConversationsAndDrills() {
        listOf(SnBook.FACE2FACE_ELEMENTARY, SnBook.FACE2FACE_INTERMEDIATE, SnBook.FACE2FACE_UPPER).forEach { book ->
            val course = courses.getValue(book)
            assertTrue("$book units", course.units.size >= 10)
            course.units.forEach { unit ->
                assertTrue("$book unit ${unit.unit}", unit.unit in 1..12)
                assertEquals("$book unit ${unit.unit} lessons", listOf(unit.unit), unit.lessons.map { it.lesson })
                assertFalse("$book unit ${unit.unit} topic", unit.topic.isNullOrBlank())
                assertFalse("$book unit ${unit.unit} title", unit.lessons.single().title.isNullOrBlank())
                unit.lessons.single().tracks.forEach { t ->
                    // only conversations and pronunciation drills are kept (listening texts are left out)
                    assertTrue("$book ${t.id} ${t.activity}", t.activityType in setOf(SnActivity.CONVERSATION, SnActivity.PRONUNCIATION))
                    assertEquals("$book ${t.id} unit", unit.unit, t.unit)
                    assertEquals("$book ${t.id} audio name", "audio/R${t.unit}_${t.id.substringAfter('.')}.ogg", t.audio)
                    t.turns.forEach { assertTrue("$book ${t.id} empty turn", it.text.isNotBlank()) }
                    if (t.activityType == SnActivity.CONVERSATION) assertTrue("$book ${t.id} speakers", t.speakers.size >= 2)
                }
            }
        }
    }

    @Test
    fun allClearHasEightUnitsOfOneLessonWithListeningTracks() {
        listOf(SnBook.ALL_CLEAR_1, SnBook.ALL_CLEAR_2, SnBook.ALL_CLEAR_3).forEach { book ->
            val course = courses.getValue(book)
            assertEquals("$book units", 8, course.units.size)
            course.units.forEach { unit ->
                assertEquals("$book unit ${unit.unit} lessons", listOf(unit.unit), unit.lessons.map { it.lesson })
                assertFalse("$book unit ${unit.unit} topic", unit.topic.isNullOrBlank())
                unit.lessons.single().tracks.forEach { t ->
                    assertTrue("$book ${t.id} ${t.activity}", t.activityType in setOf(SnActivity.CONVERSATION, SnActivity.LISTENING))
                    assertEquals("$book ${t.id} unit", unit.unit, t.unit)
                    assertEquals("$book ${t.id} audio name", "audio/L${t.unit}_${t.id.substringAfter('.')}.ogg", t.audio)
                    t.turns.forEach { assertTrue("$book ${t.id} empty turn", it.text.isNotBlank()) }
                    if (t.activityType == SnActivity.CONVERSATION) assertTrue("$book ${t.id} speakers", t.speakers.size >= 2)
                }
            }
        }
    }

    @Test
    fun bookIdsRoundTrip() {
        SnBook.entries.forEach { assertEquals(it, SnBook.fromId(it.id)) }
        assertEquals(SnBook.DEFAULT, SnBook.fromId("unknown"))
        assertEquals(SnBook.DEFAULT, SnBook.fromId(null))
    }

    @Test
    fun rejectsUnknownSchema() {
        assertThrows(IllegalArgumentException::class.java) {
            SpeakNowRepository.parse("""{"schema":2,"title":"x","units":[]}""")
        }
    }

    @Test
    fun formatsDurations() {
        assertEquals("--:--", formatDuration(null))
        assertEquals("0:05", formatDuration(4_600))
        assertEquals("2:37", formatDuration(157_338))
    }
}
