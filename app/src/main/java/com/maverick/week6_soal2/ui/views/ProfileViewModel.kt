package com.maverick.week6_soal2.ui.views

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.maverick.week6_soal2.models.User

class ProfileViewModel : ViewModel() {
    // start with the user shown in your mockup
    var user by mutableStateOf(
        User(name = "Jamier Tanuwijaya", age = 21, height = 170, weight = 65, friends = 0, workouts = 0)
    )
        private set

    // Called by other viewmodels (MainActivity wires them together)
    fun incrementFriends(count: Int = 1) {
        user = user.copy(friends = user.friends + count)
    }

    fun decrementFriends(count: Int = 1) {
        user = user.copy(friends = (user.friends - count).coerceAtLeast(0))
    }

    fun incrementWorkouts(count: Int = 1) {
        user = user.copy(workouts = user.workouts + count)
    }

    fun decrementWorkouts(count: Int = 1) {
        user = user.copy(workouts = (user.workouts - count).coerceAtLeast(0))
    }
}
