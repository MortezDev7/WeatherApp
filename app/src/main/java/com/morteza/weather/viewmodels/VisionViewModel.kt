package com.morteza.weather.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morteza.weather.repository.VisionRepository
import com.morteza.weather.repository.WindRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VisionViewModel @Inject constructor(private val repository: VisionRepository): ViewModel() {
    var visibility by mutableStateOf<Double?>(null)
        private set

    init {
        fetchWeather()
    }

    private fun fetchWeather() {
        viewModelScope.launch {
            try {
                val response = repository.getWind()
                visibility = response.minutely_15.visibility.max()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}