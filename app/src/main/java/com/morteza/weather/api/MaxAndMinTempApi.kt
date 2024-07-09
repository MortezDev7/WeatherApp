package com.morteza.weather.api

import com.morteza.weather.models.maxMin.MaxAndMinModel
import retrofit2.http.GET
import retrofit2.http.Query

interface MaxAndMinTempApi {
    @GET("forecast")
    suspend fun getDailyWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("daily") daily: String,
        @Query("timezone") timezone: String = "auto"
    ): MaxAndMinModel
}
