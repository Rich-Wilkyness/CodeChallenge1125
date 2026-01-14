package com.tc.users.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel


sealed class UserDest(val route: String) {
    data object UsersList : UserDest("users")
}


@Composable
fun UserNavHost(
    navController: NavHostController = rememberNavController(),
    startDest: UserDest = UserDest.UsersList
) {

    // hiltViewModel requires a dependency for hilt-compose-navigation
    val userViewModel: UserViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = startDest.route
    ) {
        composable(route = UserDest.UsersList.route) {
             UsersListScreen(userViewModel = userViewModel, navController = navController)
        }
    }
}