package com.tc.myweather.data

import com.tc.myweather.domain.WeatherRepository

// Repository implementation: talks to the network layer (WeatherService)
class WeatherRepositoryImpl(
    private val service: WeatherService
) : WeatherRepository {

    override suspend fun getWeather(city: String) = service.getWeather(city)

//    override suspend fun getAll(): List<Weather> = service.getAll()

    override suspend fun getAll(): List<Weather> {
        return service.getAll()
    }
}