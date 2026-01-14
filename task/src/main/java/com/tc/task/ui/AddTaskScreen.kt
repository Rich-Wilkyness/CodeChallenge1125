package com.tc.task.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@Composable
fun AddTaskScreen(taskViewModel: TaskViewModel, navController: NavController) {

    // val for if there is an error
    val uiState by taskViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
    ) {

        Row() {
            Text("Add New Task")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row() {
            TextField(
                label = { Text("Task name") },
                value = uiState.name,
                onValueChange = { taskViewModel.updateName(it) },
                isError = uiState.nameError != null, // set this to a variable that can be updated based on validation
                supportingText = {
                    uiState.nameError?.let { msg ->
                        Text(msg)
                    }
                }
                )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row() {
            TextField(
                value = uiState.time,
                onValueChange = { taskViewModel.updateTime(it) },
                isError = uiState.timeError != null,
                label = { Text("Time in minutes") },
                supportingText = {
                    uiState.timeError?.let { msg ->
                        Text(msg)
                    }
                }
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row() {
            Button(
                onClick = {
                    if (taskViewModel.validate()){
                        navController.navigate("summary/${uiState.name}/${uiState.time}")
                    }
                }
            ) {
                Text("Save Task")
            }
        }
    }
}

/*
### UI Requirements
- Title text: “Add New Task”
- TextField: Task Name
- TextField: Estimated Time (minutes) → numeric only
- Button: “Save Task”

- Error message text (shown only if validation fails)

### Layout Rules:
- Use Column
- Add spacing using Spacer
- Align content neatly (padding required)
 */

@Preview(showBackground = true)
@Composable
private fun AddTaskPreview() {
    val taskViewModel = TaskViewModel()
    val navController = rememberNavController()
    AddTaskScreen(taskViewModel, navController)
}