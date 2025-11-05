package com.example.weatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.weatherapp.MainViewModel

@Composable
fun CurrentWeather(mainViewModel: MainViewModel) {

    val weather by mainViewModel.weather.collectAsState()

    // Get current weather data from API response
    val currentWeather = weather?.current
    val location = weather?.location

    if (currentWeather != null && location != null) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = rememberAsyncImagePainter("https:${currentWeather.condition.icon}"),
                contentDescription = currentWeather.condition.text,
                modifier = Modifier.size(120.dp)
            )

            Text(
                text = location.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(text = "Today's forecast: ${currentWeather.condition.text}")

            Text(
                text = "${currentWeather.temp_c}°C",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}