package com.morteza.weather.repository

import com.morteza.weather.api.PrecipitationApi
import com.morteza.weather.models.precipitationModels.PrecipitationModels
import com.morteza.weather.models.precipitationModels.daily.DailyPrec
import javax.inject.Inject

class PrecipitationRepository @Inject constructor(private val api: PrecipitationApi) {

    suspend fun getPrecipitation(): PrecipitationModels {
        return api.getForecast(
            latitude = 32.8663,
            longitude = 59.2211,
            hourly = "rain,snowfall,cloud_cover",
            timezone = "auto"
        )
    }

    suspend fun getDailyPrec():DailyPrec{
        return api.getDailyForecast(    latitude = 32.8663,
            longitude = 59.2211,
            daily = "rain_sum,snowfall_sum",
            timezone = "auto")
    }
}