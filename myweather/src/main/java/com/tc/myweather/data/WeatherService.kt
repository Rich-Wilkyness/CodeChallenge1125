package com.tc.myweather.data

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherService {
    @GET("weather")
    suspend fun getWeather(@Query("city") city: String): Weather

    @GET("weather")
    suspend fun getAll(): List<Weather>
}