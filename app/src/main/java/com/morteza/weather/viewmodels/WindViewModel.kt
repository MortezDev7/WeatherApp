package com.morteza.weather.viewmodels

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morteza.weather.repository.WindRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WindViewModel @Inject constructor(private val repository: WindRepository): ViewModel() {


    private val _state : MutableStateFlow<WeatherUIState> = MutableStateFlow(WeatherUIState())
    val state = _state.asStateFlow()

    var currentWeather by mutableStateOf<Double?>(null)
        private set

    init {
        fetchWeather()
        _state.update {
            it.copy(selectedDayIndex = 0)
        }
    }

    fun setSelectedIndex(index:Int){
        _state.update {
            it.copy(selectedDayIndex = index)
        }
    }

    private fun fetchWeather() {
        viewModelScope.launch {
            try {
                val response = repository.getWind()
                currentWeather = response.current.wind_speed_10m
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}