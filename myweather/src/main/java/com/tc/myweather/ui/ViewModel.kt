package com.tc.myweather.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tc.myweather.data.RetrofitInstance
import com.tc.myweather.data.Weather
import com.tc.myweather.data.WeatherRepositoryImpl
import com.tc.myweather.domain.WeatherUsecase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/*
In practice, many apps use:
- data class pattern for simple or detail screens.
- sealed class pattern for list / search / complex flows where you want strict state modeling.
 */

/*
DATA CLASS
- Pros
  - Simple to declare and use.
  - Easy to update with copy(...).
  - Plays nicely with StateFlow / LiveData and Compose.
  - Good when:
    - States are not strictly exclusive, or
    - You always need multiple pieces at once (e.g. isLoading overlay while still showing the previous product).
- Cons
  - Nullability can blur meaning:
    - Is product == null because it is still loading, or because of an error, or because it's truly empty?
  - Easy to accidentally show inconsistent combinations, e.g. isLoading = false, product = null, error = null.
  - As the screen grows, this class tends to accumulate more and more nullable fields.
- Use when
  - UI is simple, and the possible states are not strongly exclusive.
  - You want to keep previous data while loading or on error.
  - You are prototyping or building a small screen with low complexity.
 */


/*
SEALED CLASS
- Pros
  - States are mutually exclusive and explicit: Loading vs Success vs Error vs Empty.
  - Compiler helps you: when(uiState) must handle all cases, so you cannot forget a state.
  - No nullable mess; each state class contains exactly the data needed.
  - Scales better the more complex the states and transitions are.
- Cons
  - Slightly more boilerplate to declare.
  - Sometimes you need to repeat fields across states (e.g. Error that still needs to show partial data).
  - Handling incremental changes (like updating just a flag) is less straightforward than copy(...) on a single data class.
- Use when
  - The screen has clear, exclusive states (loading, success, error, empty).
  - You want strong type safety and exhaustive when checks.
  - State logic is getting complex or error-prone with many nullable fields.


Use object when the state has no data and only one instance makes sense.
- e.g. Loading, Empty, Idle, Unauthorized
- has no fields
- one instance -> no two loading objects

Use data class when the state needs data.
- e.g. Success that returns data, error with message, loaded but with filters, page
- automatically has copy, equals, hashCode, toString
- convenient: state.copy(page = state.page + 1, items = state.items + newItems)

Use a regular class when you need behavior or custom logic and data class is not appropriate.
- e.g.
  - invariants in init{}
  - custom equality or toString
  - Internal mutable details you do not want in equals/copy

```kotlin
sealed class AuthUiState {
    class Expired(val reason: String, val expiresAt: Long) : AuthUiState() {
        val isCritical: Boolean get() = reason == "SECURITY"

        fun toUserMessage(): String = "Session expired: $reason"
    }
}
```


 */

sealed class WeatherUiState() {
    object Loading: WeatherUiState()
    data class Success(
        val weather: Weather
    ): WeatherUiState()
    data class Error(
        val error: String
    ): WeatherUiState()
}

sealed class WeatherListUiState() {
    object Loading: WeatherListUiState()
    data class Success(
        val weatherList: List<Weather>
    ): WeatherListUiState()
    data class Error(
        val message: String
    ): WeatherListUiState()
    object Empty: WeatherListUiState()
}


class MyViewModel: ViewModel() {

    // good single place to change -> if we move to DI or change usecase
    private val weatherUsecase = WeatherUsecase(
        WeatherRepositoryImpl(RetrofitInstance.weatherService)
    )

    private val _weatherUiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val weatherUiState: StateFlow<WeatherUiState> = _weatherUiState


    var weatherListUiState = MutableStateFlow<WeatherListUiState>(WeatherListUiState.Loading)
        private set

    init {
        loadWeather("Atlanta")
        loadWeatherList()
    }

    private fun loadWeather(city: String) {
        _weatherUiState.value = WeatherUiState.Loading
        viewModelScope.launch {
            try {
                val result = weatherUsecase.getWeatherForCity(city = city)
                _weatherUiState.value = WeatherUiState.Success(result)
            } catch (e: Exception) {
                _weatherUiState.value = WeatherUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }

    private fun loadWeatherList() {
        weatherListUiState.value = WeatherListUiState.Loading
        viewModelScope.launch {
            try {
                val result = weatherUsecase.getAllWeather()
                weatherListUiState.value =
                    if (result.isEmpty()) WeatherListUiState.Empty
                     else WeatherListUiState.Success(result)

            } catch (e: Exception) {
                weatherListUiState.value = WeatherListUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}