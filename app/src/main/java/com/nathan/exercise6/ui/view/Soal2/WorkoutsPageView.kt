package com.nathan.exercise6.ui.view.Soal2
//punya nathan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nathan.exercise6.ui.model.soal2.Workout
import com.nathan.exercise6.ui.viewmodel.SocialViewModel

@Composable
fun WorkoutsPageView(
    viewModel: SocialViewModel,
    showWorkoutForm: Boolean,
    onFormDismiss: () -> Unit
) {
    val workouts by viewModel.workouts.collectAsState()
    // show only workouts that are marked as added
    val visibleWorkouts = workouts.filter { it.isAdded }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Workouts", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(12.dp))

        if (visibleWorkouts.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Text("No Workouts Found", fontSize = 14.sp, color = Color.Gray)
            }
            return@Column
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(visibleWorkouts) { workout ->
                WorkoutCard(workout = workout, onRemove = { viewModel.toggleWorkout(workout) })
            }
        }
    }
}

@Composable
fun WorkoutCard(workout: Workout, onRemove: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF98DC9B)),
                contentAlignment = Alignment.Center
            ) {
                val icon = when (workout.category) {
                    "Flexibility" -> Icons.Default.SelfImprovement
                    "Cardio" -> Icons.Default.DirectionsRun
                    else -> Icons.Default.FitnessCenter
                }
                Icon(imageVector = icon, contentDescription = workout.category, tint = Color.Black, modifier = Modifier.size(36.dp))
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = workout.name, fontSize = 16.sp, color = Color.Black)
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = workout.category, color = Color.Gray, fontSize = 12.sp)
            }

            IconButton(
                onClick = onRemove,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFF6B6B)),
            ) {
                Icon(imageVector = Icons.Default.Remove, contentDescription = "Remove", tint = Color.White)
            }
        }
    }
}
