package com.nathan.exercise6.ui.route
//punya nathan, ini buat soal 2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nathan.exercise6.ui.viewmodel.SocialViewModel
import com.nathan.exercise6.ui.view.Soal2.FriendsPage
import com.nathan.exercise6.ui.view.Soal2.WorkoutFormDialog
import com.nathan.exercise6.ui.view.Soal2.WorkoutsPageView
import com.nathan.exercise6.ui.view.Soal2.Soal1View

enum class MainPage(
    val label: String,
    val icon: ImageVector
) {
    Profile("Profile", Icons.Default.Person),
    Workouts("Workouts", Icons.Default.DirectionsRun),
    Friends("Friends", Icons.Default.Group)
}

@Composable
fun AppRouting(viewModel: SocialViewModel = viewModel()) {
    var selectedPage by remember { mutableStateOf(MainPage.Profile) }
    var showWorkoutForm by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                MainPage.values().forEach { page ->
                    NavigationBarItem(
                        selected = selectedPage == page,
                        onClick = { selectedPage = page },
                        icon = { Icon(page.icon, contentDescription = page.label) },
                        label = { Text(page.label) }
                    )
                }
            }
        },
        floatingActionButton = {
            if (selectedPage == MainPage.Workouts) {
                FloatingActionButton(onClick = { showWorkoutForm = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add Workout")
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedPage) {
                MainPage.Profile -> Soal1View(viewModel)
                MainPage.Workouts -> WorkoutsPageView(
                    viewModel = viewModel,
                    showWorkoutForm = showWorkoutForm,
                    onFormDismiss = { showWorkoutForm = false }
                )
                MainPage.Friends -> FriendsPage(viewModel)
            }

            if (showWorkoutForm) {
                WorkoutFormDialog(
                    onDismiss = { showWorkoutForm = false },
                    onSave = { workout ->
                        viewModel.addWorkout(workout)
                        showWorkoutForm = false
                    }
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun AppRoutingPreview() {
    AppRouting()
}
