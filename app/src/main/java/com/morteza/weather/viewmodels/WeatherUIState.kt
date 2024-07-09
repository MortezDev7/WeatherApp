package com.morteza.weather.viewmodels

data class WeatherUIState(
    val selectedDayIndex : Int = 0,
    val dayTemp : List<Double> = listOf(),
)