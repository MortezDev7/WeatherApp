package com.morteza.weather.api

import com.morteza.weather.models.humidityModels.HumidityModel
import retrofit2.http.GET
import retrofit2.http.Query

interface HumidityApi {
    @GET("forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "relative_humidity_2m"
    ): HumidityModel
}