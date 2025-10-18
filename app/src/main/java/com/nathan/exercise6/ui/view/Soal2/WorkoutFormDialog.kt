package com.nathan.exercise6.ui.view.Soal2
//punya nathan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nathan.exercise6.ui.model.soal2.Workout

@Composable
fun WorkoutFormDialog(
    onDismiss: () -> Unit,
    onSave: (Workout) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var calories by remember { mutableStateOf("") }
    var selectedIcon by remember { mutableStateOf(-1) }
    val icons = listOf(
        Icons.Filled.LocalFireDepartment,
        Icons.Default.FitnessCenter,
        Icons.Default.Favorite,
        Icons.Default.Star,
        Icons.Default.SelfImprovement
    )
    val types = listOf("Cardio", "Strength", "Flexibility")

    AlertDialog(
        onDismissRequest = {}, // prevent outside dismissal; cancel button only
        title = { Text("Add Workout") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Workout Title") }
                )
                Spacer(modifier = Modifier.width(8.dp))
                // simple type selector (acts like dropdown)
                Row {
                    types.forEach { t ->
                        val enabled = type != t
                        Button(
                            onClick = { type = t },
                            enabled = true,
                        ) {
                            Text(t)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedTextField(
                    value = calories,
                    onValueChange = { calories = it },
                    label = { Text("Calories Burned") }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Row {
                    icons.forEachIndexed { index, icon ->
                        IconButton(onClick = { selectedIcon = index }) {
                            Icon(icon, contentDescription = null, modifier = Modifier.size(32.dp))
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(Workout(title, type)) },
                enabled = title.isNotBlank() && type.isNotBlank() && calories.isNotBlank() && selectedIcon != -1
            ) {
                Text("Save Workout")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
