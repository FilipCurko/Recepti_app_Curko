package com.curko.receptiapp.curko.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.curko.receptiapp.ReceptiApplication
import com.curko.receptiapp.curko.ui.screens.AddEditReceptScreen
import com.curko.receptiapp.curko.ui.screens.ReceptDetailScreen
import com.curko.receptiapp.curko.ui.screens.ReceptListScreen
import com.curko.receptiapp.curko.viewmodel.AddEditReceptViewModelFactory
import com.curko.receptiapp.curko.viewmodel.ReceptDetailViewModelFactory
import com.curko.receptiapp.curko.viewmodel.ReceptListViewModelFactory

@Composable
fun AppNavigation(application: ReceptiApplication) {
    val navController = rememberNavController()
    val receptRepository = application.receptRepository

    NavHost(navController = navController, startDestination = ScreenRoutes.ReceptList.route) {
        composable(ScreenRoutes.ReceptList.route) {
            ReceptListScreen(
                navController = navController,
                viewModel = viewModel(
                    factory = ReceptListViewModelFactory(receptRepository)
                )
            )
        }
        composable(ScreenRoutes.AddRecept.route) {
            AddEditReceptScreen(
                navController = navController,
                viewModel = viewModel(
                    factory = AddEditReceptViewModelFactory(receptRepository)
                )
            )
        }
        composable(
            route = ScreenRoutes.EditRecept.route,
            arguments = listOf(navArgument("receptId") { type = NavType.LongType })
        ) { backStackEntry ->
            val receptId = backStackEntry.arguments?.getLong("receptId")
            AddEditReceptScreen(
                navController = navController,
                viewModel = viewModel(
                    factory = AddEditReceptViewModelFactory(receptRepository)
                ),
                receptId = receptId
            )
        }
        composable(
            route = ScreenRoutes.ReceptDetail.route,
            arguments = listOf(navArgument("receptId") { type = NavType.LongType })
        ) { backStackEntry ->
            val receptId = backStackEntry.arguments?.getLong("receptId")
            requireNotNull(receptId) { "receptId parameter missing." }
            ReceptDetailScreen(
                navController = navController,
                viewModel = viewModel(
                    factory = ReceptDetailViewModelFactory(receptRepository)
                ),
                receptId = receptId
            )
        }
    }
}