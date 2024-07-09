package com.morteza.weather.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morteza.weather.repository.UvRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UvViewModel @Inject constructor(private val repository: UvRepository): ViewModel() {
    var uvIndexMax by mutableStateOf<Double?>(null)
        private set


    init {
        fetchWeather()
    }

    private fun fetchWeather() {
        viewModelScope.launch {
            try {
                val response = repository.getTemperature()
                uvIndexMax = response.daily.uv_index_max.max()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

}