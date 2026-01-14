package com.tc.myweather.data

import com.google.gson.annotations.SerializedName

data class Weather (
    @SerializedName("Id")
    val id: String,
    @SerializedName("City")
    val city: String,
    @SerializedName("State")
    val state: String,
    @SerializedName("Temp")
    val temp: Int,
    @SerializedName("Weather")
    val weather: String,
    @SerializedName("Timestamp")
    val timestamp: String
)