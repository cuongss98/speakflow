package com.speakflow.app.ui.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.speakflow.app.SpeakFlowApp
import com.speakflow.app.data.model.AcademyCurriculumIndex
import com.speakflow.app.data.model.AcademyExercise
import com.speakflow.app.data.model.AcademyLesson
import com.speakflow.app.data.model.AcademyLessonSummary
import com.speakflow.app.data.model.AcademyPillarId
import com.speakflow.app.data.model.AcademyProgressState
import com.speakflow.app.data.model.ExerciseAttemptRecord
import com.speakflow.app.data.model.LessonSectionType
import com.speakflow.app.data.model.ReviewItem
import com.speakflow.app.data.model.SevenDimensionScore
import com.speakflow.app.data.model.SpeakingLevelId
import com.speakflow.app.engine.AcademyAssessmentEngine
import com.speakflow.app.engine.AcademyRecommendationEngine
import com.speakflow.app.engine.AssetAudioPlayer
import com.speakflow.app.engine.EnglishAccent
import com.speakflow.app.engine.ExerciseEvaluationResult
import com.speakflow.app.engine.LearningRecommendation
import com.speakflow.app.engine.MIC_START_FAILED_MESSAGE
import com.speakflow.app.engine.PronunciationAnalyzer
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlin.math.roundToInt

data class AcademyDashboardUiState(
    val isLoading: Boolean = true,
    val loadError: String? = null,
    val index: AcademyCurriculumIndex? = null,
    val selectedPillarFilter: AcademyPillarId? = null,
    val progressState: AcademyProgressState = AcademyProgressState(),
    val recommendations: List<LearningRecommendation> = emptyList(),
    val dueReviewCount: Int = 0
)

data class ActiveLessonUiState(
    val isLoading: Boolean = false,
    val lesson: AcademyLesson? = null,
    val currentStep: Int = 1,
    val activeDialogueLineIndex: Int = -1,
    val isPlayingDialogueSequence: Boolean = false,
    val warmUpSpokenText: String = "",
    val warmUpScore: ExerciseEvaluationResult? = null,
    val exerciseResults: Map<String, ExerciseEvaluationResult> = emptyMap(),
    val roleplayTurnMap: Map<String, Int> = emptyMap(),
    val activeListeningExerciseId: String? = null,
    val timedChallengeRunningId: String? = null,
    val timedRemainingSec: Int = 0,
    val selfCheckSelection: Set<Int> = emptySet(),
    val challengeResult: ExerciseEvaluationResult? = null,
    val lessonCompletedBanner: SevenDimensionScore? = null,
    val lessonStartedEpochMs: Long = 0L,
    val isRecordingSelfCompare: Boolean = false,
    val activeReviewResult: Pair<String, ExerciseEvaluationResult>? = null
)

class AcademyViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as SpeakFlowApp
    private val academyRepo = app.academyRepository
    private val progressRepo = app.progressRepository
    val speechEngine = app.speechEngine
    val ttsEngine = app.ttsEngine
    private val assetAudioPlayer = AssetAudioPlayer()

    private val _indexFlow = MutableStateFlow<AcademyCurriculumIndex?>(null)
    private val _loadError = MutableStateFlow<String?>(null)
    private val _pillarFilter = MutableStateFlow<AcademyPillarId?>(null)

    val academyProgress: StateFlow<AcademyProgressState> = progressRepo.academyStateFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AcademyProgressState()
    )

    val dashboardState: StateFlow<AcademyDashboardUiState> = combine(
        _indexFlow,
        _loadError,
        _pillarFilter,
        academyProgress
    ) { index, error, pillar, progress ->
        val today = LocalDate.now().toEpochDay()
        val dueCount = progress.reviewQueue.count {
            it.nextReviewEpochDay <= today || it.wrongCount >= 2
        }
        val recs = if (index != null) {
            AcademyRecommendationEngine.buildRecommendations(progress, index, today)
        } else {
            emptyList()
        }
        AcademyDashboardUiState(
            isLoading = index == null && error == null,
            loadError = error,
            index = index,
            selectedPillarFilter = pillar,
            progressState = progress,
            recommendations = recs,
            dueReviewCount = dueCount
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AcademyDashboardUiState()
    )

    private val _lessonUi = MutableStateFlow(ActiveLessonUiState())
    val lessonUi: StateFlow<ActiveLessonUiState> = _lessonUi.asStateFlow()

    private var dialogueSequenceJob: Job? = null
    private var timerJob: Job? = null

    init {
        loadCurriculumIndex()
    }

    fun loadCurriculumIndex() {
        viewModelScope.launch {
            _loadError.value = null
            try {
                _indexFlow.value = academyRepo.getIndex()
            } catch (e: Exception) {
                _loadError.value = e.message ?: "Không đọc được dữ liệu chương trình học"
            }
        }
    }

    fun selectLevel(level: SpeakingLevelId) {
        viewModelScope.launch {
            progressRepo.setAcademyLevel(level)
        }
    }

    fun setPillarFilter(pillar: AcademyPillarId?) {
        _pillarFilter.value = pillar
    }

    fun openLesson(lessonId: String, requestedStep: Int? = null) {
        stopAllMediaAndTimers()
        _lessonUi.value = ActiveLessonUiState(
            isLoading = true,
            lessonStartedEpochMs = System.currentTimeMillis()
        )
        viewModelScope.launch {
            val loaded = academyRepo.getLessonById(lessonId)
            if (loaded == null) {
                _lessonUi.value = ActiveLessonUiState(isLoading = false)
                return@launch
            }
            val savedRec = academyProgress.value.lessonRecords[lessonId]
            val initialStep = requestedStep
                ?: savedRec?.lastSectionStep?.takeIf { savedRec.status != com.speakflow.app.data.model.LessonProgressStatus.COMPLETED }
                ?: 1

            _lessonUi.value = ActiveLessonUiState(
                isLoading = false,
                lesson = loaded,
                currentStep = initialStep.coerceIn(1, 9),
                lessonStartedEpochMs = System.currentTimeMillis()
            )
            progressRepo.saveSectionVisit(lessonId, initialStep)
        }
    }

    fun goToStep(step: Int) {
        val clamped = step.coerceIn(1, 9)
        stopAllMediaAndTimers()
        _lessonUi.update { it.copy(currentStep = clamped) }
        val lessonId = _lessonUi.value.lesson?.id ?: return
        viewModelScope.launch {
            progressRepo.saveSectionVisit(lessonId, clamped)
        }
    }

    // ==================== AUDIO & TTS HELPERS ====================

    fun speakEnglish(text: String, audioAssetPath: String? = null, slow: Boolean = false) {
        dialogueSequenceJob?.cancel()
        _lessonUi.update { it.copy(isPlayingDialogueSequence = false, activeDialogueLineIndex = -1) }
        if (!audioAssetPath.isNullOrBlank()) {
            // Falls back to offline TTS when the file is missing, cannot be opened, or fails mid-playback.
            val started = assetAudioPlayer.play(
                id = audioAssetPath,
                open = { app.assets.openFd(audioAssetPath) },
                onPlaybackError = { speakWithTts(text, slow) }
            )
            if (started) return
        }
        assetAudioPlayer.stop()
        speakWithTts(text, slow)
    }

    private fun speakWithTts(text: String, slow: Boolean) {
        if (slow) ttsEngine.speakWordSlowly(text) else ttsEngine.speak(text)
    }

    fun toggleModelDialogueSequence() {
        val ui = _lessonUi.value
        val lines = ui.lesson?.modelDialogue?.lines.orEmpty()
        if (lines.isEmpty()) return

        if (ui.isPlayingDialogueSequence) {
            dialogueSequenceJob?.cancel()
            ttsEngine.stop()
            assetAudioPlayer.stop()
            _lessonUi.update { it.copy(isPlayingDialogueSequence = false, activeDialogueLineIndex = -1) }
            return
        }

        dialogueSequenceJob = viewModelScope.launch {
            _lessonUi.update { it.copy(isPlayingDialogueSequence = true) }
            for (i in lines.indices) {
                if (!isActive) break
                _lessonUi.update { it.copy(activeDialogueLineIndex = i) }
                val line = lines[i]
                ttsEngine.speak(line.english)
                // Wait briefly for TTS start then until it completes (with safe upper cap)
                delay(280L)
                var waitedMs = 0L
                while (ttsEngine.isSpeaking.value && waitedMs < 12_000L && isActive) {
                    delay(150L)
                    waitedMs += 150L
                }
                delay(260L)
            }
            _lessonUi.update { it.copy(isPlayingDialogueSequence = false, activeDialogueLineIndex = -1) }
        }
    }

    fun toggleAccent() {
        val next = if (ttsEngine.accent.value == EnglishAccent.US) EnglishAccent.UK else EnglishAccent.US
        ttsEngine.setAccent(next)
    }

    fun toggleSpeed() {
        val next = if (ttsEngine.speechRate.value > 0.85f) 0.78f else 0.98f
        ttsEngine.setSpeechRate(next)
    }

    fun toggleSelfCompareRecord() {
        if (speechEngine.isListening.value) speechEngine.stopListening()
        ttsEngine.stop()
        if (_lessonUi.value.isRecordingSelfCompare) {
            speechEngine.audioRecorder.stopRecording()
            _lessonUi.update { it.copy(isRecordingSelfCompare = false) }
        } else if (speechEngine.audioRecorder.startRecording()) {
            _lessonUi.update { it.copy(isRecordingSelfCompare = true) }
        } else {
            speechEngine.reportError(MIC_START_FAILED_MESSAGE)
        }
    }

    fun playSelfCompareRecording() {
        ttsEngine.stop()
        if (speechEngine.audioRecorder.isPlayingBack.value) {
            speechEngine.audioRecorder.stopPlayback()
        } else {
            speechEngine.audioRecorder.playLastRecording()
        }
    }

    // ==================== WARM-UP SPEAKING ====================

    fun toggleWarmUpMic() {
        val lesson = _lessonUi.value.lesson ?: return
        if (speechEngine.isListening.value) {
            speechEngine.stopListening()
            return
        }
        ttsEngine.stop()
        _lessonUi.update { it.copy(activeListeningExerciseId = "warmup") }
        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            val synthetic = AcademyExercise(
                id = "${lesson.id}_warmup",
                type = com.speakflow.app.data.model.AcademyExerciseType.QUESTION_AND_ANSWER,
                instructionVi = lesson.warmUp.situationVi,
                promptEn = lesson.warmUp.openQuestionEn,
                expectedAnswer = lesson.warmUp.sampleAnswerEn
            )
            val eval = AcademyAssessmentEngine.evaluateExercise(
                exercise = synthetic,
                userText = result.transcript,
                durationMs = result.durationMs,
                hesitationPercent = result.hesitationPercent
            )
            _lessonUi.update {
                it.copy(
                    activeListeningExerciseId = null,
                    warmUpSpokenText = result.transcript,
                    warmUpScore = eval
                )
            }
        }
    }

    // ==================== 17-TYPE EXERCISE EXECUTION ====================

    fun submitObjectiveOrTextExercise(
        exercise: AcademyExercise,
        userText: String = "",
        selectedOption: String = "",
        submittedOrdering: List<String> = emptyList()
    ) {
        val eval = AcademyAssessmentEngine.evaluateExercise(
            exercise = exercise,
            userText = userText,
            selectedOption = selectedOption,
            submittedOrdering = submittedOrdering
        )
        recordExerciseResult(exercise, userText.ifBlank { selectedOption.ifBlank { submittedOrdering.joinToString(" | ") } }, eval, 12L)
    }

    fun toggleSpeakingExerciseMic(exercise: AcademyExercise) {
        if (speechEngine.isListening.value && _lessonUi.value.activeListeningExerciseId == exercise.id) {
            timerJob?.cancel()
            speechEngine.stopListening()
            _lessonUi.update { it.copy(timedChallengeRunningId = null) }
            return
        }
        if (speechEngine.isListening.value) {
            speechEngine.stopListening()
        }
        ttsEngine.stop()

        val isTimed = exercise.type == com.speakflow.app.data.model.AcademyExerciseType.FREE_SPEAKING ||
            exercise.type == com.speakflow.app.data.model.AcademyExerciseType.TIMED_SPEAKING_CHALLENGE

        _lessonUi.update {
            it.copy(
                activeListeningExerciseId = exercise.id,
                timedChallengeRunningId = if (isTimed) exercise.id else null,
                timedRemainingSec = if (isTimed) exercise.targetDurationSec else 0
            )
        }

        if (isTimed) {
            startExerciseCountdown(exercise.targetDurationSec)
        }

        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            timerJob?.cancel()
            val targetForRoleplay = if (exercise.rolePlayTurns.isNotEmpty()) {
                val turnIdx = _lessonUi.value.roleplayTurnMap[exercise.id] ?: 0
                val turn = exercise.rolePlayTurns.getOrElse(turnIdx) { exercise.rolePlayTurns.last() }
                exercise.copy(
                    expectedAnswer = turn.suggestedEn,
                    requiredKeywordGroups = turn.expectedKeywords.map { listOf(it) }
                )
            } else {
                exercise
            }

            val eval = AcademyAssessmentEngine.evaluateExercise(
                exercise = targetForRoleplay,
                userText = result.transcript,
                durationMs = result.durationMs,
                hesitationPercent = result.hesitationPercent
            )
            _lessonUi.update {
                it.copy(
                    activeListeningExerciseId = null,
                    timedChallengeRunningId = null
                )
            }
            recordExerciseResult(
                exercise = exercise,
                responseText = result.transcript,
                eval = eval,
                durationSec = (result.durationMs / 1000L).coerceAtLeast(5L)
            )

            // Advance roleplay turn & speak partner's next line
            if (exercise.rolePlayTurns.isNotEmpty()) {
                val currentTurnIdx = _lessonUi.value.roleplayTurnMap[exercise.id] ?: 0
                val nextIdx = (currentTurnIdx + 1).coerceAtMost(exercise.rolePlayTurns.lastIndex)
                if (currentTurnIdx < exercise.rolePlayTurns.lastIndex) {
                    _lessonUi.update {
                        it.copy(roleplayTurnMap = it.roleplayTurnMap + (exercise.id to nextIdx))
                    }
                    ttsEngine.speak(exercise.rolePlayTurns[nextIdx].partnerLineEn)
                }
            }
        }
    }

    fun resetRoleplayExercise(exercise: AcademyExercise) {
        _lessonUi.update {
            it.copy(
                roleplayTurnMap = it.roleplayTurnMap + (exercise.id to 0),
                exerciseResults = it.exerciseResults - exercise.id
            )
        }
        exercise.rolePlayTurns.firstOrNull()?.let { ttsEngine.speak(it.partnerLineEn) }
    }

    // ==================== FINAL CHALLENGE & LESSON COMPLETION ====================

    fun toggleSelfCheckCriterion(index: Int) {
        _lessonUi.update { ui ->
            val next = if (index in ui.selfCheckSelection) {
                ui.selfCheckSelection - index
            } else {
                ui.selfCheckSelection + index
            }
            ui.copy(selfCheckSelection = next)
        }
    }

    fun toggleFinalChallengeMic() {
        val lesson = _lessonUi.value.lesson ?: return
        val challenge = lesson.finalChallenge

        if (speechEngine.isListening.value && _lessonUi.value.activeListeningExerciseId == challenge.id) {
            timerJob?.cancel()
            speechEngine.stopListening()
            _lessonUi.update { it.copy(timedChallengeRunningId = null) }
            return
        }
        if (speechEngine.isListening.value) speechEngine.stopListening()
        ttsEngine.stop()

        _lessonUi.update {
            it.copy(
                activeListeningExerciseId = challenge.id,
                timedChallengeRunningId = challenge.id,
                timedRemainingSec = challenge.targetDurationSec
            )
        }
        startExerciseCountdown(challenge.targetDurationSec)

        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            timerJob?.cancel()
            val ui = _lessonUi.value
            val eval = AcademyAssessmentEngine.evaluateFinalChallenge(
                challenge = challenge,
                spokenText = result.transcript,
                durationMs = result.durationMs,
                hesitationPercent = result.hesitationPercent,
                selfCheckPassedCount = ui.selfCheckSelection.size
            )
            _lessonUi.update {
                it.copy(
                    activeListeningExerciseId = null,
                    timedChallengeRunningId = null,
                    challengeResult = eval
                )
            }
            finalizeLessonCompletion(lesson, eval)
        }
    }

    fun submitTypedFinalChallenge(typedText: String) {
        val lesson = _lessonUi.value.lesson ?: return
        if (typedText.isBlank()) return
        val eval = AcademyAssessmentEngine.evaluateFinalChallenge(
            challenge = lesson.finalChallenge,
            spokenText = typedText.trim(),
            durationMs = 0L,
            hesitationPercent = 15,
            selfCheckPassedCount = _lessonUi.value.selfCheckSelection.size
        )
        _lessonUi.update { it.copy(challengeResult = eval) }
        finalizeLessonCompletion(lesson, eval)
    }

    private fun finalizeLessonCompletion(lesson: AcademyLesson, challengeEval: ExerciseEvaluationResult) {
        val allResults = _lessonUi.value.exerciseResults.values.toList() + challengeEval
        val avgScore = if (allResults.isNotEmpty()) {
            allResults.map { it.score }.average().roundToInt().coerceIn(0, 100)
        } else {
            challengeEval.score
        }
        val blendedDims = challengeEval.dimensionScore
        val elapsedSec = ((System.currentTimeMillis() - _lessonUi.value.lessonStartedEpochMs) / 1000L)
            .coerceIn(30L, 1800L)

        _lessonUi.update { it.copy(lessonCompletedBanner = blendedDims) }
        viewModelScope.launch {
            progressRepo.saveLessonCompleted(
                lesson = lesson,
                finalScore = avgScore,
                dimensionScore = blendedDims,
                durationSec = elapsedSec
            )
        }
    }

    // ==================== REVIEW CENTER DRILL ====================

    fun toggleReviewItemMic(item: ReviewItem) {
        if (speechEngine.isListening.value && _lessonUi.value.activeListeningExerciseId == item.id) {
            speechEngine.stopListening()
            return
        }
        ttsEngine.stop()
        _lessonUi.update { it.copy(activeListeningExerciseId = item.id) }
        speechEngine.startListening(locale = ttsEngine.accent.value.locale) { result ->
            val report = PronunciationAnalyzer.analyzeShadowing(
                targetText = item.targetEn,
                spokenText = result.transcript,
                durationMs = result.durationMs,
                hesitationPercent = result.hesitationPercent
            )
            val passed = report.overallScore >= 68
            val dims = SevenDimensionScore(
                fluency = report.fluencyScore,
                pronunciation = report.accuracyScore,
                vocabulary = report.completenessScore,
                grammar = report.accuracyScore,
                coherence = report.fluencyScore,
                taskAchievement = report.overallScore,
                naturalness = report.overallScore,
                methodsUsed = listOf(com.speakflow.app.data.model.AssessmentMethod.ASR_IPA_ALIGNMENT)
            )
            val eval = ExerciseEvaluationResult(
                exerciseId = item.id,
                type = com.speakflow.app.data.model.AcademyExerciseType.LISTEN_AND_REPEAT,
                score = report.overallScore,
                isPassed = passed,
                dimensionScore = dims,
                pronunciationReport = report,
                feedbackVi = if (passed) {
                    "Chuẩn rồi (${report.overallScore}/100)! Lịch ôn tiếp theo đã được giãn ra."
                } else {
                    "Điểm ${report.overallScore}/100 — hãy nghe mẫu rồi thử nói lại cụm này nhé."
                },
                naturalSuggestionEn = item.targetEn
            )
            _lessonUi.update {
                it.copy(
                    activeListeningExerciseId = null,
                    activeReviewResult = item.id to eval
                )
            }
            viewModelScope.launch {
                progressRepo.saveReviewItemPracticed(item.id, passed)
            }
        }
    }

    fun markReviewSelfRated(item: ReviewItem, passed: Boolean) {
        viewModelScope.launch {
            progressRepo.saveReviewItemPracticed(item.id, passed)
        }
    }

    private fun recordExerciseResult(
        exercise: AcademyExercise,
        responseText: String,
        eval: ExerciseEvaluationResult,
        durationSec: Long
    ) {
        val lesson = _lessonUi.value.lesson ?: return
        _lessonUi.update {
            it.copy(exerciseResults = it.exerciseResults + (exercise.id to eval))
        }
        val attempt = ExerciseAttemptRecord(
            exerciseId = exercise.id,
            lessonId = lesson.id,
            type = exercise.type,
            score = eval.score,
            userResponse = responseText,
            timestampEpochMs = System.currentTimeMillis()
        )
        viewModelScope.launch {
            progressRepo.saveAcademyExerciseAttempt(
                lesson = lesson,
                attempt = attempt,
                dimensionScore = eval.dimensionScore,
                durationSec = durationSec,
                isSpeakingPractice = exercise.type.isSpeaking
            )
        }
    }

    private fun startExerciseCountdown(seconds: Int) {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            var rem = seconds
            while (rem > 0 && isActive) {
                delay(1000L)
                rem--
                _lessonUi.update { it.copy(timedRemainingSec = rem) }
            }
            if (rem == 0 && _lessonUi.value.timedChallengeRunningId != null) {
                speechEngine.stopListening()
                _lessonUi.update { it.copy(timedChallengeRunningId = null) }
            }
        }
    }

    fun stopAllMediaAndTimers() {
        timerJob?.cancel()
        dialogueSequenceJob?.cancel()
        if (speechEngine.isListening.value) speechEngine.stopListening()
        if (_lessonUi.value.isRecordingSelfCompare) {
            speechEngine.audioRecorder.stopRecording()
        }
        ttsEngine.stop()
        assetAudioPlayer.stop()
        _lessonUi.update {
            it.copy(
                isPlayingDialogueSequence = false,
                activeDialogueLineIndex = -1,
                activeListeningExerciseId = null,
                timedChallengeRunningId = null,
                isRecordingSelfCompare = false
            )
        }
    }

    override fun onCleared() {
        stopAllMediaAndTimers()
        super.onCleared()
    }
}
