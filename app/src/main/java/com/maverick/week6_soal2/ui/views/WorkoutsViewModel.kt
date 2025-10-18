package com.maverick.week6_soal2.ui.views

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.DirectionsRun
import com.maverick.week6_soal2.models.Workout

class WorkoutViewModel : ViewModel() {
    // initial workouts that mirror the examples
    private val _workouts = mutableStateListOf(
        Workout("Morning Run", "Cardio", 450, Icons.Rounded.DirectionsRun),
        Workout("Push Workout", "Strength", 452, Icons.Default.FitnessCenter),
        Workout("Basketball", "Sport", 500, Icons.Default.SportsBasketball)
    )
    val workouts: List<Workout> = _workouts

    // set of selected/toggled workouts (title used as id)
    val toggled = mutableStateOf(setOf<String>())

    fun toggleWorkout(title: String) {
        val current = toggled.value.toMutableSet()
        if (current.contains(title)) current.remove(title) else current.add(title)
        toggled.value = current
    }

    fun addWorkout(workout: Workout) {
        _workouts.add(0, workout) // add to top so it appears in recent
    }

    fun removeWorkout(title: String) {
        _workouts.removeAll { it.title == title }
        // ensure toggled state cleaned
        val current = toggled.value.toMutableSet()
        current.remove(title)
        toggled.value = current
    }

    fun recentWorkouts(): List<Workout> = _workouts.take(3)
}
