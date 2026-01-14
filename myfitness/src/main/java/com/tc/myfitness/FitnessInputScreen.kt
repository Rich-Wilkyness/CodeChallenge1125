package com.tc.myfitness

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitnessInputScreen(viewModel: FitnessViewModel, navController: NavController){
    val uiState by viewModel.fitnessUiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // exercise name
        Row() {
            OutlinedTextField(
                value = uiState.exercise,
                onValueChange = { viewModel.updateExercise(it) },
                isError = uiState.exerciseError != null,
                label = { Text("Exercise name") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        // duration - way to make only numbers? or should i make it a drop down?
        Row() {
            OutlinedTextField(
                value = uiState.duration,
                onValueChange = { viewModel.updateDuration(it) },
                isError = uiState.durationError != null,
                label = { Text("Durration in minutes") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
        }

        DifficultyDropdown(
            uiState.difficulty,
            { difficulty -> viewModel.updateDifficulty(difficulty) }
            )

        Row() {
            Button(
                onClick = { viewModel.addExercise() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add exercise")
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        val uiListState by viewModel.fitnessList.collectAsStateWithLifecycle()

        ShowList(uiListState, navController, viewModel)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DifficultyDropdown(
    selected: Difficulty,
    onSelected: (Difficulty) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selected.name,
            onValueChange = { /* read-only */ },
            readOnly = true,
            label = { Text("Difficulty") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(
                    type = MenuAnchorType.PrimaryNotEditable,
                    enabled = true
                )  // important for proper anchoring/click handling
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            Difficulty.entries.forEach { difficulty ->
                DropdownMenuItem(
                    text = { Text(difficulty.name) },
                    onClick = {
                        onSelected(difficulty)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun ShowList(uiListState: List<FitnessUiState>, navController: NavController, viewModel: FitnessViewModel) {
    LazyColumn(
        modifier = Modifier
            .padding(15.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        items(
            items = uiListState,
            key = { it.id },
        ) { entry ->
            if (uiListState.isNotEmpty()) {
                Card(
                    onClick = {
                        navController.navigate("summary/${entry.id}") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Text(entry.exercise)
                        IconButton(onClick = { viewModel.deleteExercise(entry.id) }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Delete exercise"
                            )
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun FitnessInputPreview() {
    val viewModel = FitnessViewModel()
    val navController = rememberNavController()
    FitnessInputScreen(viewModel, navController)
}