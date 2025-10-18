package com.maverick.week6_soal2.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Profile : Screen("profile", "Profile", Icons.Default.Home)
    object Workouts : Screen("workouts", "Workouts", Icons.Default.FitnessCenter)
    object Friends : Screen("friends", "Friends", Icons.Default.Group)
}

val bottomScreens = listOf(Screen.Profile, Screen.Workouts, Screen.Friends)
