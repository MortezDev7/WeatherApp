package com.morteza.weather.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morteza.weather.repository.PressureRepository
import com.morteza.weather.repository.UvRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PressureViewModel @Inject constructor(private val repository: PressureRepository) :
    ViewModel() {
    var pressure by mutableStateOf<Double?>(null)
        private set


    init {
        fetchWeather()
    }

    private fun fetchWeather() {
        viewModelScope.launch {
            try {
                val response = repository.getPressure()
                pressure = response.current.pressure_msl
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

}