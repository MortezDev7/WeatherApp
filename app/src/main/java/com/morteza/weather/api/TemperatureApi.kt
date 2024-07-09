package com.morteza.weather.api

import com.morteza.weather.models.currentTempModels.CurrentTemp
import com.morteza.weather.models.temperaturemodels.test.WeekHourlyTemp
import retrofit2.http.GET
import retrofit2.http.Query


interface TemperatureApi {
    @GET("forecast")
    suspend fun getTemperature(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m"
    ): CurrentTemp

    @GET("forecast")
    suspend fun getHourlyWeek(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("hourly") hourly: String = "temperature_2m",
        @Query("timezone") timezone: String = "auto"
    ): WeekHourlyTemp



}