package com.example.fittrack.navigation

sealed class Screen(val route: String) {

    object Splash : Screen("splash")
    object Home : Screen("home")
    object BMI : Screen("bmi")
    object Workout : Screen("workout")
    object Water : Screen("water")
    object Progress : Screen("progress")
}