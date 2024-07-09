package com.morteza.weather.repository

import com.morteza.weather.api.TemperatureApi
import com.morteza.weather.models.currentTempModels.CurrentTemp
import com.morteza.weather.models.temperaturemodels.test.WeekHourlyTemp
import javax.inject.Inject

class TemperatureRepository @Inject constructor(private val api: TemperatureApi) {

    suspend fun getTemperature(): CurrentTemp {
        return api.getTemperature(latitude = 32.8663, longitude = 59.2211)

    }


  suspend fun getWeekHourlyTemp() : WeekHourlyTemp{
      return api.getHourlyWeek(latitude = 32.8663, longitude = 59.2211)
  }

}