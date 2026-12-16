package com.speakflow.app.data.repository

import android.content.Context
import com.speakflow.app.data.model.AcademyCurriculumIndex
import com.speakflow.app.data.model.AcademyLesson
import com.speakflow.app.data.model.AcademyLessonBundle
import com.speakflow.app.data.model.AcademyLessonSummary
import com.speakflow.app.data.model.AcademyProgressState
import com.speakflow.app.data.model.LessonProgressStatus
import com.speakflow.app.data.model.SpeakingLevelId
import com.speakflow.app.engine.PhonemeDictionary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.util.concurrent.ConcurrentHashMap

/**
 * Local-first repository reading the bundled TOEIC 350-990 Speaking curriculum
 * from bundled JSON files under assets/academy/. Thread-safe, cached in memory, 0 network dependency.
 */
class AcademyRepository(private val context: Context) {

    private val indexMutex = Mutex()
    private val bundleMutex = Mutex()

    @Volatile
    private var cachedIndex: AcademyCurriculumIndex? = null
    private val bundleCache = ConcurrentHashMap<String, AcademyLessonBundle>()

    suspend fun getIndex(): AcademyCurriculumIndex = cachedIndex ?: indexMutex.withLock {
        cachedIndex ?: withContext(Dispatchers.IO) {
            val raw = context.assets.open("academy/curriculum_index.json")
                .bufferedReader()
                .use { it.readText() }
            parseIndex(raw)
        }.also { cachedIndex = it }
    }

    suspend fun getLessonBundle(fileName: String): AcademyLessonBundle =
        bundleCache[fileName] ?: bundleMutex.withLock {
            bundleCache[fileName] ?: withContext(Dispatchers.IO) {
                require(!fileName.contains("..")) { "Invalid lesson file: $fileName" }
                val raw = context.assets.open("academy/$fileName")
                    .bufferedReader()
                    .use { it.readText() }
                parseLessonBundle(raw)
            }.also { bundleCache[fileName] = it }
        }

    suspend fun getLessonById(lessonId: String): AcademyLesson? {
        val summary = getIndex().lessons.firstOrNull { it.id == lessonId } ?: return null
        return getLessonBundle(summary.lessonFile).lessons.firstOrNull { it.id == lessonId }
    }

    suspend fun getLessonsForLevel(level: SpeakingLevelId): List<AcademyLessonSummary> =
        getIndex().lessons.filter { it.levelId == level }.sortedBy { it.orderInLevel }

    companion object {
        const val SUPPORTED_INDEX_SCHEMA = 1
        const val SUPPORTED_BUNDLE_SCHEMA = 1

        private val json = Json { ignoreUnknownKeys = true }

        fun parseIndex(raw: String): AcademyCurriculumIndex {
            val idx = json.decodeFromString(AcademyCurriculumIndex.serializer(), raw)
            require(idx.schemaVersion <= SUPPORTED_INDEX_SCHEMA) {
                "Unsupported academy index schema ${idx.schemaVersion}"
            }
            return idx
        }

        fun parseLessonBundle(raw: String): AcademyLessonBundle {
            val bundle = json.decodeFromString(AcademyLessonBundle.serializer(), raw)
            require(bundle.schemaVersion <= SUPPORTED_BUNDLE_SCHEMA) {
                "Unsupported academy bundle schema ${bundle.schemaVersion}"
            }
            return bundle.copy(lessons = bundle.lessons.map(::fillMissingIpa))
        }

        /** Bài trong gói mở rộng để trống IPA; sinh bằng từ điển offline khi nạp. */
        private fun fillMissingIpa(lesson: AcademyLesson): AcademyLesson = lesson.copy(
            expressions = lesson.expressions.map {
                if (it.ipa.isBlank()) it.copy(ipa = PhonemeDictionary.sentenceToIpa(it.english)) else it
            },
            vocabulary = lesson.vocabulary.map {
                if (it.ipa.isBlank()) it.copy(ipa = PhonemeDictionary.sentenceToIpa(it.phrase)) else it
            }
        )
    }
}
