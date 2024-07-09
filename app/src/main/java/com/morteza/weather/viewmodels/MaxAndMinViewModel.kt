package com.morteza.weather.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.morteza.weather.repository.MaxAndMinRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MaxAndMinViewModel @Inject constructor(private val repository: MaxAndMinRepository):
ViewModel() {

    var maxTemperature by mutableStateOf<List<Double>>(listOf())
        private set

    var listMaxTemperature by mutableStateOf<List<Double>>(listOf())


    var minTemperature by mutableStateOf<List<Double>>(listOf())
        private set

    init {
        getMax()
        getMin()
    }

    private fun getMax() {
        viewModelScope.launch {
            try {
                val response = repository.getTemperature()
                maxTemperature = response.daily.temperature_2m_max
                listMaxTemperature = response.daily.temperature_2m_max
            } catch (e: Exception) {
//
            }
        }
    }

    private fun getMin() {
        viewModelScope.launch {
            try {
                val response = repository.getTemperature()
                minTemperature = response.daily.temperature_2m_min
            } catch (e: Exception) {
//
            }
        }
    }

}