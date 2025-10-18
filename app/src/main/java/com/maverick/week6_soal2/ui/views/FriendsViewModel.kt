package com.maverick.week6_soal2.ui.views

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.maverick.week6_soal2.models.User

class FriendsViewModel : ViewModel() {
    // friend suggestions (dummy data similar to your screenshots)
    val suggestions = listOf(
        User("Evan M.", 29, 175, 72),
        User("Tanjung D.", 21, 160, 55),
        User("Alex J.", 24, 170, 68),
        User("Maria L.", 21, 160, 50),
        User("John D.", 26, 180, 73),
        User("Sophia T.", 23, 165, 55)
    )

    // maintain a list of added friends names for quick checks
    private val _added = mutableStateListOf<String>()
    val added: List<String> = _added

    fun isAdded(name: String): Boolean = _added.contains(name)

    fun addFriend(name: String) {
        if (!_added.contains(name)) _added.add(name)
    }

    fun unfriend(name: String) {
        _added.remove(name)
    }

    // helper to return the most recently added friends (max 3)
    fun recentAdded(): List<User> {
        // map back to suggestions to get age etc.
        return _added.reversed().mapNotNull { name ->
            suggestions.find { it.name == name }
        }.take(3)
    }
}
