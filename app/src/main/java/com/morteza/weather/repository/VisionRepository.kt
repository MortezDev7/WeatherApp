package com.morteza.weather.repository

import com.morteza.weather.api.VisionApi
import com.morteza.weather.models.visionModels.VisionModel
import javax.inject.Inject

class VisionRepository @Inject constructor(private val api: VisionApi) {

    suspend fun getWind(): VisionModel {
        return api.getWeather(latitude = 32.8663, longitude = 59.2211)

    }
}