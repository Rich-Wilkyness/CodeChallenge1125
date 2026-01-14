package com.tc.task.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

sealed class TaskDest(
    val route: String
) {
    data object AddTask : TaskDest("addTask")
    data object Summary : TaskDest("summary/{taskName}/{time}") {
        fun createRoute(taskName: String, time: String) = "summary/$taskName/$time"
    }
}

@Composable
fun TaskNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = TaskDest.AddTask.route
) {

    // initialize view model
    val taskViewModel: TaskViewModel = viewModel()


    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(route = TaskDest.AddTask.route) {
            AddTaskScreen(taskViewModel, navController)
        }
        composable(
            route = TaskDest.Summary.route,
            // this option is here if we don't want to pass with the view model
            arguments = listOf(
                navArgument("taskName") { type = NavType.StringType },
                navArgument("time") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val taskName = backStackEntry.arguments?.getString("taskName") ?: ""
            val time = backStackEntry.arguments?.getString("time") ?: ""
            SummaryScreen(taskViewModel, navController, taskName, time)
        }
    }

}
