package com.speakflow.app

import android.app.Application
import com.speakflow.app.data.repository.AcademyRepository
import com.speakflow.app.data.repository.CurriculumRepository
import com.speakflow.app.data.repository.CustomScenarioRepository
import com.speakflow.app.data.repository.ModelManagerRepository
import com.speakflow.app.data.repository.ProgressRepository
import com.speakflow.app.data.repository.ScenarioPackRepository
import com.speakflow.app.data.repository.SpeakNowRepository
import com.speakflow.app.engine.AppUpdateManager
import com.speakflow.app.engine.LocalLlmRoleplayEngine
import com.speakflow.app.engine.OfflineSpeechEngine
import com.speakflow.app.engine.OfflineTtsEngine
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

class SpeakFlowApp : Application() {

    val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    lateinit var speechEngine: OfflineSpeechEngine
        private set
    lateinit var ttsEngine: OfflineTtsEngine
        private set
    lateinit var roleplayEngine: LocalLlmRoleplayEngine
        private set
    lateinit var progressRepository: ProgressRepository
        private set
    lateinit var customScenarioRepository: CustomScenarioRepository
        private set
    lateinit var modelManagerRepository: ModelManagerRepository
        private set
    lateinit var speakNowRepository: SpeakNowRepository
        private set
    lateinit var academyRepository: AcademyRepository
        private set
    lateinit var appUpdateManager: AppUpdateManager
        private set

    override fun onCreate() {
        super.onCreate()
        CurriculumRepository.installPack(ScenarioPackRepository.load(this))
        speechEngine = OfflineSpeechEngine(this, appScope)
        ttsEngine = OfflineTtsEngine(this)
        roleplayEngine = LocalLlmRoleplayEngine(this)
        progressRepository = ProgressRepository(this)
        customScenarioRepository = CustomScenarioRepository(this)
        modelManagerRepository = ModelManagerRepository(this)
        speakNowRepository = SpeakNowRepository(this)
        academyRepository = AcademyRepository(this)
        appUpdateManager = AppUpdateManager(this)
    }

    @Suppress("DEPRECATION")
    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        if (level >= TRIM_MEMORY_RUNNING_LOW || level == TRIM_MEMORY_UI_HIDDEN) {
            roleplayEngine.releaseForMemoryPressure()
        }
        if (level >= TRIM_MEMORY_RUNNING_CRITICAL) {
            ttsEngine.releasePiperCache()
        }
    }
    // Note: Application.onTerminate() is never called on real devices, so engines are not
    // released here; the OS reclaims their resources when the process is killed.
}
