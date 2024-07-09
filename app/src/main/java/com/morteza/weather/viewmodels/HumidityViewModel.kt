package com.morteza.weather.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morteza.weather.repository.HumidityRepository
import com.morteza.weather.repository.WindRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HumidityViewModel @Inject constructor(private val repository: HumidityRepository) :
    ViewModel() {
    var currentWeather by mutableStateOf<Int?>(null)
        private set

    init {
        fetchWeather()
    }

    private fun fetchWeather() {
        viewModelScope.launch {
            try {
                val response = repository.getTemperature()
                currentWeather = response.current.relative_humidity_2m
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}