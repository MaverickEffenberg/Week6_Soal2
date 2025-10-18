package com.maverick.week6_soal2.models

data class User(
    val name: String,
    val age: Int,
    val height: Int,
    val weight: Int,
    val friends: Int = 0,
    val workouts: Int = 0
)
