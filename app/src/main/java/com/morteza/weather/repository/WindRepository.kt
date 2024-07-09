package com.morteza.weather.repository

import com.morteza.weather.api.WindApi
import com.morteza.weather.models.windmodels.WindModel
import javax.inject.Inject

class WindRepository @Inject constructor(private val api: WindApi) {

    suspend fun getWind(): WindModel {
        return api.getWeather(latitude = 32.8663, longitude = 59.2211)

    }
}