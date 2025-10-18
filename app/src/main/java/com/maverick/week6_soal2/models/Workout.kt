package com.maverick.week6_soal2.models

import androidx.compose.ui.graphics.vector.ImageVector

data class Workout(
    val title: String,
    val category: String,
    val calories: Int,
    val icon: ImageVector
)
