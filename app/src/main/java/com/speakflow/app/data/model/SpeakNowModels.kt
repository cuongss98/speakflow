package com.speakflow.app.data.model

import kotlinx.serialization.Serializable

/** A bundled course: its content is in assets/<assetDir>/<courseFile>, with audio/ and video/ beside it. */
enum class SnBook(val id: String, val title: String, val assetDir: String, val courseFile: String) {
    SPEAK_NOW_2("sn2", "Speak Now 2", "speaknow2", "speaknow2.json"),
    SPEAK_NOW_3("sn3", "Speak Now 3", "speaknow3", "speaknow3.json"),
    SPEAKING_NATURALLY("snat", "Speaking Naturally", "speakingnaturally", "speakingnaturally.json"),
    WORKPLACE_1("cwe1", "Workplace English 1", "workplace1", "workplace1.json"),
    WORKPLACE_2("cwe2", "Workplace English 2", "workplace2", "workplace2.json"),
    FACE2FACE_ELEMENTARY("f2fe", "face2face Elementary", "f2felem", "f2felem.json"),
    FACE2FACE_INTERMEDIATE("f2fi", "face2face Intermediate", "f2fint", "f2fint.json"),
    FACE2FACE_UPPER("f2fu", "face2face Upper-Intermediate", "f2fupper", "f2fupper.json"),
    ALL_CLEAR_1("ac1", "All Clear 1", "allclear1", "allclear1.json"),
    ALL_CLEAR_2("ac2", "All Clear 2", "allclear2", "allclear2.json"),
    ALL_CLEAR_3("ac3", "All Clear 3", "allclear3", "allclear3.json");

    companion object {
        val DEFAULT = SPEAK_NOW_2
        fun fromId(id: String?): SnBook = entries.firstOrNull { it.id == id } ?: DEFAULT
    }
}

/**
 * Lesson content built by tools/speaknow2|speaknow3|speakingnaturally|workplace/build-content.mjs and
 * shipped in assets/<assetDir>/<courseFile>. Field names match that JSON. Speaking Naturally has one
 * lesson per unit, no video, and "phrases" tracks (tables of phrases with their answers) in place of
 * pronunciation drills. Workplace English 1 and 2 are laid out the same way (24 units of one lesson);
 * the conversation of their video units is audio cut from the DVD, and their email units have texts only.
 * The face2face books (tools/face2face) keep only conversations and pronunciation drills: units of up to
 * four lessons A–D, lessons numbered (unit − 1) × 4 + 1..4, with lessons that have neither left out.
 */
@Serializable
data class SnCourse(
    val schema: Int,
    val title: String,
    val units: List<SnUnit>
)

@Serializable
data class SnUnit(
    val unit: Int,
    val topic: String? = null,
    val video: SnVideo? = null,
    val grammar: List<SnTextDoc> = emptyList(),
    val lessons: List<SnLesson> = emptyList()
)

@Serializable
data class SnVideo(
    val file: String,
    val durationMs: Long? = null,
    val clozeText: String? = null,
    val clozeAnswers: List<SnClozeAnswer> = emptyList(),
    /** Transcript of the video (Speak Now 3 has the video scripts). */
    val script: List<SnLine> = emptyList()
)

@Serializable
data class SnClozeAnswer(val n: Int, val answer: String)

@Serializable
data class SnTextDoc(
    val id: String,
    val text: String,
    /** Display title; without it the screen names the document from its id (grammar worksheets). */
    val title: String? = null
)

@Serializable
data class SnLesson(
    val lesson: Int,
    val title: String? = null,
    val tracks: List<SnTrack> = emptyList(),
    val vocabulary: SnVocabulary? = null,
    val readingWriting: SnWorksheet? = null
)

@Serializable
data class SnVocabulary(
    val text: String,
    val drills: List<SnLine> = emptyList(),
    val answers: String? = null
)

@Serializable
data class SnWorksheet(val text: String, val answers: String? = null)

@Serializable
data class SnTrack(
    val id: String,
    val cd: Int,
    val track: Int,
    val unit: Int,
    val lesson: Int,
    val page: Int,
    val activity: String,
    val part: String? = null,
    val instruction: String? = null,
    val audio: String,
    val durationMs: Long? = null,
    val turns: List<SnLine> = emptyList(),
    val speakers: List<String> = emptyList(),
    val groups: List<SnPronunciationGroup> = emptyList(),
    val variantOf: String? = null,
    val extraSentences: List<SnLine> = emptyList()
) {
    val activityType: SnActivity get() = SnActivity.from(activity)
}

/** A spoken line: a dialogue turn, a drill sentence or an extra sentence. */
@Serializable
data class SnLine(
    val speaker: String? = null,
    val text: String,
    val item: Int? = null
)

@Serializable
data class SnPronunciationGroup(
    val heading: String? = null,
    val items: List<String> = emptyList()
)

enum class SnActivity(val labelVi: String) {
    CONVERSATION("Hội thoại"),
    PRONUNCIATION("Phát âm"),
    LISTENING("Nghe hiểu"),
    PHRASES("Cụm câu"),
    OTHER("Khác");

    companion object {
        fun from(raw: String): SnActivity = when (raw.lowercase()) {
            "conversation" -> CONVERSATION
            "pronunciation" -> PRONUNCIATION
            "listening" -> LISTENING
            "phrases" -> PHRASES
            else -> OTHER
        }
    }
}
