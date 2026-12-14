package com.speakflow.app.engine

import android.app.ActivityManager
import android.content.Context
import android.util.Log
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import com.google.mediapipe.tasks.genai.llminference.LlmInferenceSession
import com.speakflow.app.data.model.DialogueTurn
import com.speakflow.app.data.model.FreeChatPersona
import com.speakflow.app.data.model.RoleplayMessage
import com.speakflow.app.data.model.SpeakingScenario
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.io.File

private const val LLM_TIMEOUT_MS = 45_000L
private const val LLM_MAX_TOTAL_TOKENS = 1024
private const val LLM_MAX_PROMPT_TOKENS = 620
private const val MIN_AVAIL_RAM_LARGE_BYTES = 1_100L * 1024L * 1024L
private const val MIN_AVAIL_RAM_SMALL_BYTES = 450L * 1024L * 1024L

internal fun isQwenModelFile(fileName: String): Boolean =
    fileName.contains("qwen", ignoreCase = true)

internal fun formatPromptForModel(
    modelFileName: String,
    systemPrompt: String,
    userPrompt: String
): String {
    return if (isQwenModelFile(modelFileName)) {
        buildString {
            append("<|im_start|>system\n")
            append(systemPrompt.trim())
            append("<|im_end|>\n<|im_start|>user\n")
            append(userPrompt.trim())
            append("<|im_end|>\n<|im_start|>assistant\n")
        }
    } else {
        "${systemPrompt.trim()}\n\n${userPrompt.trim()}"
    }
}

internal fun buildCompactHistorySnippet(
    recentHistory: List<RoleplayMessage>,
    partnerName: String,
    maxTurns: Int = 3,
    maxCharsPerTurn: Int = 140
): String {
    return recentHistory
        .takeLast(maxTurns)
        .joinToString("\n") { msg ->
            val role = if (msg.isUser) "Learner" else partnerName
            val cleaned = msg.text.replace(Regex("\\s+"), " ").trim()
            val clipped = if (cleaned.length > maxCharsPerTurn) {
                cleaned.take(maxCharsPerTurn - 3).trimEnd() + "..."
            } else {
                cleaned
            }
            "$role: $clipped"
        }
}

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
    private var loadedModelPath: String? = null
    private var loadedModelName: String = ""

    private val _isLocalLlmReady = MutableStateFlow(false)
    val isLocalLlmReady: StateFlow<Boolean> = _isLocalLlmReady.asStateFlow()

    private val _activeModeLabel = MutableStateFlow("Offline Smart Roleplay (Nhẹ)")
    val activeModeLabel: StateFlow<String> = _activeModeLabel.asStateFlow()

    private val inferenceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val inferenceLock = Mutex()
    /** True while a generation that timed out is still running natively (it cannot be interrupted). */
    @Volatile private var staleGenerationRunning = false

    /**
     * Checks installed LLM packs without eagerly allocating gigabytes of native KV-cache at
     * app startup. Actual MediaPipe model creation happens lazily on the first inference turn
     * under [inferenceLock] with memory-budget checks.
     */
    suspend fun initializeIfAvailable() = withContext(Dispatchers.IO) {
        val modelFile = findDownloadedLlmFile()
        inferenceLock.withLock {
            if (modelFile == null) {
                releaseLocked()
                _isLocalLlmReady.value = false
                _activeModeLabel.value = "Offline Smart Roleplay (Nhẹ)"
                return@withLock
            }
            if (loadedModelPath != null && loadedModelPath != modelFile.absolutePath) {
                releaseLocked()
            }
            _isLocalLlmReady.value = true
            _activeModeLabel.value = if (llmInference != null && loadedModelPath == modelFile.absolutePath) {
                "Local LLM On-Device (${modelFile.nameWithoutExtension})"
            } else {
                "Local LLM (${modelFile.nameWithoutExtension}) — sẵn sàng"
            }
        }
    }

    private fun releaseLocked() {
        try {
            llmInference?.close()
        } catch (_: Throwable) {
        }
        llmInference = null
        loadedModelPath = null
        loadedModelName = ""
    }

    private fun hasSufficientMemoryForModel(modelFile: File): Boolean {
        return try {
            val am = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
                ?: return true
            val memInfo = ActivityManager.MemoryInfo()
            am.getMemoryInfo(memInfo)
            val minRequired = if (modelFile.length() > 900_000_000L) {
                MIN_AVAIL_RAM_LARGE_BYTES
            } else {
                MIN_AVAIL_RAM_SMALL_BYTES
            }
            !memInfo.lowMemory && memInfo.availMem >= minRequired
        } catch (_: Throwable) {
            true
        }
    }

    private fun ensureLlmLoadedLocked(modelFile: File): LlmInference? {
        val existing = llmInference
        if (existing != null && loadedModelPath == modelFile.absolutePath) {
            return existing
        }
        releaseLocked()
        if (!hasSufficientMemoryForModel(modelFile)) {
            _activeModeLabel.value = "Offline Smart Roleplay (RAM trống thấp — đã tạm tắt LLM)"
            Log.w("LocalLlmRoleplayEngine", "Skipping LLM load due to low free RAM for ${modelFile.name}")
            return null
        }
        return try {
            val options = LlmInference.LlmInferenceOptions.builder()
                .setModelPath(modelFile.absolutePath)
                .setMaxTokens(LLM_MAX_TOTAL_TOKENS)
                .setMaxTopK(40)
                .setPreferredBackend(LlmInference.Backend.CPU)
                .build()
            val created = LlmInference.createFromOptions(context, options)
            llmInference = created
            loadedModelPath = modelFile.absolutePath
            loadedModelName = modelFile.name
            _activeModeLabel.value = "Local LLM On-Device (${modelFile.nameWithoutExtension})"
            created
        } catch (t: Throwable) {
            releaseLocked()
            _activeModeLabel.value =
                "Offline Smart Roleplay (Nhẹ) — không nạp được ${modelFile.name}: ${t.message?.take(60) ?: "lỗi RAM/native"}"
            Log.e("LocalLlmRoleplayEngine", "Failed to load ${modelFile.name}", t)
            null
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
        if (_isLocalLlmReady.value) {
            try {
                val (sysPrompt, userPrompt) = buildRoleplayPromptParts(scenario, currentTurn, userUtterance)
                val shortUserPrompt = buildRoleplayPromptParts(
                    scenario = scenario,
                    currentTurn = currentTurn,
                    userUtterance = userUtterance.take(240)
                ).second
                val raw = generateWithTimeout(sysPrompt, userPrompt, shortUserPrompt)
                val parsed = raw?.let { parseLlmResponse(it, currentTurn, nextTurn) }
                if (parsed != null) return@withContext parsed
            } catch (_: Throwable) {
                // Fall back to lightweight offline engine if inference fails
            }
        }
        evaluateWithLightweightEngine(currentTurn, nextTurn, userUtterance, pronunciationScore, attempt)
    }

    /**
     * Runs the blocking MediaPipe call in an isolated [LlmInferenceSession] under [inferenceLock]
     * with token-budget enforcement and a timeout so long multi-turn chats cannot crash KV cache.
     */
    private suspend fun generateWithTimeout(
        systemPrompt: String,
        userPrompt: String,
        fallbackShortUserPrompt: String? = null
    ): String? {
        // A generation that timed out keeps running natively and holds the lock: answer with the
        // fallback now instead of queueing behind it (each queued turn would time out as well).
        if (staleGenerationRunning) return null
        val job = inferenceScope.async {
            inferenceLock.withLock {
                val modelFile = findDownloadedLlmFile() ?: return@withLock null
                val llm = ensureLlmLoadedLocked(modelFile) ?: return@withLock null
                try {
                    var prompt = formatPromptForModel(modelFile.name, systemPrompt, userPrompt)
                    val initialTokens = try {
                        llm.sizeInTokens(prompt)
                    } catch (_: Throwable) {
                        prompt.length / 3
                    }
                    if (initialTokens > LLM_MAX_PROMPT_TOKENS) {
                        val compactedUser = (fallbackShortUserPrompt ?: userPrompt).take(800)
                        prompt = formatPromptForModel(modelFile.name, systemPrompt, compactedUser)
                        val compactedTokens = try {
                            llm.sizeInTokens(prompt)
                        } catch (_: Throwable) {
                            prompt.length / 3
                        }
                        if (compactedTokens > LLM_MAX_PROMPT_TOKENS) {
                            val hardClippedUser = compactedUser.take(400)
                            prompt = formatPromptForModel(modelFile.name, systemPrompt, hardClippedUser)
                        }
                    }

                    val sessionOptions = LlmInferenceSession.LlmInferenceSessionOptions.builder()
                        .setTopK(40)
                        .setTopP(0.9f)
                        .setTemperature(0.7f)
                        .build()
                    LlmInferenceSession.createFromOptions(llm, sessionOptions).use { session ->
                        session.addQueryChunk(prompt)
                        session.generateResponse().orEmpty().trim()
                    }
                } catch (t: Throwable) {
                    Log.e("LocalLlmRoleplayEngine", "LLM inference error, falling back safely", t)
                    if (t is OutOfMemoryError || t.message?.contains("memory", ignoreCase = true) == true) {
                        releaseLocked()
                    }
                    null
                }
            }
        }
        val result = withTimeoutOrNull(LLM_TIMEOUT_MS) { job.await() }
        // stops the job if it is still waiting for the lock; a native call already running finishes on its own
        if (result == null && !job.isCompleted) {
            staleGenerationRunning = true
            job.invokeOnCompletion { staleGenerationRunning = false }
            job.cancel()
        }
        return result
    }

    private fun buildRoleplayPromptParts(
        scenario: SpeakingScenario,
        currentTurn: DialogueTurn,
        userUtterance: String
    ): Pair<String, String> {
        val sysPrompt = """
            You are an English speaking coach playing the role of "${scenario.partnerRole}" in "${scenario.title}".
            Always reply strictly in 3 short lines:
            REPLY: <natural conversational reply in English, 1-2 sentences, keeping the conversation going>
            BETTER: <a more natural native way the learner could have said their sentence>
            TIP_VI: <1 concise Vietnamese tip on naturalness or phrasing>
        """.trimIndent()
        val userPrompt = """
            You just asked: "${currentTurn.aiPrompt}"
            The learner answered: "$userUtterance"
        """.trimIndent()
        return sysPrompt to userPrompt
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
        if (_isLocalLlmReady.value) {
            try {
                val historySnippet = buildCompactHistorySnippet(
                    recentHistory = recentHistory,
                    partnerName = persona.name,
                    maxTurns = 3,
                    maxCharsPerTurn = 140
                )
                val sysPrompt = """
                    You are ${persona.name}, a ${persona.roleEn}.
                    Have a natural, engaging spoken English conversation.
                    Reply strictly in 3 short lines:
                    REPLY: <natural 1-2 sentence conversational response asking a relevant follow-up question>
                    BETTER: <a slightly more natural native phrasing of what the learner said>
                    TIP_VI: <1 short Vietnamese tip on speaking fluency or vocabulary>
                """.trimIndent()
                val userPrompt = """
                    Recent turns:
                    $historySnippet
                    Learner just said: "$userUtterance"
                """.trimIndent()
                val shortUserPrompt = "Learner just said: \"${userUtterance.take(240)}\""
                val raw = generateWithTimeout(sysPrompt, userPrompt, shortUserPrompt).orEmpty()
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
            } catch (_: Throwable) {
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

    fun releaseForMemoryPressure() {
        inferenceScope.launch {
            inferenceLock.withLock {
                releaseLocked()
                if (_isLocalLlmReady.value) {
                    val file = findDownloadedLlmFile()
                    if (file != null) {
                        _activeModeLabel.value = "Local LLM (${file.nameWithoutExtension}) — sẵn sàng"
                    }
                }
            }
        }
    }

    fun release() {
        releaseForMemoryPressure()
    }
}
