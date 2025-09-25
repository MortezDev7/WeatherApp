package com.morteza.weather.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morteza.weather.repository.TemperatureRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TemperatureViewModel @Inject constructor(private val repository: TemperatureRepository) :
    ViewModel() {


    var temperature by mutableStateOf<Double?>(null)
        private set

    var weekDailyTemperature by mutableStateOf<List<Double>>(listOf())
    var weekDailyTemperature1 by mutableStateOf<List<Double>>(listOf())
    var weekDailyTemperature2 by mutableStateOf<List<Double>>(listOf())
    var weekDailyTemperature3 by mutableStateOf<List<Double>>(listOf())
    var weekDailyTemperature4 by mutableStateOf<List<Double>>(listOf())
    var weekDailyTemperature5 by mutableStateOf<List<Double>>(listOf())
    var weekDailyTemperature6 by mutableStateOf<List<Double>>(listOf())


    init {
        fetchWeather()
        getWeekHourlyTemp()
    }

    private fun fetchWeather() {
        viewModelScope.launch {
            try {
                val response = repository.getTemperature()
                temperature = response.current.temperature_2m
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    private fun getWeekHourlyTemp() {
        viewModelScope.launch {
            try {
                val response = repository.getWeekHourlyTemp().hourly.temperature_2m
                weekDailyTemperature = response.take(24)
                weekDailyTemperature1 = response.drop(24).take(24)
                weekDailyTemperature2 = response.drop(48).take(24)
                weekDailyTemperature3 = response.drop(72).take(24)
                weekDailyTemperature4 = response.drop(96).take(24)
                weekDailyTemperature5 = response.drop(120).take(24)
                weekDailyTemperature6 = response.drop(144).take(24)
            } catch (e: Exception) {
                //dfhdfh
            }
//            0 -> weekDailyTemperature.subList(0, 23)
//            1 -> weekDailyTemperature.subList(24, 47)
//            2 -> weekDailyTemperature.subList(48, 70)
//            3 -> weekDailyTemperature.subList(71, 93)
//            4 -> weekDailyTemperature.subList(94, 117)
//            5 -> weekDailyTemperature.subList(118, 141)
//            6 -> weekDailyTemperature.subList(142, 165)
//            else -> emptyList()

        }
    }

}