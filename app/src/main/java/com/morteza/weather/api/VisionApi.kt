package com.morteza.weather.api

import com.morteza.weather.models.visionModels.VisionModel
import retrofit2.http.GET
import retrofit2.http.Query

interface VisionApi {
    @GET("forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("minutely_15") minutely: String = "visibility",
        @Query("timezone") timezone: String = "auto"
    ): VisionModel
}