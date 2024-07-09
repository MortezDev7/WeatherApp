package com.morteza.weather.repository

import com.morteza.weather.api.PressureApi
import com.morteza.weather.models.pressureModels.PressureModel
import javax.inject.Inject

class PressureRepository @Inject constructor(private val api: PressureApi) {

    suspend fun getPressure(): PressureModel {
        return api.getPressure(latitude = 32.8663, longitude = 59.2211)

    }


}