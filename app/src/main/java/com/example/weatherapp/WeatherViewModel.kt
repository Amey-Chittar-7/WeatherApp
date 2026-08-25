package com.example.weatherapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.api.NetworkResponse
import com.example.weatherapp.api.WeatherResponse
import com.example.weatherapp.api.WeatherApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val _weatherData = MutableStateFlow<NetworkResponse<WeatherResponse>>(NetworkResponse.Idle)
    val weatherData: StateFlow<NetworkResponse<WeatherResponse>> = _weatherData
    private val weatherApi = WeatherApi.create()

    fun getWeatherData(city: String, apiKey: String) {
        viewModelScope.launch {

            _weatherData.value = NetworkResponse.Loading

            try {
                val response = weatherApi.getWeather(city, apiKey)
                _weatherData.value = NetworkResponse.Success(response)
            } catch (e: Exception) {
                _weatherData.value = NetworkResponse.Error(
                    message = e.message ?: "Something went wrong"
                )
            }
        }
    }

}
