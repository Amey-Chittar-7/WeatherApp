package com.example.weatherapp.api

data class WeatherResponse(
    val name: String,
    val main: Main,
    val weather: List<Weather>
)

data class Main(
    val temp: Float,
    val humidity: Int,
    val wind: Int
)

data class Weather(
    val description: String,
)
