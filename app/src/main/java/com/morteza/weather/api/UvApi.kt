package com.morteza.weather.api

import com.morteza.weather.models.uvModels.UvModels
import retrofit2.http.GET
import retrofit2.http.Query

interface UvApi {
    @GET("forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("daily") daily: String = "uv_index_max",
        @Query("timezone") timezone: String = "auto"
    ): UvModels
}