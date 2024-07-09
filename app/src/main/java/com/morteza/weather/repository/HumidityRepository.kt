package com.morteza.weather.repository

import com.morteza.weather.api.HumidityApi
import com.morteza.weather.models.humidityModels.HumidityModel
import javax.inject.Inject

class HumidityRepository @Inject constructor(private val api: HumidityApi) {

    suspend fun getTemperature(): HumidityModel {
        return api.getWeather(latitude = 32.8663, longitude = 59.2211)

    }
}