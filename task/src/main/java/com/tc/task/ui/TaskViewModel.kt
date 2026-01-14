package com.tc.task.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


data class Task(
    val name: String = "",
    val time: String = "",
    val nameError: String? = null,
    val timeError: String? = null,
)



class TaskViewModel(): ViewModel() {

    private val _uiState = MutableStateFlow<Task>(Task())
    val uiState: StateFlow<Task> = _uiState.asStateFlow()


    fun updateName(name: String) {
        val nameError = validateName(name)
        _uiState.value = _uiState.value.copy(
            name = name,
            nameError = nameError
        )
    }

    fun updateTime(time: String) {
        val timeError = validateTime(time)
        _uiState.value = _uiState.value.copy(
            time = time,
            timeError = timeError
        )
    }

    private fun validateName(name: String): String? {
        if (name.isEmpty()) return "Name cannot be empty"
        else return null
    }

    private fun validateTime(time: String): String? {
        // check is a number
        val timeValid = time.toIntOrNull()
        // check number is positive
        val timeError =
            when {
                timeValid == null -> "Must be a number"
                timeValid < 0 -> "Must be a positive number"
                else -> null
            }
        return timeError
    }

    fun validate(): Boolean {
        val current = _uiState.value
        val nameError = validateName(current.name)
        val timeError = validateTime(current.time)
        val isValid = nameError == null && timeError == null
        _uiState.value = current.copy(
            nameError = nameError,
            timeError = timeError
        )
        return isValid
    }
    /*
- Task Name cannot be empty
- Time must be a positive number

- If validation fails:
  - Show error message in red
  - Do not navigate
- If validation passes:
  - Navigate to Screen 2
     */
}