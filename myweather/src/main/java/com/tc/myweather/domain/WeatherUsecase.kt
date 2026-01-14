package com.tc.myweather.domain

import com.tc.myweather.data.Weather

// Use case: application/business logic built on top of the repository
class WeatherUsecase(
    private val repository: WeatherRepository
) {
    // Get weather for a single city
//    suspend fun getWeatherForCity(city: String): Weather {
//        return repository.getWeather(city)
//    }

    // Get weather for all cities
    suspend fun getAllWeather(): List<Weather> {
        return repository.getAll()
    }

    suspend fun getWeatherForCity(city: String) = repository.getWeather(city)
}