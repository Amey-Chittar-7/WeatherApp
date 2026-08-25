package com.example.weatherapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.api.Constant
import com.example.weatherapp.api.NetworkResponse

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen() {

    val viewModel: WeatherViewModel  = viewModel()
    val weatherData by viewModel.weatherData.collectAsState()
    var cityName by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Weather App") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = cityName,
                onValueChange = { cityName = it },
                label = { Text("Enter city name") },
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    viewModel.getWeatherData(
                        city = cityName,
                        apiKey = Constant.apiKey
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = cityName.isNotBlank()
            ) {
                Text("Get Weather")
            }

            Spacer(modifier = Modifier.height(32.dp))

            when (val state = weatherData) {

                is NetworkResponse.Idle -> {
                    // Do nothing or show initial message
                }

                is NetworkResponse.Loading -> {
                    CircularProgressIndicator()
                }

                is NetworkResponse.Success -> {
                    val weather = state.data

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "City: ${weather.name}"
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "${weather.main.temp}°C"
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = weather.weather.get(0).description
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                WeatherDetail(
                                    title = "Humidity",
                                    value = "${weather.main.temp}%"
                                )

                                WeatherDetail(
                                    title = "Wind",
                                    value = "${weather.main.wind} km/h"
                                )
                            }
                        }
                    }
                }

                is NetworkResponse.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
fun WeatherDetail(title: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title)
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
