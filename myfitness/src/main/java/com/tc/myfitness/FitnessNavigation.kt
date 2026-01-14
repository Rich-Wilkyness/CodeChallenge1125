package com.tc.myfitness

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

sealed class FitnessDest(val route: String){
    data object FitnessInput : FitnessDest("input")
    data object FitnessSummary : FitnessDest("summary/{id}") {
        fun createRoute(id: String) = "summary/$id"
    }
}


@Composable
fun FitnessNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: FitnessDest = FitnessDest.FitnessInput
){

    val fitnessViewModel: FitnessViewModel = viewModel()
    val fitnessList by fitnessViewModel.fitnessList.collectAsState()

    NavHost(
        navController = navController,
        startDestination = startDestination.route
    ) {
        composable(FitnessDest.FitnessInput.route) {
            FitnessInputScreen(
                viewModel = fitnessViewModel,
                navController = navController
            )
        }
        composable(
            route = FitnessDest.FitnessSummary.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType})
        ) { backStackEntry: NavBackStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            val item = remember(id, fitnessList) {
                fitnessList.find { it.id == id }
            }

            if (item != null) {
                FitnessSummaryScreen(
                    navController = navController,
                    item = item
                )
            } else {
                // handle this
            }
        }
    }
}