package com.morteza.weather.models.precipitationModels.daily

data class Daily(
    val rain_sum: List<Double>,
    val snowfall_sum: List<Double>,
    val time: List<String>
)