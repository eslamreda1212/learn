package com.example.game.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.game.presentation.gamedetails.GameDetailsScreen
import com.example.game.presentation.gameslist.GamesListScreen

object Routes {
    const val GamesList = "games_list"
    const val GameDetails = "game_details"
}

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.GamesList,
        modifier = modifier
    ) {
        composable(Routes.GamesList) {
            GamesListScreen(
                onGameClick = { gameId ->
                    navController.navigate("${Routes.GameDetails}/$gameId")
                },
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme
            )
        }

        composable(
            route = "${Routes.GameDetails}/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            GameDetailsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
