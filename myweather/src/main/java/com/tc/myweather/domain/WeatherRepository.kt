package com.tc.myweather.domain

import com.tc.myweather.data.Weather

// Domain-level abstraction over the data source
interface WeatherRepository {
    suspend fun getWeather(city: String): Weather
    suspend fun getAll(): List<Weather>
}