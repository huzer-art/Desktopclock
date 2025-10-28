package net.micode.desktopclock.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import net.micode.desktopclock.ui.screens.FocusScreen
import net.micode.desktopclock.ui.screens.MainScreen
import net.micode.desktopclock.ui.screens.SettingsScreen
import net.micode.desktopclock.ui.screens.StatsScreen
import net.micode.desktopclock.viewmodel.ClockViewModel
import net.micode.desktopclock.viewmodel.FocusViewModel
import net.micode.desktopclock.viewmodel.SettingsViewModel

/**
 * 导航路由定义
 */
sealed class Screen(val route: String) {
    object Main : Screen("main")
    object Settings : Screen("settings")
    object Focus : Screen("focus")
    object Stats : Screen("stats")
}

/**
 * 导航图
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    clockViewModel: ClockViewModel,
    settingsViewModel: SettingsViewModel,
    focusViewModel: FocusViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        // 主界面
        composable(Screen.Main.route) {
            MainScreen(
                viewModel = clockViewModel,
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                },
                onNavigateToFocus = {
                    navController.navigate(Screen.Focus.route)
                },
                onNavigateToStats = {
                    navController.navigate(Screen.Stats.route)
                }
            )
        }
        
        // 设置界面
        composable(Screen.Settings.route) {
            SettingsScreen(
                viewModel = settingsViewModel,
                onNavigateBack = {
                    clockViewModel.refreshSettings()
                    navController.popBackStack()
                }
            )
        }
        
        // 专注模式界面
        composable(Screen.Focus.route) {
            FocusScreen(
                viewModel = focusViewModel,
                clockViewModel = clockViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        // 统计界面
        composable(Screen.Stats.route) {
            StatsScreen(
                viewModel = focusViewModel,
                clockViewModel = clockViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

