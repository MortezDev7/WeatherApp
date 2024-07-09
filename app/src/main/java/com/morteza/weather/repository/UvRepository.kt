package com.morteza.weather.repository

import com.morteza.weather.api.UvApi
import com.morteza.weather.models.uvModels.UvModels
import javax.inject.Inject

class UvRepository @Inject constructor(private val api: UvApi) {

    suspend fun getTemperature(): UvModels {
        return api.getWeather(latitude = 32.8663, longitude = 59.2211)

    }


}