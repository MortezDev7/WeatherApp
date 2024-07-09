package com.morteza.weather.ui.weather.utils

import android.os.Build
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.TextStyle
import java.util.Locale
import kotlin.math.roundToInt

const val CONST_FAHRENHEIT = 32f
const val FACTOR_FAHRENHEIT = 1.8f

data class DailyWeather(
    val isToday: Boolean = false,
    val date: DateToDisplay,
    val hourly: List<HourlyWeather>,
    @Deprecated(
        "use weather() replace",
        replaceWith = ReplaceWith("weather()")
    ) val weather: Weather
)

// display name of temperature
fun Int.displayName(temperatureUnit: TemperatureUnit): String {
    return if (temperatureUnit == TemperatureUnit.Centigrade) {
        this.toString()
    } else {
        (this * FACTOR_FAHRENHEIT + CONST_FAHRENHEIT).roundToInt().toString()
    }
}

/**
 * if is today -> cur hourly weather
 * else -> average weather
 */
fun DailyWeather.weather() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    if (isToday) {
        hourly[LocalTime.now().hour / 2].weather
    } else {
        weather
    }
} else { // meaningless data in order to be compiled for low sdk version
    hourly[0].weather
}

fun DailyWeather.temperature() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    if (isToday) {
        hourly[LocalTime.now().hour / 2].temperature
    } else {
        averageTemperature
    }
} else {
    0
}

val DailyWeather.temperatureRange
    get() = hourly.maxOf { it.temperature } to hourly.minOf { it.temperature }

val DailyWeather.averageTemperature
    get() = hourly.sumOf { it.temperature } / hourly.size

class DateToDisplay(private val date: LocalDate? = null) {
    val dayOfWeek
        get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            requireNotNull(date).dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.US)
        } else {
            MinSdkWarning
        }
    val dayOfWeekFull
        get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            requireNotNull(date).dayOfWeek.getDisplayName(TextStyle.FULL, Locale.US)
        } else {
            MinSdkWarning
        }
    val dayOfMonth
        get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            "${requireNotNull(date).dayOfWeek.getDisplayName(TextStyle.FULL, Locale.US)}, ${
                date.month.getDisplayName(
                    TextStyle.SHORT,
                    Locale.US
                )
            } ${date.dayOfMonth}"
        } else {
            MinSdkWarning
        }
}

private const val MinSdkWarning = "Min sdk version is 26"
