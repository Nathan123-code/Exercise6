package com.nathan.exercise6.ui.view.Soal2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nathan.exercise6.ui.model.soal2.User
import com.nathan.exercise6.ui.model.soal2.Workout
import com.nathan.exercise6.ui.viewmodel.SocialViewModel

@Composable
fun Soal1View(viewModel: SocialViewModel = viewModel()) {
    val profile by viewModel.mainProfile.collectAsState()
    val friendSuggestions by viewModel.friendSuggestions.collectAsState()
    val workouts by viewModel.workouts.collectAsState()
    val friendCount by viewModel.friendCount
    val workoutCount by viewModel.workoutCount

    // show first three items (no filtering)
    val recentFriends = friendSuggestions.take(3)
    val recentWorkouts = workouts.take(3)

    Scaffold(
        containerColor = Color.White
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                ProfileCard(profile, friendCount, workoutCount)
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Text(
                    text = "Recently Added",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(recentFriends) { friend ->
                        // interactive card so toggles update state
                        FriendSuggestionCard(friend = friend, onAddFriend = { f -> viewModel.addFriend(f) })
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Text(
                    text = "Recent Workouts",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    recentWorkouts.forEach { w ->
                        RecentWorkoutItem(workout = w, onToggle = { viewModel.toggleWorkout(it) })
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                Text(
                    text = "Friend Suggestion",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(friendSuggestions) { friend ->
                        FriendSuggestionCard(friend = friend, onAddFriend = { f -> viewModel.addFriend(f) })
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                WorkoutListSection(workouts) { workout ->
                    viewModel.toggleWorkout(workout)
                }
            }
        }
    }
}

@Composable
fun ProfileCard(profile: User, friendCount: Int, workoutCount: Int) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEAF6FF)),
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFDFF6FB)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Avatar",
                    tint = Color.Black,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = "${profile.name}, ${profile.age}", fontSize = 16.sp)
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = "${profile.height} cm / ${profile.weight} kg", color = Color.Gray, fontSize = 12.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color(0xFFFF8A65), modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = workoutCount.toString(), fontSize = 12.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Group, contentDescription = null, tint = Color(0xFF42A5F5), modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = friendCount.toString(), fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun FriendSuggestionCard(friend: User, onAddFriend: (User) -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE9F7FB)),
        modifier = Modifier
            .width(140.dp)
            .height(160.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFDFF6FB)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Avatar",
                    tint = Color.Black,
                    modifier = Modifier.size(32.dp)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = friend.name, fontSize = 14.sp)
                Text(text = "${friend.age} years old", color = Color.Gray, fontSize = 12.sp)
            }

            if (friend.isFriend) {
                Button(
                    onClick = { onAddFriend(friend) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B6B)),
                    modifier = Modifier.fillMaxWidth(0.9f)
                ) {
                    Text("Unfriend", color = Color.White)
                }
            } else {
                Button(
                    onClick = { onAddFriend(friend) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E90FF)),
                    modifier = Modifier.fillMaxWidth(0.9f)
                ) {
                    Text("Add Friend", color = Color.White)
                }
            }
        }
    }
}

@Composable
fun WorkoutListSection(
    workouts: List<Workout>,
    onToggle: (Workout) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        workouts.forEach { workout ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(88.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF98DC9B)),
                        contentAlignment = Alignment.Center
                    ) {
                        val icon: ImageVector = when (workout.category) {
                            "Flexibility" -> Icons.Default.SelfImprovement
                            "Cardio" -> Icons.Default.DirectionsRun
                            else -> Icons.Default.FitnessCenter
                        }
                        Icon(imageVector = icon, contentDescription = null, tint = Color.Black, modifier = Modifier.size(28.dp))
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = workout.name, fontSize = 15.sp, color = Color.Black)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = workout.category, color = Color.Gray, fontSize = 12.sp)
                    }

                    if (workout.isAdded) {
                        IconButton(
                            onClick = { onToggle(workout) },
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFFF6B6B))
                        ) {
                            Icon(imageVector = Icons.Default.Remove, contentDescription = "Remove", tint = Color.White)
                        }
                    } else {
                        IconButton(
                            onClick = { onToggle(workout) },
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF1E90FF))
                        ) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RecentFriendCard(friend: User) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE9F7FB)),
        modifier = Modifier
            .width(140.dp)
            .height(140.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFBEEAF8)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = Icons.Default.Person, contentDescription = "Avatar", tint = Color.Black, modifier = Modifier.size(32.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = friend.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(text = "${friend.age} years old", color = Color.Gray, fontSize = 12.sp)
        }
    }
}

@Composable
fun RecentWorkoutItem(workout: Workout, onToggle: (Workout) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(88.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF98DC9B)),
                contentAlignment = Alignment.Center
            ) {
                val icon = when (workout.category) {
                    "Flexibility" -> Icons.Default.SelfImprovement
                    "Cardio" -> Icons.Default.DirectionsRun
                    else -> Icons.Default.FitnessCenter
                }
                Icon(imageVector = icon, contentDescription = workout.category, tint = Color.Black, modifier = Modifier.size(28.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = workout.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(text = "${workout.category}", color = Color.Gray, fontSize = 12.sp)
            }

            if (workout.isAdded) {
                IconButton(
                    onClick = { onToggle(workout) },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFF6B6B))
                ) {
                    Icon(imageVector = Icons.Default.Remove, contentDescription = "Remove", tint = Color.White)
                }
            } else {
                IconButton(
                    onClick = { onToggle(workout) },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF1E90FF))
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = Color.White)
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun Soal1Preview() {
    Soal1View(viewModel = SocialViewModel())
}
