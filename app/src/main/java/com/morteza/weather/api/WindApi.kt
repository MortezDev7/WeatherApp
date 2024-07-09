package com.morteza.weather.api

import com.morteza.weather.models.windmodels.WindModel
import retrofit2.http.GET
import retrofit2.http.Query

interface WindApi {
    @GET("forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "wind_speed_10m",
        @Query("timezone") timezone: String = "auto"
    ): WindModel
}