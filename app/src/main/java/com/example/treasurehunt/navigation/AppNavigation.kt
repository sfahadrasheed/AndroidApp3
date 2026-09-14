package com.example.treasurehunt.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.treasurehunt.screens.CompletionScreen
import com.example.treasurehunt.screens.HomeScreen
import com.example.treasurehunt.screens.HuntScreen
import com.example.treasurehunt.viewmodel.TreasureHuntViewModel
import com.example.treasurehunt.viewmodel.TreasureHuntViewModelFactory

/**
 * Defines the navigation routes used by the Treasure Hunt app.
 */
object Routes {

    const val HOME = "home"
    const val HUNT = "hunt"
    const val COMPLETION = "completion"
}

/**
 * Controls navigation between the main app screens.
 */
@Composable
fun AppNavigation(
    navController: NavHostController,
    context: Context
) {

    // Creates the shared Treasure Hunt ViewModel.
    val treasureHuntViewModel: TreasureHuntViewModel = viewModel(
        factory = TreasureHuntViewModelFactory(context)
    )

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        /*
         * Home screen.
         */
        composable(Routes.HOME) {

            HomeScreen(
                onStartHunt = {

                    // Start a fresh hunt.
                    treasureHuntViewModel.restartHunt()

                    navController.navigate(Routes.HUNT)
                }
            )
        }

        /*
         * Treasure Hunt screen.
         */
        composable(Routes.HUNT) {

            HuntScreen(
                viewModel = treasureHuntViewModel,
                onHuntCompleted = {

                    navController.navigate(Routes.COMPLETION)
                }
            )
        }

        /*
         * Completion screen.
         */
        composable(Routes.COMPLETION) {

            CompletionScreen(
                onRestart = {

                    treasureHuntViewModel.restartHunt()

                    navController.navigate(Routes.HOME) {

                        popUpTo(Routes.HOME) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}