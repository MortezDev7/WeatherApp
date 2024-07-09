package com.morteza.weather.api

import com.morteza.weather.models.precipitationModels.PrecipitationModels
import com.morteza.weather.models.precipitationModels.daily.DailyPrec
import retrofit2.http.GET
import retrofit2.http.Query

interface PrecipitationApi {
    @GET("forecast")
    suspend fun getForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("hourly") hourly: String,
        @Query("timezone") timezone: String
    ): PrecipitationModels

    @GET("forecast")
    suspend fun getDailyForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("daily") daily: String,
        @Query("timezone") timezone: String
    ): DailyPrec
}