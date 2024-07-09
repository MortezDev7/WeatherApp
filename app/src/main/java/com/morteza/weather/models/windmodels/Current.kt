package com.morteza.weather.models.windmodels

data class Current(
    val interval: Int,
    val time: String,
    val wind_speed_10m: Double
)