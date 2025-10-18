package com.maverick.week6_soal2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.maverick.week6_soal2.ui.views.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Properly obtain ViewModels tied to this Activity
            val profileVM: ProfileViewModel = viewModel()
            val workoutVM: WorkoutViewModel = viewModel()
            val friendsVM: FriendsViewModel = viewModel()

            MainScreen(
                profileVM = profileVM,
                workoutVM = workoutVM,
                friendsVM = friendsVM
            )
        }
    }
}

@Composable
fun MainScreen(
    profileVM: ProfileViewModel,
    workoutVM: WorkoutViewModel,
    friendsVM: FriendsViewModel
) {
    var selectedTab by remember { mutableStateOf("profile") }

    Scaffold(
        bottomBar = {
            BottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        },
        containerColor = Color.White
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                "profile" -> ProfileScreen(
                    profileVM = profileVM,
                    workoutVM = workoutVM,
                    friendsVM = friendsVM
                )
                "workouts" -> WorkoutsScreen(
                    workoutVM = workoutVM,
                    profileVM = profileVM
                )
                "friends" -> FriendsScreen(
                    friendsVM = friendsVM,
                    profileVM = profileVM
                )
            }
        }
    }
}

@Composable
fun BottomBar(selectedTab: String, onTabSelected: (String) -> Unit) {
    Surface(
        color = Color(0xFFF9F9F9),
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(vertical = 10.dp)
                .fillMaxWidth()
        ) {
            BottomNavItem(
                icon = Icons.Default.Person,
                label = "Profile",
                selected = selectedTab == "profile",
                onClick = { onTabSelected("profile") }
            )
            BottomNavItem(
                icon = Icons.Default.LocalFireDepartment,
                label = "Workouts",
                selected = selectedTab == "workouts",
                onClick = { onTabSelected("workouts") }
            )
            BottomNavItem(
                icon = Icons.Default.Groups,
                label = "Friends",
                selected = selectedTab == "friends",
                onClick = { onTabSelected("friends") }
            )
        }
    }
}

@Composable
fun BottomNavItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val color = if (selected) Color(0xFF4A90E2) else Color.Black
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(26.dp)
        )
        Text(
            text = label,
            color = color,
            style = MaterialTheme.typography.labelSmall
        )
    }
}
