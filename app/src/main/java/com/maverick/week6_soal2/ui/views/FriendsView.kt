package com.maverick.week6_soal2.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun FriendsScreen(friendsVM: FriendsViewModel, profileVM: ProfileViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Friends", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
        Spacer(Modifier.height(12.dp))

        // grid-like layout two columns
        val rows = friendsVM.suggestions.chunked(2)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            rows.forEach { pair ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    pair.forEach { friend ->
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(200.dp), // or any fixed height you like
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE6F2FA))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .background(color = Color(0xFFD1ECFF), shape = CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(34.dp))
                                }

                                Spacer(Modifier.height(8.dp))
                                Text(friend.name)
                                Text("${friend.age} years old", color = Color.Gray)
                                Spacer(Modifier.height(8.dp))

                                val isAdded = friendsVM.isAdded(friend.name)
                                Button(
                                    onClick = {
                                        if (isAdded) {
                                            friendsVM.unfriend(friend.name)
                                            profileVM.decrementFriends(1)
                                        } else {
                                            friendsVM.addFriend(friend.name)
                                            profileVM.incrementFriends(1)
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isAdded) Color(0xFFFF6B6B) else Color(0xFF4FA8FF)
                                    )
                                ) {
                                    Text(if (isAdded) "Unfriend" else "Add Friend")
                                }
                            }
                        }

                    }
                    // if odd number of items keep space
                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
