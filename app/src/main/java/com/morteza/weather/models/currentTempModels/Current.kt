package com.morteza.weather.models.currentTempModels

data class Current(
    val interval: Int,
    val temperature_2m: Double,
    val time: String
)