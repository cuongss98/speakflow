package com.speakflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.speakflow.app.data.model.SnBook
import com.speakflow.app.engine.normalizeVersionName
import com.speakflow.app.ui.components.AppUpdateDialog
import com.speakflow.app.ui.screens.AcademyLessonScreen
import com.speakflow.app.ui.screens.FreeChatScreen
import com.speakflow.app.ui.screens.HomeScreen
import com.speakflow.app.ui.screens.LearningProgressScreen
import com.speakflow.app.ui.screens.ModelManagerScreen
import com.speakflow.app.ui.screens.PracticeScreen
import com.speakflow.app.ui.screens.PronunciationBankScreen
import com.speakflow.app.ui.screens.ReviewCenterScreen
import com.speakflow.app.ui.screens.SpeakNowCourseScreen
import com.speakflow.app.ui.screens.SpeakNowLessonScreen
import com.speakflow.app.ui.theme.SpeakFlowTheme
import com.speakflow.app.ui.theme.TealPrimary
import com.speakflow.app.ui.viewmodel.AcademyViewModel
import com.speakflow.app.ui.viewmodel.SpeakFlowViewModel
import com.speakflow.app.ui.viewmodel.SpeakNowViewModel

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
    SPEAK_NOW("speaknow", "Speak Now"),
    FREE_CHAT("free_chat", "Chat tự do"),
    IPA_BANK("ipa_bank", "Sổ lỗi IPA"),
    MODELS("models", "Mô hình AI")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SpeakFlowRoot(
    viewModel: SpeakFlowViewModel = viewModel(),
    speakNowViewModel: SpeakNowViewModel = viewModel(),
    academyViewModel: AcademyViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute in MainTab.entries.map { it.route }

    val updateState by viewModel.appUpdateState.collectAsState()
    var showSettingsMenu by remember { mutableStateOf(false) }
    var showUpdateDialog by remember { mutableStateOf(false) }
    val versionLabel = "v${normalizeVersionName(BuildConfig.VERSION_NAME)}"

    if (showUpdateDialog) {
        AppUpdateDialog(
            state = updateState,
            onCheckAgain = { viewModel.checkForAppUpdate() },
            onDownload = { viewModel.downloadAppUpdate() },
            onInstall = { viewModel.installDownloadedUpdate() },
            onDismiss = { showUpdateDialog = false }
        )
    }

    Scaffold(
        topBar = {
            if (showBottomBar) {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    title = {
                        Column {
                            Text(
                                text = "SpeakFlow",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = TealPrimary
                            )
                            Text(
                                text = "Offline Speaking · $versionLabel",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    actions = {
                        Box {
                            IconButton(onClick = { showSettingsMenu = true }) {
                                Icon(
                                    imageVector = Icons.Rounded.Settings,
                                    contentDescription = "Cài đặt",
                                    tint = TealPrimary
                                )
                            }
                            DropdownMenu(
                                expanded = showSettingsMenu,
                                onDismissRequest = { showSettingsMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Update app (nhánh master)") },
                                    leadingIcon = {
                                        Icon(Icons.Rounded.SystemUpdate, contentDescription = null, tint = TealPrimary)
                                    },
                                    onClick = {
                                        showSettingsMenu = false
                                        showUpdateDialog = true
                                        viewModel.checkForAppUpdate()
                                    }
                                )
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = "Phiên bản: $versionLabel (build ${BuildConfig.VERSION_CODE})",
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(Icons.Rounded.Info, contentDescription = null)
                                    },
                                    onClick = {
                                        showSettingsMenu = false
                                    }
                                )
                            }
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    MainTab.entries.forEach { tab ->
                        val icon = when (tab) {
                            MainTab.HOME -> Icons.Rounded.RecordVoiceOver
                            MainTab.SPEAK_NOW -> Icons.Rounded.School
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
                    academyViewModel = academyViewModel,
                    onOpenScenario = { scenarioId, mode ->
                        viewModel.openScenario(scenarioId, mode)
                        navController.navigate("practice")
                    },
                    onOpenAcademyLesson = { lessonId, step ->
                        academyViewModel.openLesson(lessonId, step)
                        navController.navigate("academy/lesson/$lessonId")
                    },
                    onOpenAcademyReview = { navController.navigate("academy/review") },
                    onOpenAcademyProgress = { navController.navigate("academy/progress") }
                )
            }
            composable("academy/lesson/{lessonId}") {
                AcademyLessonScreen(
                    viewModel = academyViewModel,
                    onBack = { navController.popBackStack() },
                    onOpenReviewCenter = { navController.navigate("academy/review") }
                )
            }
            composable("academy/review") {
                ReviewCenterScreen(
                    viewModel = academyViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
            composable("academy/progress") {
                LearningProgressScreen(
                    viewModel = academyViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(MainTab.SPEAK_NOW.route) {
                SpeakNowCourseScreen(
                    viewModel = speakNowViewModel,
                    onOpenLesson = { book, lesson -> navController.navigate("speaknow/${book.id}/lesson/$lesson") }
                )
            }
            composable(
                route = "speaknow/{book}/lesson/{lesson}",
                arguments = listOf(
                    navArgument("book") { type = NavType.StringType },
                    navArgument("lesson") { type = NavType.IntType }
                )
            ) { entry ->
                SpeakNowLessonScreen(
                    viewModel = speakNowViewModel,
                    book = SnBook.fromId(entry.arguments?.getString("book")),
                    lessonNumber = entry.arguments?.getInt("lesson") ?: 1,
                    onBack = { navController.popBackStack() }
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
