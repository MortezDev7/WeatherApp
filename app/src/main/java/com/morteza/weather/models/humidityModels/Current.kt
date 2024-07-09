package com.morteza.weather.models.humidityModels

data class Current(
    val interval: Int,
    val relative_humidity_2m: Int,
    val time: String
)