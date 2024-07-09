package com.morteza.weather.ui.weather.weater_widget

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.morteza.weather.ui.screens.WeatherIcon
import com.morteza.weather.ui.screens.WeatherTemperatureBox
import com.morteza.weather.ui.weather.utils.Weather

@Composable
fun WeatherWidgetScreen(
    modifier: Modifier = Modifier,
    onNavigateWeatherScreen: () -> Unit,
) {
    Card(modifier = modifier) {
        ItemWeather(onNavigateWeatherScreen)
    }
}

@Composable
fun ItemWeather(
    onNavigateWeatherScreen: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .clickable { onNavigateWeatherScreen() },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        WeatherIcon(
            modifier = Modifier.size(160.dp),
            weatherIcon = Weather.MostlyClear,
        )

        Box {
            WeatherTemperatureBox(
                currentWeather = Weather.MostlyClear,
            )
        }
    }
}