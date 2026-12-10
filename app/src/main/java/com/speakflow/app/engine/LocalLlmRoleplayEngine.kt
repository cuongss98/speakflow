package com.speakflow.app.engine

import android.content.Context
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import com.speakflow.app.data.model.DialogueTurn
import com.speakflow.app.data.model.FreeChatPersona
import com.speakflow.app.data.model.RoleplayMessage
import com.speakflow.app.data.model.SpeakingScenario
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.io.File

private const val LLM_TIMEOUT_MS = 45_000L

/** Reads a `KEY: value` field that may span several lines, up to the next known key. */
internal fun extractField(raw: String, key: String): String? =
    Regex("(?s)$key:\\s*(.+?)(?=\\n\\s*(?:REPLY|BETTER|TIP_VI):|\\z)")
        .find(raw)?.groupValues?.get(1)?.trim()?.takeIf { it.isNotBlank() }

data class RoleplayEvaluation(
    val nextAiReplyEn: String,
    val nextAiReplyVi: String,
    val naturalRewriteEn: String,
    val coachingNoteVi: String,
    val usedLocalLlm: Boolean,
    /** False when the learner's answer was off-topic and the same turn should be retried. */
    val advance: Boolean = true
)

/** Max times the scripted (non-LLM) coach re-asks the same question before moving on. */
internal const val MAX_ROLEPLAY_RETRIES = 1

/** An answer counts as on-topic if it hits an expected keyword or is reasonably developed. */
internal fun isRelevantAnswer(turn: DialogueTurn, utterance: String): Boolean {
    if (turn.expectedKeywords.isEmpty()) return true
    val lower = utterance.lowercase()
    val words = utterance.trim().split(Regex("\\s+")).count { it.isNotBlank() }
    return turn.expectedKeywords.any { lower.contains(it.lowercase()) } || words >= 8
}

/**
 * Smart Hybrid Offline Roleplay & Naturalness Engine:
 * - If user downloaded a Local LLM (.task file in filesDir/models/llm/),
 *   runs MediaPipe LlmInference 100% on-device for free-form roleplay & phrasing upgrades.
 * - Otherwise, uses a zero-latency offline coaching engine with branching dialogues
 *   and natural native rewrites so the app works smoothly on any Android phone (even 3GB RAM).
 */
class LocalLlmRoleplayEngine(private val context: Context) {

    private var llmInference: LlmInference? = null

    private val _isLocalLlmReady = MutableStateFlow(false)
    val isLocalLlmReady: StateFlow<Boolean> = _isLocalLlmReady.asStateFlow()

    private val _activeModeLabel = MutableStateFlow("Offline Smart Roleplay (Nhẹ)")
    val activeModeLabel: StateFlow<String> = _activeModeLabel.asStateFlow()

    suspend fun initializeIfAvailable() = withContext(Dispatchers.IO) {
        val modelFile = findDownloadedLlmFile()
        if (modelFile == null) {
            try {
                llmInference?.close()
            } catch (_: Exception) {
            }
            llmInference = null
            _isLocalLlmReady.value = false
            _activeModeLabel.value = "Offline Smart Roleplay (Nhẹ)"
            return@withContext
        }
        try {
            llmInference?.close()
            val options = LlmInference.LlmInferenceOptions.builder()
                .setModelPath(modelFile.absolutePath)
                .setMaxTokens(256)
                .build()
            llmInference = LlmInference.createFromOptions(context, options)
            _isLocalLlmReady.value = true
            _activeModeLabel.value = "Local LLM On-Device (${modelFile.nameWithoutExtension})"
        } catch (e: Throwable) {
            llmInference = null
            _isLocalLlmReady.value = false
            _activeModeLabel.value =
                "Offline Smart Roleplay (Nhẹ) — không nạp được ${modelFile.name}: ${e.message?.take(80) ?: "lỗi không rõ"}"
        }
    }

    fun findDownloadedLlmFile(): File? {
        val dir = File(context.filesDir, "models/llm")
        if (!dir.exists()) return null
        // If several models are installed, use the most recently added one.
        return dir.listFiles()
            ?.filter {
                it.isFile && (it.name.endsWith(".task") || it.name.endsWith(".bin")) && it.length() > 10_000_000L
            }
            ?.maxByOrNull { it.lastModified() }
    }

    suspend fun respondAndCoach(
        scenario: SpeakingScenario,
        currentTurn: DialogueTurn,
        nextTurn: DialogueTurn?,
        userUtterance: String,
        pronunciationScore: Int,
        attempt: Int = 0
    ): RoleplayEvaluation = withContext(Dispatchers.Default) {
        val llm = llmInference
        if (llm != null && _isLocalLlmReady.value) {
            try {
                val prompt = buildLocalLlmPrompt(scenario, currentTurn, userUtterance)
                val raw = generateWithTimeout(llm, prompt)
                val parsed = raw?.let { parseLlmResponse(it, currentTurn, nextTurn) }
                if (parsed != null) return@withContext parsed
            } catch (_: Exception) {
                // Fall back to lightweight offline engine if inference fails
            }
        }
        evaluateWithLightweightEngine(currentTurn, nextTurn, userUtterance, pronunciationScore, attempt)
    }

    /**
     * Runs the blocking MediaPipe call off the caller's coroutine so a slow model cannot
     * freeze the UI "thinking" state forever. On timeout the caller falls back to the
     * lightweight engine; the stale generation is allowed to finish in the background and
     * [inferenceLock] keeps a new request from overlapping it.
     */
    private suspend fun generateWithTimeout(llm: LlmInference, prompt: String): String? {
        val job = inferenceScope.async {
            inferenceLock.withLock { llm.generateResponse(prompt).orEmpty().trim() }
        }
        return withTimeoutOrNull(LLM_TIMEOUT_MS) { job.await() }
    }

    private val inferenceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val inferenceLock = Mutex()

    private fun buildLocalLlmPrompt(
        scenario: SpeakingScenario,
        currentTurn: DialogueTurn,
        userUtterance: String
    ): String {
        return """
            You are an English speaking coach playing the role of "${scenario.partnerRole}" in "${scenario.title}".
            You just asked: "${currentTurn.aiPrompt}"
            The learner answered: "$userUtterance"

            Reply strictly in 3 short lines:
            REPLY: <natural conversational reply in English, 1-2 sentences, keeping the conversation going>
            BETTER: <a more natural native way the learner could have said their sentence>
            TIP_VI: <1 concise Vietnamese tip on naturalness or phrasing>
        """.trimIndent()
    }

    private fun parseLlmResponse(
        raw: String,
        currentTurn: DialogueTurn,
        nextTurn: DialogueTurn?
    ): RoleplayEvaluation? {
        val reply = extractField(raw, "REPLY")
        val better = extractField(raw, "BETTER")
        val tipVi = extractField(raw, "TIP_VI")
        if (reply.isNullOrBlank()) return null

        return RoleplayEvaluation(
            nextAiReplyEn = reply,
            nextAiReplyVi = nextTurn?.aiPromptVi ?: "AI đã phản hồi theo ngữ cảnh hội thoại của bạn.",
            naturalRewriteEn = better?.takeIf { it.isNotBlank() } ?: currentTurn.suggestedNaturalResponse,
            coachingNoteVi = tipVi?.takeIf { it.isNotBlank() } ?: currentTurn.naturalUpgradeTip,
            usedLocalLlm = true
        )
    }

    private fun evaluateWithLightweightEngine(
        currentTurn: DialogueTurn,
        nextTurn: DialogueTurn?,
        userUtterance: String,
        pronunciationScore: Int,
        attempt: Int = 0
    ): RoleplayEvaluation {
        if (!isRelevantAnswer(currentTurn, userUtterance) && attempt < MAX_ROLEPLAY_RETRIES) {
            // Off-topic or too thin: stay on this turn instead of silently skipping ahead.
            return RoleplayEvaluation(
                nextAiReplyEn = "Sorry, I didn't quite catch that. ${currentTurn.aiPrompt}",
                nextAiReplyVi = "Xin lỗi, mình chưa rõ ý bạn. ${currentTurn.aiPromptVi}",
                naturalRewriteEn = currentTurn.suggestedNaturalResponse,
                coachingNoteVi = "Câu trả lời chưa đúng trọng tâm. Hãy thử trả lời trực tiếp câu hỏi, ví dụ: \"${currentTurn.suggestedNaturalResponse}\"",
                usedLocalLlm = false,
                advance = false
            )
        }
        val lower = userUtterance.lowercase()
        val matchedKeywords = currentTurn.expectedKeywords.count { lower.contains(it.lowercase()) }
        val naturalnessRule = PronunciationAnalyzer.detectNaturalnessTip(userUtterance)
        val wordCount = userUtterance.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.size

        val coachingVi = buildString {
            when {
                wordCount < 4 -> append("Câu trả lời hơi ngắn ($wordCount từ). Hãy mở rộng thêm 1 lý do hoặc chi tiết để nghe tự nhiên hơn. ")
                matchedKeywords >= 1 && pronunciationScore >= 80 -> append("Phản xạ rất tốt và đúng trọng tâm! ")
                matchedKeywords >= 1 -> append("Ý bạn diễn đạt đúng tình huống, chú ý sửa vài âm vị được tô đỏ để nghe mượt hơn. ")
                else -> append("Bạn trả lời khá tự do — hãy thử lồng thêm các từ khóa tự nhiên của tình huống này. ")
            }
            if (naturalnessRule != null) {
                append(naturalnessRule)
            } else {
                append(currentTurn.naturalUpgradeTip)
            }
        }

        val replyEn = nextTurn?.aiPrompt
            ?: "That sounds great! Thanks for chatting with me — you handled that really naturally."
        val replyVi = nextTurn?.aiPromptVi
            ?: "Tuyệt vời! Bạn đã hoàn thành trọn vẹn tình huống hội thoại này một cách tự nhiên."

        return RoleplayEvaluation(
            nextAiReplyEn = replyEn,
            nextAiReplyVi = replyVi,
            naturalRewriteEn = currentTurn.suggestedNaturalResponse,
            coachingNoteVi = coachingVi.trim(),
            usedLocalLlm = false
        )
    }

    /**
     * Unlimited multi-turn free-form voice conversation with any persona
     * (Tech Lead, Global Supplier, Office Manager, Native Friend).
     */
    suspend fun respondFreeChat(
        persona: FreeChatPersona,
        recentHistory: List<RoleplayMessage>,
        userUtterance: String,
        pronunciationScore: Int
    ): RoleplayEvaluation = withContext(Dispatchers.Default) {
        val llm = llmInference
        if (llm != null && _isLocalLlmReady.value) {
            try {
                val historySnippet = recentHistory.takeLast(4).joinToString("\n") {
                    (if (it.isUser) "Learner: " else "${persona.name}: ") + it.text
                }
                val prompt = """
                    You are ${persona.name}, a ${persona.roleEn}.
                    Have a natural, engaging spoken English conversation.
                    Recent turns:
                    $historySnippet
                    Learner just said: "$userUtterance"

                    Reply strictly in 3 short lines:
                    REPLY: <natural 1-2 sentence conversational response asking a relevant follow-up question>
                    BETTER: <a slightly more natural native phrasing of what the learner said>
                    TIP_VI: <1 short Vietnamese tip on speaking fluency or vocabulary>
                """.trimIndent()
                val raw = generateWithTimeout(llm, prompt).orEmpty()
                val reply = extractField(raw, "REPLY")
                val better = extractField(raw, "BETTER")
                val tipVi = extractField(raw, "TIP_VI")
                if (!reply.isNullOrBlank()) {
                    return@withContext RoleplayEvaluation(
                        nextAiReplyEn = reply,
                        nextAiReplyVi = "AI Local LLM đang phản hồi trực tiếp theo ý của bạn.",
                        naturalRewriteEn = better.orEmpty(),
                        coachingNoteVi = tipVi ?: "Phản xạ rất tự nhiên!",
                        usedLocalLlm = true
                    )
                }
            } catch (_: Exception) {
                // Fall back to domain-aware offline partner
            }
        }

        val lower = userUtterance.lowercase()
        val turnCount = recentHistory.count { it.isUser }
        val (replyEn, replyVi, rewriteEn) = when (persona.id) {
            "persona_tech_lead" -> when {
                lower.contains("bug") || lower.contains("error") || lower.contains("issue") || lower.contains("outage") ->
                    Triple(
                        "Gotcha. Have we pinpointed the root cause yet, and do we have a rollback plan if it hits production?",
                        "Hiểu rồi. Mình đã xác định được nguyên nhân gốc chưa và có phương án rollback nếu ảnh hưởng production không?",
                        "We're currently isolating the root cause and preparing a safe rollback just in case."
                    )
                lower.contains("api") || lower.contains("database") || lower.contains("cache") || lower.contains("latency") ->
                    Triple(
                        "Interesting trade-off! How does that hold up under peak traffic, and what metrics are we monitoring?",
                        "Đánh đổi thú vị đấy! Giải pháp đó chịu tải cao điểm ra sao và tụi mình đang theo dõi chỉ số nào?",
                        "Under peak load, adding a caching layer should keep p95 latency well within our SLA."
                    )
                turnCount % 2 == 0 ->
                    Triple(
                        "Makes sense! What's the biggest technical risk or dependency you see before we ship this sprint?",
                        "Hợp lý! Rủi ro kỹ thuật hoặc phụ thuộc lớn nhất bạn thấy trước khi release sprint này là gì?",
                        "The main dependency right now is finalizing the API schema with the backend team."
                    )
                else ->
                    Triple(
                        "Solid approach. If we had to cut scope by twenty percent to hit Friday's release, what would you keep?",
                        "Hướng làm chắc chắn đấy. Nếu phải cắt giảm 20% phạm vi để kịp bản release thứ Sáu, bạn sẽ giữ lại phần nào?",
                        "I'd keep the core workflow intact and move the secondary optimizations to next sprint."
                    )
            }

            "persona_supplier_rep" -> when {
                lower.contains("price") || lower.contains("cost") || lower.contains("discount") || lower.contains("quote") ->
                    Triple(
                        "Our raw material costs went up this quarter, so our margins are tight. What quarterly volume can you commit to if we sharpen our pricing?",
                        "Chi phí nguyên liệu quý này tăng nên biên lợi nhuận rất mỏng. Bên bạn cam kết sản lượng mỗi quý bao nhiêu nếu chúng tôi giảm giá thêm?",
                        "If we commit to a higher quarterly volume, could you sharpen the unit price by five percent?"
                    )
                lower.contains("delay") || lower.contains("late") || lower.contains("freight") || lower.contains("shipment") ->
                    Triple(
                        "I hear your concern on the production schedule. Would a partial air-freight shipment by Friday help bridge your inventory gap?",
                        "Tôi hiểu lo ngại của bạn về lịch sản xuất. Giao trước một phần bằng đường bay trước thứ Năm/Sáu có giúp lấp khoảng trống tồn kho không?",
                        "A partial air shipment at your cost would keep our line running while the rest arrives by sea."
                    )
                lower.contains("terms") || lower.contains("payment") || lower.contains("net") || lower.contains("fob") || lower.contains("ddp") ->
                    Triple(
                        "We normally quote FOB with Net 30 terms, though for a twelve-month contract we could review Net 60. What's your target landed cost?",
                        "Thường chúng tôi báo FOB và Net 30, nhưng nếu ký hợp đồng 12 tháng có thể xem xét Net 60. Tổng chi phí về kho mục tiêu của bạn là bao nhiêu?",
                        "If we sign an annual agreement, moving to Net 60 and DDP terms would work well for our budget."
                    )
                else ->
                    Triple(
                        "Understood! Besides unit price, what matters most to your procurement team right now—shorter lead time, lower MOQ, or stricter quality guarantees?",
                        "Đã hiểu! Ngoài đơn giá, điều gì quan trọng nhất với đội thu mua bên bạn lúc này—lead time ngắn hơn, MOQ thấp hơn hay cam kết chất lượng chặt hơn?",
                        "Right now our top priorities are reliable lead times and zero quality discrepancies."
                    )
            }

            "persona_office_manager" -> when {
                turnCount % 2 == 0 ->
                    Triple(
                        "Thanks for the clear update! Is there any risk to our Thursday milestone, or anything I can help unblock for you?",
                        "Cảm ơn cập nhật rõ ràng nhé! Có rủi ro nào cho mốc thứ Năm không, hay có việc gì mình giúp tháo gỡ được không?",
                        "We're still on track for Thursday, though getting design sign-off today would really help."
                    )
                else ->
                    Triple(
                        "Good point. How should we communicate this update to stakeholders so everyone stays aligned?",
                        "Ý hay đấy. Tụi mình nên truyền đạt cập nhật này tới các bên liên quan thế nào để mọi người cùng thống nhất?",
                        "I'll send a concise summary email right after this call with clear owners and timelines."
                    )
            }

            else -> when {
                turnCount % 2 == 0 ->
                    Triple(
                        "Oh nice! Tell me more about that — what's been the highlight of your week so far?",
                        "Ồ hay quá! Kể thêm đi — điểm sáng nhất trong tuần này của bạn tới giờ là gì?",
                        "Honestly, the highlight of my week was finally catching up with some old friends."
                    )
                else ->
                    Triple(
                        "Totally get that! Do you have any plans to unwind or try somewhere new this weekend?",
                        "Hiểu quá luôn! Cuối tuần này bạn có dự định thư giãn hay đi thử chỗ nào mới không?",
                        "I'm thinking of keeping it chill and grabbing coffee at a new place downtown."
                    )
            }
        }

        val ruleTip = PronunciationAnalyzer.detectNaturalnessTip(userUtterance)
        val wordCount = userUtterance.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.size
        val coachingVi = buildString {
            append(
                when {
                    wordCount < 5 -> "Câu trả lời hơi ngắn ($wordCount từ), hãy thử thêm 1 lý do hoặc ví dụ cụ thể. "
                    pronunciationScore >= 82 -> "Phản xạ trôi chảy và rõ ràng! "
                    else -> "Ý diễn đạt tự nhiên — hãy chú ý phát âm rõ âm cuối để nghe sắc nét hơn. "
                }
            )
            if (ruleTip != null) append(ruleTip)
            else append("Gợi ý: Bạn có thể nâng cấp câu vừa rồi theo mẫu bản xứ bên trên.")
        }

        RoleplayEvaluation(
            nextAiReplyEn = replyEn,
            nextAiReplyVi = replyVi,
            naturalRewriteEn = rewriteEn,
            coachingNoteVi = coachingVi.trim(),
            usedLocalLlm = false
        )
    }

    fun release() {
        try {
            llmInference?.close()
        } catch (_: Exception) {
        }
        llmInference = null
    }
}
