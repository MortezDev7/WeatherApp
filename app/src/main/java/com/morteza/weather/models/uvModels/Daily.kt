package com.morteza.weather.models.uvModels

data class Daily(
    val time: List<String>,
    val uv_index_max: List<Double>
)