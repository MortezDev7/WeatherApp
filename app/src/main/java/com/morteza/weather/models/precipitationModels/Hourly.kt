package com.morteza.weather.models.precipitationModels

data class Hourly(
    val cloud_cover: List<Int>,
    val rain: List<Double>,
    val snowfall: List<Double>,
    val time: List<String>
)