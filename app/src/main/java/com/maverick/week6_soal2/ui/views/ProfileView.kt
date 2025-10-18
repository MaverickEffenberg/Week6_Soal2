package com.maverick.week6_soal2.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maverick.week6_soal2.models.Workout

@Composable
fun ProfileScreen(
    profileVM: ProfileViewModel,
    workoutVM: WorkoutViewModel,
    friendsVM: FriendsViewModel // ✅ Added parameter
) {
    val user = profileVM.user

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Profile", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))

        Spacer(Modifier.height(12.dp))

        // Profile card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFDCE6F8))
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(color = Color(0xFFADCCF1), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(32.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("${user.name}, ${user.age}", style = MaterialTheme.typography.titleMedium)
                    Text("${user.height} cm / ${user.weight} kg", fontSize = 13.sp, color = Color.DarkGray)
                    Spacer(Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Whatshot, contentDescription = null)
                        Text(" ${user.workouts}", color = Color.Gray)
                        Spacer(Modifier.width(12.dp))
                        Icon(Icons.Default.Group, contentDescription = null)
                        Text(" ${user.friends}", color = Color.Gray)
                    }
                }
            }
        }

        Spacer(Modifier.height(18.dp))
        Text("Recently Added", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        val recentFriends = friendsVM.recentAdded()
        if (recentFriends.isEmpty()) {
            Text("No Friends yet.", modifier = Modifier.padding(vertical = 12.dp), color = Color.Gray)
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                recentFriends.forEach { f ->
                    Card(
                        modifier = Modifier.size(width = 150.dp, height = 120.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE6F2FA))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize(), // 👈 important
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(34.dp))
                            Spacer(Modifier.height(8.dp))
                            Text(f.name)
                            Text("${f.age} years old", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(18.dp))
        Text("Recent Workouts", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        val recentWorkouts: List<Workout> = workoutVM.recentWorkouts()
        if (recentWorkouts.isEmpty()) {
            Text("No Workouts yet.", modifier = Modifier.padding(vertical = 12.dp), color = Color.Gray)
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                recentWorkouts.forEach { w ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFDFF4E4))
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(color = Color(0xFFC2E5C1), shape = CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(w.icon, contentDescription = null, modifier = Modifier.size(28.dp))
                            }
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(w.title, style = MaterialTheme.typography.bodyLarge)
                                Text("${w.calories} Cals", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
