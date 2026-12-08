package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.CaseStudiesScreen
import com.example.ui.screens.CertificateScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.ChaptersListScreen
import com.example.ui.screens.ConceptMapScreen
import com.example.ui.screens.EvaluationHubScreen
import com.example.ui.screens.FinalEvaluationScreen
import com.example.ui.screens.GuideAndGoalsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.ProgressHistoryScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ReflectionScreen
import com.example.ui.screens.ShareAppDialog
import com.example.ui.screens.SimulationScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.VideosScreen

object Routes {
    const val HOME = "home"
    const val CHAPTERS = "chapters"
    const val CHAPTER_DETAIL = "chapter_detail/{chapterId}"
    const val CONCEPT_MAP = "concept_map"
    const val PRACTICE_HUB = "practice_hub"
    const val SIMULATION = "simulation"
    const val CASE_STUDIES = "case_studies"
    const val VIDEOS = "videos"
    const val EVAL_HUB = "eval_hub"
    const val QUIZ = "quiz"
    const val FINAL_EVAL = "final_eval"
    const val REFLECTION = "reflection"
    const val CERTIFICATE = "certificate"
    const val HISTORY = "history"
    const val GUIDE_GOALS = "guide_goals/{tab}"
}

private data class TopLevelTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topLevelTabs = listOf(
    TopLevelTab(Routes.HOME, "Beranda", Icons.Filled.Home, Icons.Outlined.Home, "nav_beranda"),
    TopLevelTab(Routes.CHAPTERS, "Materi", Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook, "nav_materi"),
    TopLevelTab(Routes.CONCEPT_MAP, "Peta", Icons.Filled.AccountTree, Icons.Outlined.AccountTree, "nav_peta"),
    TopLevelTab(Routes.PRACTICE_HUB, "Praktik", Icons.Filled.Science, Icons.Outlined.Science, "nav_praktik"),
    TopLevelTab(Routes.EVAL_HUB, "Evaluasi", Icons.Filled.AssignmentTurnedIn, Icons.Outlined.AssignmentTurnedIn, "nav_evaluasi")
)

@Composable
fun RantaiTernakApp(
    viewModel: RantaiTernakViewModel = viewModel()
) {
    val showSplash by viewModel.showSplash.collectAsStateWithLifecycle()
    val progressState by viewModel.progressState.collectAsStateWithLifecycle()
    val quizQuestions by viewModel.quizQuestions.collectAsStateWithLifecycle()
    val quizAnswers by viewModel.quizAnswers.collectAsStateWithLifecycle()
    val quizSubmitted by viewModel.quizSubmitted.collectAsStateWithLifecycle()
    val evalQuestions by viewModel.evalQuestions.collectAsStateWithLifecycle()
    val evalAnswers by viewModel.evalAnswers.collectAsStateWithLifecycle()
    val evalSubmitted by viewModel.evalSubmitted.collectAsStateWithLifecycle()
    val simSelections by viewModel.simulationSelections.collectAsStateWithLifecycle()
    val simCompleted by viewModel.simulationCompleted.collectAsStateWithLifecycle()

    var showShareDialog by remember { mutableStateOf(false) }

    if (showSplash) {
        SplashScreen(onFinish = { viewModel.dismissSplash() })
        return
    }

    if (showShareDialog) {
        ShareAppDialog(
            currentPublicUrl = progressState.publicShareUrl,
            onSavePublicUrl = { viewModel.savePublicShareUrl(it) },
            onDismiss = { showShareDialog = false }
        )
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showTopLevelNav = currentRoute in topLevelTabs.map { it.route }

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (showTopLevelNav && !useNavigationRail) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topLevelTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelNav && useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topLevelTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, maxLines = 1) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME
                    ) {
                        composable(Routes.HOME) {
                            HomeScreen(
                                progressState = progressState,
                                onStartLearning = { navigateTopTab(Routes.CHAPTERS) },
                                onOpenGuide = { navController.navigate("guide_goals/0") },
                                onOpenGoals = { navController.navigate("guide_goals/1") },
                                onOpenChapters = { navigateTopTab(Routes.CHAPTERS) },
                                onOpenConceptMap = { navigateTopTab(Routes.CONCEPT_MAP) },
                                onOpenVideos = { navController.navigate(Routes.VIDEOS) },
                                onOpenSimulation = { navController.navigate(Routes.SIMULATION) },
                                onOpenCaseStudies = { navController.navigate(Routes.CASE_STUDIES) },
                                onOpenQuiz = { navController.navigate(Routes.QUIZ) },
                                onOpenEvaluation = { navController.navigate(Routes.FINAL_EVAL) },
                                onOpenReflection = { navController.navigate(Routes.REFLECTION) },
                                onOpenCertificate = { navController.navigate(Routes.CERTIFICATE) },
                                onOpenShareDialog = { showShareDialog = true },
                                onOpenProgressHistory = { navController.navigate(Routes.HISTORY) }
                            )
                        }

                        composable(Routes.CHAPTERS) {
                            ChaptersListScreen(
                                progressState = progressState,
                                onSelectChapter = { id ->
                                    navController.navigate("chapter_detail/$id")
                                }
                            )
                        }

                        composable(
                            route = Routes.CHAPTER_DETAIL,
                            arguments = listOf(navArgument("chapterId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val chapterId = backStackEntry.arguments?.getInt("chapterId") ?: 1
                            ChapterDetailScreen(
                                chapterId = chapterId,
                                isCompleted = progressState.completedChapters.contains(chapterId),
                                onMarkCompleted = { viewModel.markChapterRead(chapterId) },
                                onNavigateChapter = { nextId ->
                                    navController.navigate("chapter_detail/$nextId") {
                                        popUpTo("chapter_detail/$chapterId") { inclusive = true }
                                    }
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.CONCEPT_MAP) {
                            ConceptMapScreen()
                        }

                        composable(Routes.PRACTICE_HUB) {
                            PracticeHubScreen(
                                progressState = progressState,
                                onOpenSimulation = { navController.navigate(Routes.SIMULATION) },
                                onOpenCaseStudies = { navController.navigate(Routes.CASE_STUDIES) },
                                onOpenVideos = { navController.navigate(Routes.VIDEOS) }
                            )
                        }

                        composable(Routes.SIMULATION) {
                            SimulationScreen(
                                selections = simSelections,
                                isCompleted = simCompleted,
                                onSelectOption = { stepIdx, opt ->
                                    viewModel.selectSimulationOption(stepIdx, opt)
                                },
                                onFinish = { viewModel.finishSimulation() },
                                onReset = { viewModel.resetSimulation() },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.CASE_STUDIES) {
                            CaseStudiesScreen(
                                completedCaseIds = progressState.completedCaseIds,
                                onMarkCaseCompleted = { viewModel.markCaseCompleted(it) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.VIDEOS) {
                            VideosScreen(
                                customVideoUrls = progressState.customVideoUrls,
                                onUpdateVideoUrl = { vidId, url ->
                                    viewModel.updateVideoLink(vidId, url)
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.EVAL_HUB) {
                            EvaluationHubScreen(
                                progressState = progressState,
                                onOpenQuiz = { navController.navigate(Routes.QUIZ) },
                                onOpenFinalEval = { navController.navigate(Routes.FINAL_EVAL) },
                                onOpenReflection = { navController.navigate(Routes.REFLECTION) },
                                onOpenCertificate = { navController.navigate(Routes.CERTIFICATE) },
                                onOpenHistory = { navController.navigate(Routes.HISTORY) }
                            )
                        }

                        composable(Routes.QUIZ) {
                            QuizScreen(
                                questions = quizQuestions,
                                answers = quizAnswers,
                                isSubmitted = quizSubmitted,
                                onSelectAnswer = { qId, opt -> viewModel.selectQuizAnswer(qId, opt) },
                                onSubmit = { viewModel.submitQuiz() },
                                onReset = { viewModel.resetQuiz() },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.FINAL_EVAL) {
                            FinalEvaluationScreen(
                                questions = evalQuestions,
                                answers = evalAnswers,
                                isSubmitted = evalSubmitted,
                                onSelectAnswer = { qId, opt -> viewModel.selectEvalAnswer(qId, opt) },
                                onSubmit = { viewModel.submitEvaluation() },
                                onReset = { viewModel.resetEvaluation() },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.REFLECTION) {
                            ReflectionScreen(
                                savedAnswers = progressState.reflectionAnswers,
                                onSaveReflections = { viewModel.saveReflections(it) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.CERTIFICATE) {
                            CertificateScreen(
                                progressState = progressState,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.HISTORY) {
                            ProgressHistoryScreen(
                                progressState = progressState,
                                onResetAllProgress = { viewModel.resetAllProgress() },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.GUIDE_GOALS,
                            arguments = listOf(navArgument("tab") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val tab = backStackEntry.arguments?.getInt("tab") ?: 0
                            GuideAndGoalsScreen(
                                initialTab = tab,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
