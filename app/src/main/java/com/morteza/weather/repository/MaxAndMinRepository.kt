package com.morteza.weather.repository

import com.morteza.weather.api.MaxAndMinTempApi
import com.morteza.weather.models.maxMin.MaxAndMinModel
import javax.inject.Inject

class MaxAndMinRepository @Inject constructor(private val api: MaxAndMinTempApi) {

    suspend fun getTemperature(): MaxAndMinModel {
        return api.getDailyWeather(latitude = 32.8663, longitude = 59.2211,"temperature_2m_max,temperature_2m_min")

    }

}