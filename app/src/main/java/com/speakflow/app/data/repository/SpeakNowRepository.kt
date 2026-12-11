package com.speakflow.app.data.repository

import android.content.Context
import android.content.res.AssetFileDescriptor
import com.speakflow.app.data.model.SnBook
import com.speakflow.app.data.model.SnCourse
import com.speakflow.app.data.model.SnLesson
import com.speakflow.app.data.model.SnUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.util.concurrent.ConcurrentHashMap

/**
 * Reads the bundled Speak Now courses from assets/speaknow2/ and assets/speaknow3/. Each JSON
 * (a few hundred KB) is parsed once, off the main thread, and kept in memory. Audio and video
 * stay in the APK and are opened as file descriptors (.ogg/.mp4 assets are stored uncompressed).
 */
class SpeakNowRepository(private val context: Context) {

    private val mutex = Mutex()
    private val cache = ConcurrentHashMap<SnBook, SnCourse>()

    suspend fun course(book: SnBook = SnBook.DEFAULT): SnCourse = cache[book] ?: mutex.withLock {
        cache[book] ?: withContext(Dispatchers.IO) {
            val text = context.assets.open("${book.assetDir}/${book.courseFile}").bufferedReader().use { it.readText() }
            parse(text)
        }.also { cache[book] = it }
    }

    suspend fun unit(book: SnBook, unit: Int): SnUnit? = course(book).units.firstOrNull { it.unit == unit }

    suspend fun lesson(book: SnBook, lesson: Int): SnLesson? =
        course(book).units.asSequence().flatMap { it.lessons }.firstOrNull { it.lesson == lesson }

    /** Opens a media file given by its path in the JSON, e.g. "audio/SN3_SB_CD1_T02.ogg". */
    fun openMedia(book: SnBook, relativePath: String): AssetFileDescriptor {
        require(!relativePath.contains("..")) { "invalid media path: $relativePath" }
        return context.assets.openFd("${book.assetDir}/$relativePath")
    }

    companion object {
        const val SUPPORTED_SCHEMA = 1

        private val json = Json { ignoreUnknownKeys = true }

        fun parse(text: String): SnCourse {
            val course = json.decodeFromString(SnCourse.serializer(), text)
            require(course.schema == SUPPORTED_SCHEMA) {
                "course schema ${course.schema} is not supported (expected $SUPPORTED_SCHEMA)"
            }
            return course
        }
    }
}
