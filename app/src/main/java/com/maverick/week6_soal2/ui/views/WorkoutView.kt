package com.maverick.week6_soal2.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DirectionsRun
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.RemoveCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.maverick.week6_soal2.models.Workout
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.ui.text.font.FontWeight

@Composable
fun WorkoutsScreen(workoutVM: WorkoutViewModel, profileVM: ProfileViewModel) {
    var showForm by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Column {
            Text("Workouts", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
            Spacer(Modifier.height(12.dp))

            if (workoutVM.workouts.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No Workouts Found", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(workoutVM.workouts) { w ->
                        WorkoutRow(
                            workout = w,
                            isToggled = workoutVM.toggled.value.contains(w.title)
                        ) {
                            workoutVM.removeWorkout(w.title)
                            profileVM.decrementWorkouts(1)
                        }
                    }
                }
            }

        }

        FloatingActionButton(
            onClick = { showForm = true },
            containerColor = Color(0xFF4A90E2),
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(18.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add Workout",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }

    }

    if (showForm) {
        AddWorkoutDialog(
            onDismiss = { showForm = false },
            onSave = { workout ->
                workoutVM.addWorkout(workout)
                profileVM.incrementWorkouts(1)
                showForm = false
            }
        )
    }
}

@Composable
private fun WorkoutRow(workout: Workout, isToggled: Boolean, onRemove: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFDFF4E4))) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(54.dp).background(color = Color(0xFFC2E5C1), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(workout.icon, contentDescription = null, modifier = Modifier.size(28.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(workout.title, style = MaterialTheme.typography.bodyLarge)
                    Text("${workout.calories} Cals", color = Color.Gray, fontSize = 13.sp)
                    Text(workout.category, color = Color.Gray, fontSize = 12.sp)
                }
            }

            IconButton(onClick = onRemove) {
                Icon(Icons.Default.RemoveCircle, contentDescription = "Remove", tint = Color.Red)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddWorkoutDialog(onDismiss: () -> Unit, onSave: (Workout) -> Unit) {
    var title by remember { mutableStateOf(TextFieldValue("")) }
    var type by remember { mutableStateOf("") }
    var calories by remember { mutableStateOf("") }
    var selectedIcon by remember { mutableStateOf(Icons.Rounded.DirectionsRun) }

    val iconChoices = listOf(
        Icons.Rounded.DirectionsRun,
        Icons.Filled.Favorite,
        Icons.Filled.FlashOn,
        Icons.Filled.DirectionsWalk
    )

    val canSave = title.text.isNotBlank() && type.isNotBlank() && calories.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        title = { Text("Add Workout", style = MaterialTheme.typography.titleMedium) },
        containerColor = Color.White,
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Workout Title
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("Workout Title", style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(4.dp))
                    OutlinedTextField(
                        value = title,
                        onValueChange = { if (it.text.length <= 30) title = it },
                        placeholder = { Text("e.g. Morning Run", color = Color.Gray) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "${title.text.length}/30",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray,
                        modifier = Modifier.align(Alignment.End)
                    )
                }

                // Type
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("Type", style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(4.dp))
                    OutlinedTextField(
                        value = type,
                        onValueChange = {
                            if (it.length <= 20) type = it
                        },
                        placeholder = { Text("e.g. Cardio, Strength", color = Color.Gray) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "${type.length}/20",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray,
                        modifier = Modifier.align(Alignment.End)
                    )
                }

                // Calories Burned
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("Calories Burned", style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(4.dp))
                    OutlinedTextField(
                        value = calories,
                        onValueChange = { input ->
                            val filtered = input.filter { c -> c.isDigit() }
                            if (filtered.length <= 5) calories = filtered
                        },
                        placeholder = { Text("e.g. 200", color = Color.Gray) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "${calories.length}/4",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray,
                        modifier = Modifier.align(Alignment.End)
                    )
                }

                // 🧩 Choose Icon
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("Choose Icon", style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(6.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        iconChoices.forEach { ic ->
                            IconButton(
                                onClick = { selectedIcon = ic },
                                modifier = Modifier
                                    .size(60.dp)
                                    .background(
                                        if (selectedIcon == ic) Color(0xFFDDEEEE)
                                        else Color(0xFFF5F5F5),
                                        shape = RoundedCornerShape(10.dp)
                                    )
                            ) {
                                Icon(ic, contentDescription = null, tint = Color.Black)
                            }
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                // ✅ Buttons
                Button(
                    onClick = {
                        val cal = calories.toIntOrNull() ?: 0
                        onSave(
                            Workout(
                                title = title.text.trim(),
                                category = type,
                                calories = cal,
                                icon = selectedIcon
                            )
                        )
                    },
                    enabled = canSave,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Save Workout", color = Color.White)
                }

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF4C4C)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Cancel", color = Color.White)
                }
            }
        }
    )
}
