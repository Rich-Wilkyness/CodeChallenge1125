package com.tc.myfitness

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

enum class Difficulty(val color: Color, val multiplier: Int){
    EASY(color = Color.Green, 4),
    MEDIUM(color = Color(0xFFFFA500), 6),
    HARD(color = Color.Red, 8)
}

data class FitnessUiState(
    // UUID is a stable id better than using a hashcode
    val id: String = UUID.randomUUID().toString(),
    val exercise: String = "",
    val duration: String = "",
    val difficulty: Difficulty = Difficulty.EASY,
    val caloriesBurned: Int = 0,
    val exerciseError: String? = null,
    val durationError: String? = null,
    val isValid: Boolean = false
)

class FitnessViewModel: ViewModel() {

    private val _fitnessUiState = MutableStateFlow(FitnessUiState())
    val fitnessUiState: StateFlow<FitnessUiState> = _fitnessUiState

    fun updateExercise(newValue: String) {
        // update is used to update a single value
        _fitnessUiState.update { it.copy(exercise = newValue) }
        validate()
    }

    fun updateDuration(newValue: String) {
        _fitnessUiState.update { it.copy(duration = newValue) }
        validate()
    }

    fun updateDifficulty(newValue: Difficulty) {
        _fitnessUiState.update { it.copy(difficulty = newValue) }
        validate()
    }

    fun updateCaloriesBurned() {
        // Calories Burned = duration * difficultyMultiplier
        val newValue = _fitnessUiState.value.duration.toInt() * _fitnessUiState.value.difficulty.multiplier
        _fitnessUiState.update { it.copy(caloriesBurned = newValue)}
    }

    private fun validate(){
        val current = _fitnessUiState.value

        val exerciseError =
            if (current.exercise.isBlank()) "Exercise is required"
            else null

        val durationInt = current.duration.toIntOrNull()
        val durationError =
            when {
                durationInt == null -> "Duration must be a number"
                durationInt <= 0 -> "Duration must be greater than 0"
                else -> null
            }

        val isValid = exerciseError == null && durationError == null

        _fitnessUiState.update {
            it.copy(
                exerciseError = exerciseError,
                durationError = durationError,
                isValid = isValid
            )
        }
    }

    // -------------- LIST ------------------

    private val _fitnessList = MutableStateFlow<List<FitnessUiState>>(emptyList())
    val fitnessList: StateFlow<List<FitnessUiState>> = _fitnessList

    fun addExercise() {
        val current = _fitnessUiState.value
        if (!current.isValid) return
        // calculate calories burned
        updateCaloriesBurned()
        // use immutable list pattern instead of += for clarity
        _fitnessList.value = _fitnessList.value + current
        // reset input state
        _fitnessUiState.value = FitnessUiState()
    }

    fun deleteExercise(id: String) {
        // returns a list without the id passed in
        _fitnessList.update { list -> list.filterNot { it.id == id } }
    }

}