package com.speakflow.app

import android.app.Application
import com.speakflow.app.data.repository.CustomScenarioRepository
import com.speakflow.app.data.repository.ModelManagerRepository
import com.speakflow.app.data.repository.ProgressRepository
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

    override fun onCreate() {
        super.onCreate()
        speechEngine = OfflineSpeechEngine(this, appScope)
        ttsEngine = OfflineTtsEngine(this)
        roleplayEngine = LocalLlmRoleplayEngine(this)
        progressRepository = ProgressRepository(this)
        customScenarioRepository = CustomScenarioRepository(this)
        modelManagerRepository = ModelManagerRepository(this)
    }

    override fun onTerminate() {
        super.onTerminate()
        speechEngine.release()
        ttsEngine.release()
        roleplayEngine.release()
    }
}
