package com.tc.task.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun SummaryScreen(taskViewModel: TaskViewModel, navController: NavController, taskName: String, time: String) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(15.dp)
            .fillMaxSize()
    ) {
        Row() {
            Text("Task Summary")
        }
        Row() {
            Text("Task name: $taskName")
        }
        Row() {
            Text("Estimated time: $time")
        }
        Row() {
            Button(
                onClick = { navController.navigateUp() }
            ) {
                Text("Back")
            }
        }
    }
}

/*
Title text: “Task Summary”
Display:
Task Name
Estimated Time
Button: “Back”

Navigation:
Back button should return to Add Task Screen
 */