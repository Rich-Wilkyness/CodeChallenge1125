package com.tc.myweather.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WeatherScreen(viewModel: MyViewModel, modifier: Modifier) {

    val weatherUiState by viewModel.weatherUiState.collectAsState()
    val weatherListUiState by viewModel.weatherListUiState.collectAsState()

    Column(modifier = modifier.padding(16.dp)) {
        when (weatherUiState) {
            is WeatherUiState.Loading -> {
                Text("Loading weather...")
            }
            is WeatherUiState.Error -> {
                val error = (weatherUiState as WeatherUiState.Error).error
                Text(text = "Error: $error")
            }
            is WeatherUiState.Success -> {
                val w = (weatherUiState as WeatherUiState.Success).weather
                Text("City: ${w.city}")
                Text("State: ${w.state}")
                Text("Temp: ${w.temp}")
                Text("Weather: ${w.weather}")
                Text("Timestamp: ${w.timestamp}")
            }
        }
    }

    Column(modifier = modifier.padding(16.dp)) {
        when (weatherListUiState) {
            is WeatherListUiState.Loading -> {
                Text("Weather list is loading")
            }
            is WeatherListUiState.Error -> {
                val error = (weatherListUiState as WeatherListUiState.Error).message
                Text(text = "Error: $error")
            }
            is WeatherListUiState.Empty -> {
                Text("No weather data available")
            }
            is WeatherListUiState.Success -> {
                val list = (weatherListUiState as WeatherListUiState.Success).weatherList
                LazyColumn {
                    items(items = list) { weather ->
                        Text("City: ${weather.city}")
                        Text("State: ${weather.state}")
                        Text("Temp: ${weather.temp}")
                        Text("Weather: ${weather.weather}")
                        Text("Timestamp: ${weather.timestamp}")
                    }
                }
            }
        }
    }
}