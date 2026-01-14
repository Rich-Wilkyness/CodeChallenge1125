package com.tc.codechallenge1125

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tc.myfitness.FitnessNavHost
import com.tc.task.ui.TaskNavHost
import com.tc.users.ui.UserNavHost

sealed class AppDest(val route: String) {
    data object AppDashboard : AppDest("dashboard")
    data object FitnessActivity : AppDest("fitness")
    data object TaskActivity : AppDest("task")
    data object UserActivity : AppDest("user")
}

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: AppDest = AppDest.AppDashboard
) {
    NavHost(
        navController = navController,
        startDestination = startDestination.route
    ) {
        composable(AppDest.AppDashboard.route) {
            DashboardScreen(navController = navController)
        }
        composable(AppDest.FitnessActivity.route) {
            FitnessNavHost()
        }
        composable(AppDest.TaskActivity.route) {
            TaskNavHost()
        }
        composable(AppDest.UserActivity.route) {
            UserNavHost()
        }
    }
}