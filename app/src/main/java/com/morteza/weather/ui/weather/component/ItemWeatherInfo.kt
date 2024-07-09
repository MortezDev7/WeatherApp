package com.morteza.weather.ui.weather.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.morteza.weather.R
import com.morteza.weather.ui.weather.utils.WeatherBackground
import com.morteza.weather.ui.weather.utils.WeatherDataProvider
import com.morteza.weather.viewmodels.HumidityViewModel
import com.morteza.weather.viewmodels.PressureViewModel
import com.morteza.weather.viewmodels.UvViewModel
import com.morteza.weather.viewmodels.VisionViewModel
import com.morteza.weather.viewmodels.WindViewModel
import dagger.hilt.android.lifecycle.HiltViewModel

@Composable
fun ItemWeatherInfo(colorBackground: Color, windViewModel: WindViewModel = hiltViewModel()
                    ,humidityViewModel: HumidityViewModel = hiltViewModel(),
                    visionViewModel: VisionViewModel = hiltViewModel(),
                    uvViewModel: UvViewModel = hiltViewModel(),
                    pressureViewModel: PressureViewModel = hiltViewModel(),
) {
    val wind = windViewModel.currentWeather
    val humidity = humidityViewModel.currentWeather
    val vision = visionViewModel.visibility
    val uv = uvViewModel.uvIndexMax
    val pressure = pressureViewModel.pressure
    Card(
        colors = CardDefaults.cardColors(containerColor = colorBackground.copy(alpha = 0.25f), contentColor = Color.Black

        )

    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start,
        ) {
            ItemWeather(
                value = "$wind km",
                icon = R.mipmap.wind
            )
            Spacer(modifier = Modifier.height(10.dp))
            ItemWeather(
                value = "${humidity.toString()}%",
                icon = R.mipmap.humidity
            )
            Spacer(modifier = Modifier.height(10.dp))
            ItemWeather(
                value = uv.toString(),
                icon = R.mipmap.ultraviolet
            )
            Spacer(modifier = Modifier.height(10.dp))
            ItemWeather(
                value ="$vision m",
                icon = R.mipmap.eye
            )
            Spacer(modifier = Modifier.height(10.dp))
            ItemWeather(
                value = "$pressure mBar",
                icon = R.mipmap.gauge
            )
        }
    }
}

@Composable
fun ItemWeather(modifier: Modifier = Modifier, value: String, icon: Int) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painterResource(id = icon),
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Normal)
        )
    }
}
