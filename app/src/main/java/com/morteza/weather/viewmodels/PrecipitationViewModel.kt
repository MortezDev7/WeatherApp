package com.morteza.weather.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morteza.weather.repository.PrecipitationRepository
import com.morteza.weather.ui.weather.utils.WeatherIcon
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PrecipitationViewModel @Inject constructor(private val repository: PrecipitationRepository) :
    ViewModel() {

    var currentRain by mutableStateOf<List<Double>>(listOf())
    var currentRain1 by mutableStateOf<List<Double>>(listOf())
    var currentRain2 by mutableStateOf<List<Double>>(listOf())
    var currentRain3 by mutableStateOf<List<Double>>(listOf())
    var currentRain4 by mutableStateOf<List<Double>>(listOf())
    var currentRain5 by mutableStateOf<List<Double>>(listOf())
    var currentRain6 by mutableStateOf<List<Double>>(listOf())

    var currentSnow by mutableStateOf<List<Double>>(listOf())
    var currentSnow1 by mutableStateOf<List<Double>>(listOf())
    var currentSnow2 by mutableStateOf<List<Double>>(listOf())
    var currentSnow3 by mutableStateOf<List<Double>>(listOf())
    var currentSnow4 by mutableStateOf<List<Double>>(listOf())
    var currentSnow5 by mutableStateOf<List<Double>>(listOf())
    var currentSnow6 by mutableStateOf<List<Double>>(listOf())

    var currentCloud by mutableStateOf<List<Int>>(listOf())
    var currentCloud1 by mutableStateOf<List<Int>>(listOf())
    var currentCloud2 by mutableStateOf<List<Int>>(listOf())
    var currentCloud3 by mutableStateOf<List<Int>>(listOf())
    var currentCloud4 by mutableStateOf<List<Int>>(listOf())
    var currentCloud5 by mutableStateOf<List<Int>>(listOf())
    var currentCloud6 by mutableStateOf<List<Int>>(listOf())

    var dailySnow by mutableStateOf<List<Double>>(listOf())
    var dailyRain by mutableStateOf<List<Double>>(listOf())

    init {
        getDailyWeather()
        fetchWeather()
    }

    private fun fetchWeather() {
        viewModelScope.launch {
            try {
                val responseRain = repository.getPrecipitation()
                currentRain = responseRain.hourly.rain.take(24)
                currentRain1 = responseRain.hourly.rain.drop(24).take(24)
                currentRain2 = responseRain.hourly.rain.drop(48).take(24)
                currentRain3 = responseRain.hourly.rain.drop(72).take(24)
                currentRain4 = responseRain.hourly.rain.drop(96).take(24)
                currentRain5 = responseRain.hourly.rain.drop(120).take(24)
                currentRain6 = responseRain.hourly.rain.drop(144).take(24)

                currentSnow = responseRain.hourly.snowfall.take(24)
                currentSnow1 = responseRain.hourly.snowfall.drop(24).take(24)
                currentSnow2 = responseRain.hourly.snowfall.drop(48).take(24)
                currentSnow3 = responseRain.hourly.snowfall.drop(72).take(24)
                currentSnow4 = responseRain.hourly.snowfall.drop(96).take(24)
                currentSnow5 = responseRain.hourly.snowfall.drop(120).take(24)
                currentSnow6 = responseRain.hourly.snowfall.drop(144).take(24)

                currentCloud = responseRain.hourly.cloud_cover.take(24)
                currentCloud1 = responseRain.hourly.cloud_cover.drop(24).take(24)
                currentCloud2 = responseRain.hourly.cloud_cover.drop(48).take(24)
                currentCloud3 = responseRain.hourly.cloud_cover.drop(72).take(24)
                currentCloud4 = responseRain.hourly.cloud_cover.drop(96).take(24)
                currentCloud5 = responseRain.hourly.cloud_cover.drop(120).take(24)
                currentCloud6 = responseRain.hourly.cloud_cover.drop(144).take(24)
            } catch (e: Exception) {
                // Handle error
                e.printStackTrace()
            }
        }
    }

   private fun getDailyWeather(){
        viewModelScope.launch {
            val response = repository.getDailyPrec()
            dailyRain = response.daily.rain_sum
            dailySnow = response.daily.snowfall_sum
        }
    }
}