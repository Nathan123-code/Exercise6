package com.nathan.exercise6.ui.viewmodel
//punya nathan

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.nathan.exercise6.ui.model.soal2.User
import com.nathan.exercise6.ui.model.soal2.Workout
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SocialViewModel : ViewModel() {

    private val _mainProfile = MutableStateFlow(
        User("Jamier Tanuwijaya", 21, 170, 65)
    )
    val mainProfile: StateFlow<User> = _mainProfile.asStateFlow()

    private val _friendSuggestions = MutableStateFlow(
        listOf(
            User("Evan M.", 29),
            User("Tanjung D.", 21),
            User("Rudi Tabuti", 25),
            User("Budi Doremi", 30)
        )
    )
    val friendSuggestions: StateFlow<List<User>> = _friendSuggestions.asStateFlow()

    private val _workouts = MutableStateFlow(
        listOf(
            Workout("Morning Yoga", "Flexibility"),
            Workout("Cardio Blast", "Cardio"),
            Workout("Strength Training", "Strength"),
            Workout("Evening Run", "Cardio")
        )
    )
    val workouts: StateFlow<List<Workout>> = _workouts.asStateFlow()

    // initialize counts from current data
    val friendCount = mutableStateOf(_friendSuggestions.value.count { it.isFriend })
    val workoutCount = mutableStateOf(_workouts.value.count { it.isAdded })

    // toggle friend state; increment or decrement counter accordingly
    fun addFriend(friend: User) {
        var becameFriend = false
        var becameUnfriend = false

        _friendSuggestions.update { currentList ->
            currentList.map {
                if (it == friend) {
                    val newIsFriend = !it.isFriend
                    if (newIsFriend) becameFriend = true else becameUnfriend = true
                    it.copy(isFriend = newIsFriend)
                } else {
                    it
                }
            }
        }

        if (becameFriend) friendCount.value++
        if (becameUnfriend) friendCount.value--
    }

    fun addWorkout(workout: Workout) {
        val newWorkout = workout.copy(isAdded = true)
        _workouts.update { currentList ->
            currentList + newWorkout
        }
        workoutCount.value = _workouts.value.count { it.isAdded }
    }

    fun toggleWorkout(workout: Workout) {
        var toggled = false
        _workouts.update { currentList ->
            currentList.map {
                if (it == workout) {
                    toggled = true
                    it.copy(isAdded = !it.isAdded)
                } else {
                    it
                }
            }
        }

        if (!toggled) {
            _workouts.update { currentList -> currentList + workout.copy(isAdded = true) }
        }
        workoutCount.value = _workouts.value.count { it.isAdded }
    }
}
