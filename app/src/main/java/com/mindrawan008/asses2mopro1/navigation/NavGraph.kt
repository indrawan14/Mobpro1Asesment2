package com.mindrawan008.asses2mopro1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mindrawan008.asses2mopro1.ui.screen.DetailScreen
import com.mindrawan008.asses2mopro1.ui.screen.MainScreen

@Composable
fun SetupNavGraph(
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(Screen.Home.route) {
            MainScreen(navController)
        }

        composable(Screen.FormBaru.route) {
            DetailScreen(navController)
        }

        composable(
            route = Screen.FormUbah.route,
            arguments = listOf(
                navArgument(KEY_ID) {
                    type = NavType.LongType
                }
            )
        ) {

            val id = it.arguments?.getLong(KEY_ID)

            DetailScreen(
                navController = navController,
                id = id
            )
        }
    }
}