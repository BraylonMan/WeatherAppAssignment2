package com.example.weatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.MainViewModel
import java.util.Collections.emptyList
import coil.compose.rememberAsyncImagePainter

@Composable
fun DailyForecast(mainViewModel: MainViewModel) {

    // Observe weather state from ViewModel
    val weather by mainViewModel.weather.collectAsState()

    // Guard: Show nothing if data is null
    val forecastDays = weather?.forecast?.forecastday ?: emptyList()


    if (forecastDays.isEmpty()) {
        Box (
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Loading...")
        }
        return
    }


    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
       items(forecastDays) { forecast ->
        Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = forecast.date,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = forecast.day.condition.text,
                            fontSize = 16.sp
                        )

                    Text(
                            text = "${forecast.day.avgtemp_c}°C",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }


                    Image(
                        painter = rememberAsyncImagePainter("https:${forecast.day.condition.icon}"),
                        contentDescription = forecast.day.condition.text,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(50.dp)
                    )
                }
            }
        }
    }
}