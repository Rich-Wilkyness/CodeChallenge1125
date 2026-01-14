package com.tc.myfitness

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun FitnessSummaryScreen(navController: NavController, item: FitnessUiState) {


    /*
    - Title: "Daily Summary"
- Exercise: <name>
- Duration: <minutes>
- Difficulty: <difficulty>
- Calories: <calculated value>
- Color-highlighted Calories:
  - Easy → Green
  - Medium → Orange
  - Hard → Red
- Include one button:
  - "Add Another Entry" → Navigate back to the form
     */
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            IconButton(onClick = { navController.navigateUp() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Go back"
                )
            }
        }
        Card(modifier = Modifier
            .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(15.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(item.exercise)
                Text("${ item.duration } minutes")
                Text(
                    text = item.difficulty.name,
                    color = item.difficulty.color
                )
                Text("${item.caloriesBurned} calories burned")
            }
        }
        Button(onClick = { navController.navigateUp() }) {
            Text("Add Another Entry")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FitnessSummaryPreview() {
    val item = FitnessUiState(
        id = "1",
        exercise = "Push-ups",
        duration = "2",
        difficulty = Difficulty.EASY
    )
    val navController = rememberNavController()
    FitnessSummaryScreen(navController, item)
}