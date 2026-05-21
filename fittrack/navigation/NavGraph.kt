package com.example.fittrack.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.example.fittrack.ui.screen.*

@Composable
fun NavGraph(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {

        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        composable(Screen.BMI.route) {
            BMIScreen(navController)
        }

        composable(Screen.Workout.route) {
            WorkoutScreen(navController)
        }

        composable(Screen.Water.route) {
            WaterTrackerScreen(navController)
        }

        composable(Screen.Progress.route) {
            ProgressScreen(navController)
        }
    }
}