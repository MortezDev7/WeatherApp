package com.morteza.weather.api

import com.morteza.weather.models.pressureModels.PressureModel
import retrofit2.http.GET
import retrofit2.http.Query

interface PressureApi {
    @GET("forecast")
    suspend fun getPressure(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "pressure_msl",
        @Query("timezone") timezone: String = "auto"
    ): PressureModel
}