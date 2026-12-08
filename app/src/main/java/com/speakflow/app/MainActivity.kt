package com.speakflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.speakflow.app.ui.screens.FreeChatScreen
import com.speakflow.app.ui.screens.HomeScreen
import com.speakflow.app.ui.screens.ModelManagerScreen
import com.speakflow.app.ui.screens.PracticeScreen
import com.speakflow.app.ui.screens.PronunciationBankScreen
import com.speakflow.app.ui.theme.SpeakFlowTheme
import com.speakflow.app.ui.viewmodel.SpeakFlowViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpeakFlowTheme {
                SpeakFlowRoot()
            }
        }
    }
}

private enum class MainTab(val route: String, val label: String) {
    HOME("home", "Luyện nói"),
    FREE_CHAT("free_chat", "Chat tự do"),
    IPA_BANK("ipa_bank", "Sổ lỗi IPA"),
    MODELS("models", "Mô hình AI")
}

@Composable
private fun SpeakFlowRoot(viewModel: SpeakFlowViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute in MainTab.entries.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    MainTab.entries.forEach { tab ->
                        val icon = when (tab) {
                            MainTab.HOME -> Icons.Rounded.RecordVoiceOver
                            MainTab.FREE_CHAT -> Icons.Rounded.Forum
                            MainTab.IPA_BANK -> Icons.Rounded.AutoStories
                            MainTab.MODELS -> Icons.Rounded.Memory
                        }
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(icon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MainTab.HOME.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MainTab.HOME.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onOpenScenario = { scenarioId, mode ->
                        viewModel.openScenario(scenarioId, mode)
                        navController.navigate("practice")
                    }
                )
            }
            composable(MainTab.FREE_CHAT.route) {
                FreeChatScreen(viewModel = viewModel)
            }
            composable(MainTab.IPA_BANK.route) {
                PronunciationBankScreen(viewModel = viewModel)
            }
            composable(MainTab.MODELS.route) {
                ModelManagerScreen(viewModel = viewModel)
            }
            composable("practice") {
                PracticeScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
