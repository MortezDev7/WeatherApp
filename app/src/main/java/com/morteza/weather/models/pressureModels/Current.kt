package com.morteza.weather.models.pressureModels

data class Current(
    val interval: Int,
    val pressure_msl: Double,
    val time: String
)