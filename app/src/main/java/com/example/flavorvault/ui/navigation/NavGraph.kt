package com.example.flavorvault.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.flavorvault.ui.screens.landing.LandingScreen
import com.example.flavorvault.ui.screens.auth.AuthScreen
import com.example.flavorvault.ui.screens.detail.DetailScreen
import com.example.flavorvault.ui.screens.profile.ProfileScreen

object Routes {
    const val LANDING = "landing"
    const val AUTH = "auth"
    // Changed to "details" to match your crash log request: details/53322
    const val DETAIL = "details/{recipeId}"
    const val PROFILE = "profile"

    fun detail(recipeId: String) = "details/$recipeId"
}

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Routes.LANDING
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.LANDING) {
            LandingScreen(navController = navController)
        }

        composable(Routes.AUTH) {
            AuthScreen(navController = navController)
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.StringType
                    nullable = false
                }
            )
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId") ?: ""
            DetailScreen(
                navController = navController,
                recipeId = recipeId
            )
        }

        composable(Routes.PROFILE) {
            ProfileScreen(navController = navController)
        }
    }
}