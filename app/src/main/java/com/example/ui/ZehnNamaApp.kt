package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.ChapterReaderScreen
import com.example.ui.screens.HomeLibraryScreen
import com.example.ui.screens.QaMentorScreen
import com.example.ui.screens.ToolkitScreen
import com.example.ui.theme.ZehnNamaTheme
import com.example.ui.viewmodel.BookViewModel

private const val ROUTE_LIBRARY = "library"
private const val ROUTE_BOOKMARKS = "bookmarks"
private const val ROUTE_TOOLKIT = "toolkit"
private const val ROUTE_QA = "qa_mentor"
private const val ROUTE_READER = "reader/{chapterId}"

private data class TopTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topTabs = listOf(
    TopTab(
        route = ROUTE_LIBRARY,
        label = "Kitab",
        selectedIcon = Icons.AutoMirrored.Filled.MenuBook,
        unselectedIcon = Icons.AutoMirrored.Outlined.MenuBook,
        testTag = "nav_tab_kitab"
    ),
    TopTab(
        route = ROUTE_QA,
        label = "Sawal-Jawab",
        selectedIcon = Icons.Filled.Forum,
        unselectedIcon = Icons.Outlined.Forum,
        testTag = "nav_tab_sawal_jawab"
    ),
    TopTab(
        route = ROUTE_BOOKMARKS,
        label = "Nishaniyan",
        selectedIcon = Icons.Filled.Bookmarks,
        unselectedIcon = Icons.Outlined.Bookmarks,
        testTag = "nav_tab_nishaniyan"
    ),
    TopTab(
        route = ROUTE_TOOLKIT,
        label = "Auzar",
        selectedIcon = Icons.Filled.Psychology,
        unselectedIcon = Icons.Outlined.Psychology,
        testTag = "nav_tab_auzar"
    )
)

@Composable
fun ZehnNamaApp(
    viewModel: BookViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val isReaderRoute = currentDestination?.route == ROUTE_READER

    fun openChapter(chapterId: Int) {
        viewModel.markChapterOpened(chapterId)
        navController.navigate("reader/$chapterId") {
            launchSingleTop = true
        }
    }

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    ZehnNamaTheme(themeMode = uiState.readerTheme) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 680.dp && !isReaderRoute

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (!isReaderRoute && !useNavRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            topTabs.forEach { tab ->
                                val selected = currentDestination?.hierarchy?.any {
                                    it.route == tab.route
                                } == true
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
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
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
                    if (useNavRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.statusBarsPadding()
                        ) {
                            topTabs.forEach { tab ->
                                val selected = currentDestination?.hierarchy?.any {
                                    it.route == tab.route
                                } == true
                                NavigationRailItem(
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
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                    ),
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                        NavHost(
                            navController = navController,
                            startDestination = ROUTE_LIBRARY
                        ) {
                            composable(ROUTE_LIBRARY) {
                                HomeLibraryScreen(
                                    uiState = uiState,
                                    onOpenChapter = ::openChapter,
                                    onSelectCategory = viewModel::selectCategory,
                                    onSearchQueryChange = viewModel::updateSearchQuery,
                                    onToggleBookmark = viewModel::toggleBookmarkChapter
                                )
                            }

                            composable(ROUTE_QA) {
                                QaMentorScreen(
                                    uiState = uiState,
                                    onSaveApiKey = viewModel::saveApiKey,
                                    onTestAndSaveApiKey = viewModel::testAndSaveApiKey,
                                    onClearApiKey = viewModel::clearApiKey,
                                    onSendQuestion = viewModel::sendQaQuestion,
                                    onClearChat = viewModel::clearQaChat,
                                    onClearFocusedChapter = { viewModel.setQaFocusedChapter(null) },
                                    onOpenChapter = ::openChapter
                                )
                            }

                            composable(ROUTE_BOOKMARKS) {
                                BookmarksScreen(
                                    uiState = uiState,
                                    onOpenChapter = ::openChapter,
                                    onToggleBookmarkChapter = viewModel::toggleBookmarkChapter,
                                    onToggleSaveInsight = viewModel::toggleSaveInsight,
                                    onExploreBook = { navigateTopTab(ROUTE_LIBRARY) }
                                )
                            }

                            composable(ROUTE_TOOLKIT) {
                                ToolkitScreen(
                                    uiState = uiState,
                                    onAdvanceGrounding = viewModel::advanceGroundingStep,
                                    onResetGrounding = viewModel::resetGrounding,
                                    onSelectBias = viewModel::selectBias,
                                    onSetReaderTheme = viewModel::setReaderTheme,
                                    onSetReaderFontSize = viewModel::setReaderFontSize
                                )
                            }

                            composable(
                                route = ROUTE_READER,
                                arguments = listOf(
                                    navArgument("chapterId") { type = NavType.IntType }
                                )
                            ) { entry ->
                                val chapterId = entry.arguments?.getInt("chapterId") ?: 1
                                val chapter = viewModel.getChapterById(chapterId)
                                    ?: uiState.allChapters.first()

                                ChapterReaderScreen(
                                    chapter = chapter,
                                    totalChapters = uiState.allChapters.size,
                                    uiState = uiState,
                                    onBack = { navController.popBackStack() },
                                    onNavigateToChapter = { nextId ->
                                        viewModel.markChapterOpened(nextId)
                                        navController.navigate("reader/$nextId") {
                                            popUpTo(ROUTE_READER) { inclusive = true }
                                            launchSingleTop = true
                                        }
                                    },
                                    onToggleBookmark = viewModel::toggleBookmarkChapter,
                                    onToggleCompleted = viewModel::toggleCompletedChapter,
                                    onToggleSaveInsight = viewModel::toggleSaveInsight,
                                    onAnswerReflection = viewModel::answerReflection,
                                    onSetReaderTheme = viewModel::setReaderTheme,
                                    onSetReaderFontSize = viewModel::setReaderFontSize,
                                    onAskAboutChapter = { id ->
                                        viewModel.setQaFocusedChapter(id)
                                        navController.navigate(ROUTE_QA) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
