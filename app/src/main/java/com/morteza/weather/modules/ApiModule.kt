package com.morteza.weather.modules

import com.morteza.weather.api.HumidityApi
import com.morteza.weather.api.MaxAndMinTempApi
import com.morteza.weather.api.PrecipitationApi
import com.morteza.weather.api.PressureApi
import com.morteza.weather.api.TemperatureApi
import com.morteza.weather.api.UvApi
import com.morteza.weather.api.VisionApi
import com.morteza.weather.api.WindApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideTemperatureApi(): TemperatureApi {
        return provideRetrofit().create(TemperatureApi::class.java)

    }

    @Provides
    @Singleton
    fun provideMaxAndMin(): MaxAndMinTempApi {
        return provideRetrofit().create(MaxAndMinTempApi::class.java)
    }

    @Provides
    @Singleton
    fun provideWindApi(): WindApi {
        return provideRetrofit().create(WindApi::class.java)
    }

    @Provides
    @Singleton
    fun provideHumidityApi(): HumidityApi {
        return provideRetrofit().create(HumidityApi::class.java)
    }

    @Provides
    @Singleton
    fun provideVisionApi(): VisionApi {
        return provideRetrofit().create(VisionApi::class.java)
    }

    @Provides
    @Singleton
    fun provideUvApi(): UvApi {
        return provideRetrofit().create(UvApi::class.java)
    }


    @Provides
    @Singleton
    fun providePressureApi(): PressureApi {
        return provideRetrofit().create(PressureApi::class.java)
    }

    @Provides
    @Singleton
    fun providePrecipitationApi(): PrecipitationApi {
        return provideRetrofit().create(PrecipitationApi::class.java)
    }
}