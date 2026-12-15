package com.speakflow.app.ui.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.speakflow.app.SpeakFlowApp
import com.speakflow.app.data.model.FreeChatPersona
import com.speakflow.app.data.model.PracticeMode
import com.speakflow.app.data.model.PronunciationReport
import com.speakflow.app.data.model.RoleplayMessage
import com.speakflow.app.data.model.ScenarioCategory
import com.speakflow.app.data.model.SpeakingScenario
import com.speakflow.app.data.model.UserProgress
import com.speakflow.app.data.model.WordAssessmentStatus
import com.speakflow.app.data.repository.CurriculumRepository
import com.speakflow.app.data.repository.DeviceHardwareInfo
import com.speakflow.app.engine.EnglishAccent
import com.speakflow.app.engine.MIC_START_FAILED_MESSAGE
import com.speakflow.app.engine.PhonemeDictionary
import com.speakflow.app.engine.PronunciationAnalyzer
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class PracticeUiState(
    val scenario: SpeakingScenario = CurriculumRepository.scenarios.first(),
    val mode: PracticeMode = PracticeMode.SHADOWING,
    val phraseIndex: Int = 0,
    val lastReport: PronunciationReport? = null,
    val roleplayMessages: List<RoleplayMessage> = emptyList(),
    val roleplayTurnIndex: Int = 0,
    val roleplayRetryCount: Int = 0,
    val roleplayFinished: Boolean = false,
    val showRoleplayHint: Boolean = true,
    val isAiThinking: Boolean = false,
    val freeTalkRemainingSec: Int = 60,
    val isFreeTalkRunning: Boolean = false,
    val freeTalkReport: PronunciationReport? = null,
    val selectedCategoryFilter: ScenarioCategory? = null,
    val isRecordingSelfCompare: Boolean = false,
    // Unlimited Free-Form Chat state
    val selectedPersona: FreeChatPersona = CurriculumRepository.freeChatPersonas.first(),
    val freeChatMessages: List<RoleplayMessage> = listOf(
        RoleplayMessage(
            id = "init_free_chat",
            isUser = false,
            text = CurriculumRepository.freeChatPersonas.first().openingEn,
            translationVi = CurriculumRepository.freeChatPersonas.first().openingVi
        )
    ),
    val isFreeChatThinking: Boolean = false,
    // Focused single-word drill in IPA bank
    val activeDrillWord: String? = null,
    val drillReport: PronunciationReport? = null,
    // Backup status
    val backupMessage: String? = null
)

class SpeakFlowViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as SpeakFlowApp
    val speechEngine = app.speechEngine
    val ttsEngine = app.ttsEngine
    val roleplayEngine = app.roleplayEngine
    private val progressRepo = app.progressRepository
    private val customScenarioRepo = app.customScenarioRepository
    private val modelRepo = app.modelManagerRepository
    private val updateManager = app.appUpdateManager

    val appUpdateState = updateManager.state
    val freeChatPersonas: List<FreeChatPersona> = CurriculumRepository.freeChatPersonas
    val modelPacks = modelRepo.packs
    val hardwareInfo: DeviceHardwareInfo = modelRepo.getDeviceHardwareInfo()

    val allScenarios: StateFlow<List<SpeakingScenario>> = customScenarioRepo.customScenariosFlow
        .map { customList -> customList + CurriculumRepository.scenarios }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = CurriculumRepository.scenarios
        )

    val userProgress: StateFlow<UserProgress> = progressRepo.progressFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UserProgress()
    )

    private val _uiState = MutableStateFlow(PracticeUiState())
    val uiState: StateFlow<PracticeUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            roleplayEngine.initializeIfAvailable()
        }
    }

    fun setCategoryFilter(category: ScenarioCategory?) {
        _uiState.update { it.copy(selectedCategoryFilter = category) }
    }

    fun createCustomScenario(
        title: String,
        category: ScenarioCategory,
        partnerRole: String,
        contextVi: String,
        rawSentencesText: String,
        onCreated: (SpeakingScenario) -> Unit
    ) {
        val lines = rawSentencesText
            .split("\n")
            .map { it.trim() }
            .filter { it.isNotBlank() }
        viewModelScope.launch {
            val created = customScenarioRepo.addCustomScenario(
                title = title,
                category = category,
                partnerRole = partnerRole,
                contextVi = contextVi,
                englishSentences = lines
            )
            onCreated(created)
        }
    }

    fun deleteCustomScenario(scenarioId: String) {
        viewModelScope.launch {
            customScenarioRepo.deleteCustomScenario(scenarioId)
        }
    }

    fun openScenario(scenarioId: String, initialMode: PracticeMode = PracticeMode.SHADOWING) {
        val scenario = allScenarios.value.find { it.id == scenarioId }
            ?: CurriculumRepository.findById(scenarioId)
            ?: return
        stopFreeTalkTimer()
        stopSelfVoiceIfRecording()
        speechEngine.stopListening()
        ttsEngine.stop()

        val firstTurn = scenario.dialogueTurns.firstOrNull()
        val initialMessages = if (firstTurn != null) {
            listOf(
                RoleplayMessage(
                    id = UUID.randomUUID().toString(),
                    isUser = false,
                    text = firstTurn.aiPrompt,
                    translationVi = firstTurn.aiPromptVi
                )
            )
        } else {
            emptyList()
        }

        _uiState.update {
            it.copy(
                scenario = scenario,
                mode = initialMode,
                phraseIndex = 0,
                lastReport = null,
                roleplayMessages = initialMessages,
                roleplayTurnIndex = 0,
                roleplayRetryCount = 0,
                roleplayFinished = false,
                showRoleplayHint = true,
                isAiThinking = false,
                freeTalkRemainingSec = 60,
                isFreeTalkRunning = false,
                freeTalkReport = null
            )
        }

        if (initialMode == PracticeMode.ROLEPLAY && firstTurn != null) {
            ttsEngine.speak(firstTurn.aiPrompt)
        }
    }

    fun switchMode(mode: PracticeMode) {
        stopFreeTalkTimer()
        stopSelfVoiceIfRecording()
        speechEngine.stopListening()
        ttsEngine.stop()
        _uiState.update { it.copy(mode = mode) }
        if (mode == PracticeMode.ROLEPLAY) {
            val latestAi = _uiState.value.roleplayMessages.lastOrNull { !it.isUser }
            if (latestAi != null) ttsEngine.speak(latestAi.text)
        }
    }

    fun selectPhrase(index: Int) {
        val phrases = _uiState.value.scenario.shadowingPhrases
        if (index in phrases.indices) {
            _uiState.update { it.copy(phraseIndex = index, lastReport = null) }
        }
    }

    fun nextPhrase() {
        val state = _uiState.value
        val count = state.scenario.shadowingPhrases.size
        if (count == 0) return
        val nextIdx = (state.phraseIndex + 1) % count
        selectPhrase(nextIdx)
    }

    fun toggleShadowingRecording() {
        stopSelfVoiceIfRecording()
        if (speechEngine.isListening.value) {
            speechEngine.stopListening()
            return
        }
        ttsEngine.stop()
        val phrase = _uiState.value.scenario.shadowingPhrases.getOrNull(_uiState.value.phraseIndex) ?: return
        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            val report = PronunciationAnalyzer.analyzeShadowing(
                targetText = phrase.english,
                spokenText = result.transcript,
                durationMs = result.durationMs,
                hesitationPercent = result.hesitationPercent
            )
            _uiState.update { it.copy(lastReport = report) }
            viewModelScope.launch {
                progressRepo.recordPracticeReport(report)
            }
        }
    }

    /**
     * Dedicated PCM recorder so the user can record their own voice and play it back
     * side-by-side with the native voice without conflicting with SpeechRecognizer mic lock.
     */
    fun toggleSelfVoiceCompareRecord() {
        if (speechEngine.isListening.value) speechEngine.stopListening()
        ttsEngine.stop()
        if (_uiState.value.isRecordingSelfCompare) {
            speechEngine.audioRecorder.stopRecording()
            _uiState.update { it.copy(isRecordingSelfCompare = false) }
        } else if (speechEngine.audioRecorder.startRecording()) {
            _uiState.update { it.copy(isRecordingSelfCompare = true) }
        } else {
            speechEngine.reportError(MIC_START_FAILED_MESSAGE)
        }
    }

    fun playSelfVoiceRecording() {
        ttsEngine.stop()
        if (speechEngine.audioRecorder.isPlayingBack.value) {
            speechEngine.audioRecorder.stopPlayback()
        } else {
            speechEngine.audioRecorder.playLastRecording()
        }
    }

    private fun stopSelfVoiceIfRecording() {
        if (_uiState.value.isRecordingSelfCompare) {
            speechEngine.audioRecorder.stopRecording()
            _uiState.update { it.copy(isRecordingSelfCompare = false) }
        }
    }

    fun toggleRoleplayRecording() {
        if (_uiState.value.roleplayFinished || _uiState.value.isAiThinking) return
        stopSelfVoiceIfRecording()
        if (speechEngine.isListening.value) {
            speechEngine.stopListening()
            return
        }
        ttsEngine.stop()
        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            if (result.transcript.isBlank()) return@startListening
            handleRoleplayUserSpeech(result.transcript, result.durationMs, result.hesitationPercent)
        }
    }

    private fun handleRoleplayUserSpeech(
        transcript: String,
        durationMs: Long,
        hesitationPercent: Int
    ) {
        val state = _uiState.value
        val turns = state.scenario.dialogueTurns
        val currentTurn = turns.getOrNull(state.roleplayTurnIndex) ?: turns.lastOrNull() ?: return
        val nextTurn = turns.getOrNull(state.roleplayTurnIndex + 1)

        val report = PronunciationAnalyzer.analyzeShadowing(
            targetText = currentTurn.suggestedNaturalResponse,
            spokenText = transcript,
            durationMs = durationMs,
            hesitationPercent = hesitationPercent
        )

        val userMsgId = UUID.randomUUID().toString()
        val userMsg = RoleplayMessage(
            id = userMsgId,
            isUser = true,
            text = transcript,
            pronunciationScore = report.overallScore,
            mispronouncedWords = report.wordFeedbacks.filter {
                it.status == WordAssessmentStatus.MISPRONOUNCED
            }
        )

        _uiState.update {
            it.copy(
                roleplayMessages = it.roleplayMessages + userMsg,
                isAiThinking = true
            )
        }

        viewModelScope.launch {
            progressRepo.recordPracticeReport(report)
            val evaluation = roleplayEngine.respondAndCoach(
                scenario = state.scenario,
                currentTurn = currentTurn,
                nextTurn = nextTurn,
                userUtterance = transcript,
                pronunciationScore = report.overallScore,
                attempt = state.roleplayRetryCount
            )

            _uiState.update { s ->
                val updatedMsgs = s.roleplayMessages.map { msg ->
                    if (msg.id == userMsgId) {
                        msg.copy(
                            naturalRewrite = evaluation.naturalRewriteEn,
                            coachingNoteVi = evaluation.coachingNoteVi
                        )
                    } else msg
                } + RoleplayMessage(
                    id = UUID.randomUUID().toString(),
                    isUser = false,
                    text = evaluation.nextAiReplyEn,
                    translationVi = evaluation.nextAiReplyVi
                )

                s.copy(
                    roleplayMessages = updatedMsgs,
                    roleplayTurnIndex = if (evaluation.advance) {
                        (s.roleplayTurnIndex + 1).coerceAtMost(turns.lastIndex)
                    } else {
                        s.roleplayTurnIndex
                    },
                    roleplayRetryCount = if (evaluation.advance) 0 else s.roleplayRetryCount + 1,
                    // Finished once the learner has answered the last scripted turn.
                    roleplayFinished = evaluation.advance && nextTurn == null,
                    isAiThinking = false
                )
            }
            ttsEngine.speak(evaluation.nextAiReplyEn)
        }
    }

    fun toggleRoleplayHint() {
        _uiState.update { it.copy(showRoleplayHint = !it.showRoleplayHint) }
    }

    fun restartRoleplay() {
        openScenario(_uiState.value.scenario.id, PracticeMode.ROLEPLAY)
    }

    // ==================== UNLIMITED FREE-FORM VOICE CHAT ====================
    fun selectFreeChatPersona(persona: FreeChatPersona) {
        speechEngine.stopListening()
        ttsEngine.stop()
        _uiState.update {
            it.copy(
                selectedPersona = persona,
                freeChatMessages = listOf(
                    RoleplayMessage(
                        id = UUID.randomUUID().toString(),
                        isUser = false,
                        text = persona.openingEn,
                        translationVi = persona.openingVi
                    )
                ),
                isFreeChatThinking = false
            )
        }
        ttsEngine.speak(persona.openingEn)
    }

    fun toggleFreeChatMic() {
        if (speechEngine.isListening.value) {
            speechEngine.stopListening()
            return
        }
        ttsEngine.stop()
        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            if (result.transcript.isBlank()) return@startListening
            val persona = _uiState.value.selectedPersona
            val report = PronunciationAnalyzer.analyzeFreeTalk(
                spokenText = result.transcript,
                durationMs = result.durationMs,
                hesitationPercent = result.hesitationPercent
            )
            val userMsgId = UUID.randomUUID().toString()
            val userMsg = RoleplayMessage(
                id = userMsgId,
                isUser = true,
                text = result.transcript,
                pronunciationScore = report.overallScore
            )
            _uiState.update {
                it.copy(
                    freeChatMessages = it.freeChatMessages + userMsg,
                    isFreeChatThinking = true
                )
            }
            viewModelScope.launch {
                progressRepo.recordPracticeReport(report)
                val eval = roleplayEngine.respondFreeChat(
                    persona = persona,
                    recentHistory = _uiState.value.freeChatMessages,
                    userUtterance = result.transcript,
                    pronunciationScore = report.overallScore
                )
                _uiState.update { s ->
                    val updated = s.freeChatMessages.map { msg ->
                        if (msg.id == userMsgId) {
                            msg.copy(
                                naturalRewrite = eval.naturalRewriteEn,
                                coachingNoteVi = eval.coachingNoteVi
                            )
                        } else msg
                    } + RoleplayMessage(
                        id = UUID.randomUUID().toString(),
                        isUser = false,
                        text = eval.nextAiReplyEn,
                        translationVi = eval.nextAiReplyVi
                    )
                    s.copy(freeChatMessages = updated, isFreeChatThinking = false)
                }
                ttsEngine.speak(eval.nextAiReplyEn)
            }
        }
    }

    fun resetFreeChat() {
        selectFreeChatPersona(_uiState.value.selectedPersona)
    }

    // ==================== FOCUSED SINGLE-WORD DRILL ====================
    fun startWordDrill(word: String) {
        if (speechEngine.isListening.value) {
            speechEngine.stopListening()
            return
        }
        ttsEngine.stop()
        _uiState.update { it.copy(activeDrillWord = word, drillReport = null) }
        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            // The recognizer may return a whole phrase for a single word: keep only the
            // token closest to the target so extra words don't distort the drill score.
            val bestToken = result.transcript.trim().split(Regex("\\s+"))
                .filter { it.isNotBlank() }
                .maxByOrNull { PhonemeDictionary.wordSimilarity(word, it) }
                ?: result.transcript
            val report = PronunciationAnalyzer.analyzeShadowing(
                targetText = word,
                spokenText = bestToken,
                durationMs = result.durationMs,
                hesitationPercent = result.hesitationPercent
            )
            _uiState.update { it.copy(drillReport = report) }
            viewModelScope.launch {
                progressRepo.recordPracticeReport(report)
            }
        }
    }

    fun clearWordDrill() {
        _uiState.update { it.copy(activeDrillWord = null, drillReport = null) }
    }

    // ==================== 60s FREE TALK SPRINT ====================
    fun toggleFreeTalkSprint() {
        if (speechEngine.isListening.value || _uiState.value.isFreeTalkRunning) {
            stopFreeTalkTimer()
            speechEngine.stopListening()
            _uiState.update { it.copy(isFreeTalkRunning = false) }
            return
        }
        ttsEngine.stop()
        _uiState.update {
            it.copy(
                isFreeTalkRunning = true,
                freeTalkRemainingSec = 60,
                freeTalkReport = null
            )
        }
        startFreeTalkTimer()
        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            stopFreeTalkTimer()
            val report = PronunciationAnalyzer.analyzeFreeTalk(
                spokenText = result.transcript,
                durationMs = result.durationMs,
                hesitationPercent = result.hesitationPercent
            )
            _uiState.update {
                it.copy(
                    isFreeTalkRunning = false,
                    freeTalkReport = report
                )
            }
            viewModelScope.launch {
                progressRepo.recordPracticeReport(report)
            }
        }
    }

    private fun startFreeTalkTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_uiState.value.freeTalkRemainingSec > 0 && _uiState.value.isFreeTalkRunning) {
                delay(1000L)
                _uiState.update { it.copy(freeTalkRemainingSec = (it.freeTalkRemainingSec - 1).coerceAtLeast(0)) }
            }
            if (_uiState.value.freeTalkRemainingSec == 0 && _uiState.value.isFreeTalkRunning) {
                speechEngine.stopListening()
                _uiState.update { it.copy(isFreeTalkRunning = false) }
            }
        }
    }

    private fun stopFreeTalkTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    fun speakText(text: String, slow: Boolean = false) {
        if (slow) ttsEngine.speakWordSlowly(text) else ttsEngine.speak(text)
    }

    fun toggleAccent() {
        val next = if (ttsEngine.accent.value == EnglishAccent.US) EnglishAccent.UK else EnglishAccent.US
        ttsEngine.setAccent(next)
    }

    fun toggleSpeechSpeed() {
        val current = ttsEngine.speechRate.value
        val next = if (current > 0.85f) 0.78f else 0.98f
        ttsEngine.setSpeechRate(next)
    }

    fun removeTroubleWord(word: String) {
        viewModelScope.launch {
            progressRepo.removeTroubleWord(word)
        }
    }

    fun downloadModelPack(packId: String) {
        viewModelScope.launch {
            modelRepo.downloadPack(packId)
            speechEngine.refreshEngineAvailability()
            ttsEngine.refreshPiperAvailability()
            roleplayEngine.initializeIfAvailable()
        }
    }

    fun importModelPack(packId: String, source: Uri) {
        viewModelScope.launch {
            modelRepo.importPack(packId, source)
            roleplayEngine.initializeIfAvailable()
        }
    }

    fun deleteModelPack(packId: String) {
        modelRepo.deletePack(packId)
        speechEngine.refreshEngineAvailability()
        ttsEngine.refreshPiperAvailability()
        viewModelScope.launch {
            roleplayEngine.initializeIfAvailable()
        }
    }

    fun checkForAppUpdate() {
        viewModelScope.launch {
            updateManager.checkForUpdate()
        }
    }

    fun downloadAppUpdate() {
        viewModelScope.launch {
            updateManager.downloadUpdate()
        }
    }

    fun installDownloadedUpdate() {
        updateManager.installDownloadedApk()
    }

    /** Writes the backup to a document the user picked with the system file picker. */
    fun exportPersonalBackup(destination: Uri) {
        viewModelScope.launch {
            try {
                val resolver = getApplication<Application>().contentResolver
                val stream = resolver.openOutputStream(destination, "wt")
                    ?: error("Không mở được vị trí lưu file")
                val academyState = progressRepo.getAcademyStateSnapshot()
                stream.use { customScenarioRepo.writePersonalBackup(userProgress.value, it, academyState) }
                _uiState.update { it.copy(backupMessage = "Đã xuất file sao lưu thành công.") }
            } catch (e: Exception) {
                _uiState.update { it.copy(backupMessage = "Lỗi xuất sao lưu: ${e.message}") }
            }
        }
    }

    /** Restores progress and custom scenarios from a backup file the user picked. */
    fun importPersonalBackup(source: Uri) {
        viewModelScope.launch {
            try {
                val resolver = getApplication<Application>().contentResolver
                val bundle = resolver.openInputStream(source)?.use { customScenarioRepo.readPersonalBackup(it) }
                    ?: error("Không mở được file sao lưu")
                progressRepo.replaceProgress(bundle.progress)
                if (bundle.academyProgress != null) {
                    progressRepo.replaceAcademyState(bundle.academyProgress)
                }
                val added = customScenarioRepo.mergeCustomScenarios(bundle.customScenarios)
                _uiState.update {
                    it.copy(backupMessage = "Đã khôi phục tiến độ và thêm $added kịch bản cá nhân.")
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(backupMessage = "File sao lưu không hợp lệ: ${e.message}")
                }
            }
        }
    }
}
