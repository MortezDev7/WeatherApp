@file:Suppress("UNCHECKED_CAST")

package com.morteza.weather.ui.screens

import android.graphics.LinearGradient
import android.graphics.Path
import android.graphics.Shader
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.PaintingStyle
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import com.morteza.weather.R
import com.morteza.weather.theme.Blue10
import com.morteza.weather.ui.weather.component.ItemWeatherInfo
import com.morteza.weather.ui.weather.component.weather_icons.ComposedIcon
import com.morteza.weather.ui.weather.utils.DailyWeather
import com.morteza.weather.ui.weather.utils.TemperatureUnit
import com.morteza.weather.ui.weather.utils.Weather
import com.morteza.weather.ui.weather.utils.WeatherAnimatableIcon
import com.morteza.weather.ui.weather.utils.WeatherColor
import com.morteza.weather.ui.weather.utils.WeatherDataProvider
import com.morteza.weather.ui.weather.utils.WeatherIcon
import com.morteza.weather.ui.weather.utils.averageTemperature
import com.morteza.weather.ui.weather.utils.displayName
import com.morteza.weather.ui.weather.utils.temperature
import com.morteza.weather.ui.weather.utils.weather
import com.morteza.weather.utils.LeftToRight
import com.morteza.weather.viewmodels.MaxAndMinViewModel
import com.morteza.weather.viewmodels.PrecipitationViewModel
import com.morteza.weather.viewmodels.TemperatureViewModel
import com.morteza.weather.viewmodels.WindViewModel
import kotlin.math.abs

private const val STROKE_WIDTH = 8f
private const val ALPHA = 0.6f
private const val X0 = 0f
private const val X1 = 0f
private const val Y0 = 0f
private const val Y1 = 200f

@Composable
fun WeatherScreen(
    windViewModel: WindViewModel = hiltViewModel(),
    precipitationViewModel: PrecipitationViewModel = hiltViewModel(),
    temperatureViewModel: TemperatureViewModel = hiltViewModel(),
    maxAndMinViewModel: MaxAndMinViewModel = hiltViewModel()
) {
    val state by windViewModel.state.collectAsState()

    val selectedDay = remember(state.selectedDayIndex) {
        WeatherDataProvider.dailyWeather.getOrNull(state.selectedDayIndex)
            ?: WeatherDataProvider.dailyWeather.first()
    }
    val currentWeather = selectedDay.weather()

    val weatherConditions = remember(state.selectedDayIndex, precipitationViewModel) {
        getWeatherConditions(state.selectedDayIndex, precipitationViewModel)
    }

    val backgroundColors = remember(weatherConditions) {
        when (weatherConditions) {
            WeatherCondition.RAIN -> listOf(Color.LightGray, Color.Gray, Color.White)
            WeatherCondition.SNOW -> listOf(Color.LightGray, Color.White, WeatherColor.teal700)
            else -> listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
        }
    }

    val weatherIcon = remember(weatherConditions) {
        when (weatherConditions) {
            WeatherCondition.RAIN -> Weather.CloudyRain
            WeatherCondition.SNOW -> Weather.Snowy
            else -> Weather.Sunny
        }
    }

    val color3 by animateColorAsState(
        targetValue = currentWeather.background.third,
        label = "background_animation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.linearGradient(backgroundColors))
            .padding(8.dp)
    ) {
        WeatherIcon(
            modifier = Modifier
                .size(250.dp)
                .align(Alignment.TopCenter),
            weatherIcon = weatherIcon
        )

        WeatherTemperatureBox(
            currentWeather = currentWeather
        )

        Column(modifier = Modifier.align(Alignment.TopStart)) {
            ItemWeatherInfo(color3)
        }

        Column(modifier = Modifier.align(Alignment.BottomCenter)) {
            HourlyWeatherChart(
                dailyWeather = selectedDay,
                selectedDayIndex = state.selectedDayIndex,
                temperatureViewModel = temperatureViewModel,
                precipitationViewModel = precipitationViewModel
            )
            DailyWeatherChart(
                dailyWeathers = WeatherDataProvider.dailyWeather,
                selectedDayIndex = state.selectedDayIndex,
                maxAndMinViewModel = maxAndMinViewModel,
                precipitationViewModel = precipitationViewModel
            ) { index ->
                windViewModel.setSelectedIndex(index)
            }
        }
    }
}

enum class WeatherCondition {
    RAIN, SNOW, CLEAR
}

fun getWeatherConditions(
    selectedDayIndex: Int,
    precipitationViewModel: PrecipitationViewModel
): WeatherCondition {
    if (selectedDayIndex !in 0..6) return WeatherCondition.CLEAR

    return when {
        precipitationViewModel.dailyRain.size > selectedDayIndex &&
                precipitationViewModel.dailyRain[selectedDayIndex] > 0 -> WeatherCondition.RAIN

        precipitationViewModel.dailySnow.size > selectedDayIndex &&
                precipitationViewModel.dailySnow[selectedDayIndex] > 0 -> WeatherCondition.SNOW

        else -> WeatherCondition.CLEAR
    }
}

@Composable
fun BoxScope.WeatherTemperatureBox(
    currentWeather: Weather
) {
    LeftToRight {
        val textColor by animateColorAsState(
            animationSpec = tween(durationMillis = 1000),
            targetValue = if (currentWeather == Weather.Storm) Color.White else Color.Black,
            label = "text_color_animation",
        )

        Column(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .zIndex(2f),
        ) {
            Row(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .height(120.dp)
            ) {
                MinMaxTemperature(textColor = textColor)
            }
        }
    }
}



@Composable
fun RowScope.MinMaxTemperature(
    textColor: Color,
    temperatureViewModel: TemperatureViewModel = hiltViewModel(),
    maxAndMinViewModel: MaxAndMinViewModel = hiltViewModel(),
    windViewModel: WindViewModel = hiltViewModel()
) {
    val temperature = temperatureViewModel.temperature
    val minTemperatures = maxAndMinViewModel.minTemperature
    val maxTemperatures = maxAndMinViewModel.maxTemperature
    val state by windViewModel.state.collectAsState()

    // Memoize temperature display strings
    val maxTemp = remember(maxTemperatures, state.selectedDayIndex) {
        maxTemperatures.getOrNull(state.selectedDayIndex)?.let { "${it.toInt()}↑" } ?: ""
    }

    val minTemp = remember(minTemperatures, state.selectedDayIndex) {
        minTemperatures.getOrNull(state.selectedDayIndex)?.let { "${it.toInt()}↓" } ?: ""
    }

    Column(modifier = Modifier.align(Alignment.CenterVertically)) {
        Text(
            text = maxTemp,
            style = TextStyle(
                fontSize = 30.sp,
                color = textColor,
                fontWeight = FontWeight.Normal,
            ),
            modifier = Modifier.align(Alignment.End)
        )

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = minTemp,
            style = TextStyle(
                fontSize = 30.sp,
                color = textColor,
                fontWeight = FontWeight.Normal,
            ),
            modifier = Modifier.align(Alignment.End)
        )
    }

    val animateTween by rememberInfiniteTransition(label = "temperature_animation").animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(2000, easing = LinearEasing),
            RepeatMode.Reverse
        ),
        label = "temperature_bounce",
    )

    Text(
        text = temperature?.toInt()?.toString() ?: "0",
        style = TextStyle(
            fontSize = 80.sp,
            color = textColor,
            fontWeight = FontWeight.SemiBold
        ),
        letterSpacing = 0.sp,
        modifier = Modifier.offset(0.dp, (-5).dp * animateTween)
    )

    Text(
        text = TemperatureUnit.Centigrade.text,
        style = TextStyle(
            fontSize = 50.sp,
            color = textColor,
            fontWeight = FontWeight.SemiBold
        ),
        modifier = Modifier.padding(top = 10.dp)
    )
}

@Composable
fun HourlyWeatherChart(
    modifier: Modifier = Modifier,
    dailyWeather: DailyWeather,
    selectedDayIndex: Int,
    temperatureViewModel: TemperatureViewModel,
    precipitationViewModel: PrecipitationViewModel
) {
    val hourlyWeatherData = remember(selectedDayIndex, precipitationViewModel) {
        getHourlyWeatherData(selectedDayIndex, precipitationViewModel)
    }

    LazyRow(
        modifier = modifier
            .height(200.dp)
            .wrapContentWidth()
    ) {
        item {
            Box(
                Modifier
                    .fillMaxHeight()
                    .width(2000.dp)
            ) {
                Row(Modifier.fillMaxSize()) {
                    dailyWeather.hourly.forEachIndexed { index, _ ->
                        HourlyWeatherItem(
                            index = index,
                            weatherData = hourlyWeatherData,
                            modifier = Modifier
                                .weight(1f)
                                .alpha(0.9f)
                                .align(Alignment.Bottom)
                        )
                    }
                }
                LineChart(
                    modifier = Modifier.fillMaxSize(),
                    dailyWeather = dailyWeather,
                    selectedDayIndex = selectedDayIndex,
                    temperatureViewModel = temperatureViewModel
                )
            }
        }
    }
}

private data class HourlyWeatherData(
    val rain: List<Double>,
    val snow: List<Double>,
    val cloud: List<Int>
)

private fun getHourlyWeatherData(
    selectedDayIndex: Int,
    precipitationViewModel: PrecipitationViewModel
): HourlyWeatherData {
    return when (selectedDayIndex) {
        0 -> HourlyWeatherData(
            precipitationViewModel.currentRain,
            precipitationViewModel.currentSnow,
            precipitationViewModel.currentCloud
        )
        1 -> HourlyWeatherData(
            precipitationViewModel.currentRain1,
            precipitationViewModel.currentSnow1,
            precipitationViewModel.currentCloud1
        )
        2 -> HourlyWeatherData(
            precipitationViewModel.currentRain2,
            precipitationViewModel.currentSnow2,
            precipitationViewModel.currentCloud2
        )
        3 -> HourlyWeatherData(
            precipitationViewModel.currentRain3,
            precipitationViewModel.currentSnow3,
            precipitationViewModel.currentCloud3
        )
        4 -> HourlyWeatherData(
            precipitationViewModel.currentRain4,
            precipitationViewModel.currentSnow4,
            precipitationViewModel.currentCloud4
        )
        5 -> HourlyWeatherData(
            precipitationViewModel.currentRain5,
            precipitationViewModel.currentSnow5,
            precipitationViewModel.currentCloud5
        )
        6 -> HourlyWeatherData(
            precipitationViewModel.currentRain6,
            precipitationViewModel.currentSnow6,
            precipitationViewModel.currentCloud6
        )
        else -> HourlyWeatherData(emptyList(), emptyList(), emptyList())
    }
}

@Composable
private fun HourlyWeatherItem(
    index: Int,
    weatherData: HourlyWeatherData,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .scale(1f)
        ) {
            val weatherIcon = WeatherIcon
            when {
                index < weatherData.rain.size && weatherData.rain[index] > 1 ->
                    weatherIcon.RainIcon()
                index < weatherData.snow.size && weatherData.snow[index] > 1 ->
                    weatherIcon.SnowyIcon()
                index < weatherData.cloud.size && weatherData.cloud[index] > 30 ->
                    weatherIcon.MostlyClearIcon()
                else -> weatherIcon.SunnyIcon()
            }
        }

        val timeText = remember(index) {
            if (index < 12) "${index + 1} AM" else "${index - 11} PM"
        }

        Text(
            text = timeText,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clearAndSetSemantics { }
        )
    }
}

@Composable
fun LineChart(
    modifier: Modifier,
    dailyWeather: DailyWeather,
    selectedDayIndex: Int,
    temperatureViewModel: TemperatureViewModel
) {
    val (cur, setCur) = remember { mutableStateOf<DailyWeather?>(null) }
    var trigger by remember { mutableFloatStateOf(0f) }

    DisposableEffect(dailyWeather) {
        trigger = 1f
        onDispose { }
    }

    val animateFloat by animateFloatAsState(
        targetValue = trigger,
        animationSpec = tween(1500),
        label = "line_chart_animation"
    ) {
        setCur(dailyWeather)
        trigger = 0f
    }

    val temperatureData = remember(selectedDayIndex, temperatureViewModel) {
        getTemperatureDataForDay(selectedDayIndex, temperatureViewModel)
    }

    Canvas(modifier) {
        if (temperatureData.isNotEmpty()) {
            val increment = size.width / dailyWeather.hourly.size
            val max = temperatureData.maxOf { it }
            val min = temperatureData.minOf { it }
            val dy = (max - min).toFloat()

            if (dy > 0) {
                drawCanvasLineChart(cur, dailyWeather, animateFloat, increment, min, dy, temperatureData)
            }
        }
    }
}

private fun getTemperatureDataForDay(
    selectedDayIndex: Int,
    temperatureViewModel: TemperatureViewModel
): List<Int> {
    return when (selectedDayIndex) {
        0 -> temperatureViewModel.weekDailyTemperature.map { it.toInt() }
        1 -> temperatureViewModel.weekDailyTemperature1.map { it.toInt() }
        2 -> temperatureViewModel.weekDailyTemperature2.map { it.toInt() }
        3 -> temperatureViewModel.weekDailyTemperature3.map { it.toInt() }
        4 -> temperatureViewModel.weekDailyTemperature4.map { it.toInt() }
        5 -> temperatureViewModel.weekDailyTemperature5.map { it.toInt() }
        6 -> temperatureViewModel.weekDailyTemperature6.map { it.toInt() }
        else -> emptyList()
    }
}

@Composable
fun DailyWeatherChart(
    modifier: Modifier = Modifier,
    dailyWeathers: List<DailyWeather>,
    selectedDayIndex: Int,
    maxAndMinViewModel: MaxAndMinViewModel,
    precipitationViewModel: PrecipitationViewModel,
    onSelect: (index: Int) -> Unit,
) {
    Box(modifier = modifier.fillMaxWidth()) {
        val chartData = remember(dailyWeathers) {
            if (dailyWeathers.isNotEmpty()) {
                val min = dailyWeathers.minOf { it.averageTemperature }
                val max = dailyWeathers.maxOf { it.averageTemperature }
                val dy = (max - min).toFloat()
                Triple(min, max, dy)
            } else {
                Triple(0f, 0f, 0f)
            }
        }

        Canvas(
            modifier = Modifier
                .height(60.dp)
                .fillMaxWidth()
                .padding(bottom = 40.dp)
                .align(Alignment.BottomCenter)
        ) {
            val (min, max, dy) = chartData
            if (dy > 0) {
                val increment = size.width / dailyWeathers.size
                val points = dailyWeathers.mapIndexed { index, dailyWeather ->
                    Offset(
                        increment * index + increment / 2,
                        (1 - (dailyWeather.averageTemperature) / dy) * size.height
                    )
                }

                val path = androidx.compose.ui.graphics.Path()
                if (points.isNotEmpty()) {
                    path.moveTo(points.first().x, points.first().y)
                    for (index in 0 until points.size - 1) {
                        path.lineTo(points[index + 1].x, points[index + 1].y)
                    }
                }

                drawChartDailyWeather(path, dailyWeathers, points, maxAndMinViewModel)
            }
        }

        DailyWeatherRow(
            dailyWeathers = dailyWeathers,
            selectedDayIndex = selectedDayIndex,
            precipitationViewModel = precipitationViewModel,
            onSelect = onSelect
        )
    }
}

@Composable
private fun DailyWeatherRow(
    dailyWeathers: List<DailyWeather>,
    selectedDayIndex: Int,
    precipitationViewModel: PrecipitationViewModel,
    onSelect: (index: Int) -> Unit
) {
    Row(
        modifier = Modifier
            .height(170.dp)
            .fillMaxWidth()
    ) {
        dailyWeathers.forEachIndexed { index, _ ->
            val accessibilityContent = stringResource(
                id = R.string.ok,
                dailyWeathers[index].date.dayOfWeekFull,
                dailyWeathers[index].weather(),
                dailyWeathers[index].temperature().displayName(TemperatureUnit.Centigrade)
            )

            ItemDailyWeather(
                onSelect = onSelect,
                index = index,
                accessibilityContent = accessibilityContent,
                dailyWeathers = dailyWeathers,
                selectedDayIndex = selectedDayIndex,
                precipitationViewModel = precipitationViewModel,
                modifier = Modifier.weight(1f)
            )

            if (index < dailyWeathers.size - 1) {
                Spacer(modifier = Modifier.width(10.dp))
                HorizontalDivider(
                    Modifier
                        .height(120.dp)
                        .width(0.5.dp)
                        .padding(top = 20.dp)
                        .align(Alignment.Top)
                )
            }
        }
    }
}

@Composable
private fun ItemDailyWeather(
    onSelect: (index: Int) -> Unit,
    index: Int,
    accessibilityContent: String,
    dailyWeathers: List<DailyWeather>,
    selectedDayIndex: Int,
    precipitationViewModel: PrecipitationViewModel,
    modifier: Modifier = Modifier
) {
    val weatherCondition = remember(index, precipitationViewModel.dailyRain, precipitationViewModel.dailySnow) {
        when {
            precipitationViewModel.dailyRain.size > index && precipitationViewModel.dailyRain[index] > 0 ->
                WeatherCondition.RAIN
            precipitationViewModel.dailySnow.size > index && precipitationViewModel.dailySnow[index] > 0 ->
                WeatherCondition.SNOW
            else -> WeatherCondition.CLEAR
        }
    }

    val weatherIcon = remember(weatherCondition) {
        when (weatherCondition) {
            WeatherCondition.RAIN -> Weather.CloudyRain
            WeatherCondition.SNOW -> Weather.Snowy
            else -> Weather.Sunny
        }
    }

    val todayText = stringResource(id = R.string.today)
    val tomorrowText = stringResource(id = R.string.tomorrow)

    val dayText = remember(index, dailyWeathers, todayText, tomorrowText) {
        when (index) {
            0 -> todayText
            1 -> tomorrowText
            else -> if (index < dailyWeathers.size) dailyWeathers[index].date.dayOfWeek else ""
        }
    }

    Box(
        modifier = modifier
            .height(115.dp)
            .clickable { onSelect(index) }
            .padding(4.dp)
            .background(
                color = if (index == selectedDayIndex) Blue10 else Color.Transparent,
                shape = RoundedCornerShape(40.dp)
            )
            .clip(RoundedCornerShape(40.dp))
            .semantics(mergeDescendants = true) {
                contentDescription = accessibilityContent
            }
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(vertical = 8.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = dayText,
                style = TextStyle(fontSize = 14.sp),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(20.dp)
                    .wrapContentHeight(Alignment.CenterVertically)
            )

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                val anim = WeatherAnimatableIcon
                val icon = WeatherIcon

                if (index == selectedDayIndex) {
                    when (weatherIcon) {
                        Weather.CloudyRain -> anim.RainAnimatableIcon()
                        Weather.Snowy -> anim.SnowAnimatableIcon()
                        else -> anim.SunnyAnimatableIcon()
                    }
                } else {
                    when (weatherIcon) {
                        Weather.CloudyRain -> icon.RainIcon()
                        Weather.Snowy -> icon.SnowyIcon()
                        else -> icon.SunnyIcon()
                    }
                }
            }
        }
    }
}

// Helper functions for drawing
private fun drawPoints(
    canvas: Canvas,
    points: List<Offset>
) {
    canvas.drawPoints(
        PointMode.Points,
        points,
        Paint().apply {
            strokeWidth = STROKE_WIDTH
            strokeCap = StrokeCap.Round
            color = Color.Black.copy(ALPHA)
        }
    )
}

private fun drawPathLineChart(canvas: Canvas, path: Path) {
    canvas.nativeCanvas.drawPath(
        path,
        android.graphics.Paint().apply {
            val linearGradient = LinearGradient(
                X0, Y0, X1, Y1,
                Color.Black.copy(alpha = 0.1f).toArgb(),
                Color.Transparent.toArgb(),
                Shader.TileMode.CLAMP
            )
            shader = linearGradient
            style = android.graphics.Paint.Style.FILL
            isAntiAlias = true
        }
    )
}

private fun DrawScope.drawChartDailyWeather(
    path: androidx.compose.ui.graphics.Path,
    dailyWeathers: List<DailyWeather>,
    points: List<Offset>,
    maxAndMinViewModel: MaxAndMinViewModel
) {
    val maxTemperatures = maxAndMinViewModel.listMaxTemperature

    if (dailyWeathers.isEmpty() || points.isEmpty() ||
        maxTemperatures.isEmpty() ||
        dailyWeathers.size != points.size ||
        dailyWeathers.size != maxTemperatures.size) {
        return
    }

    drawIntoCanvas { canvas ->
        val radius = 50f
        canvas.drawPath(
            path,
            Paint().apply {
                style = PaintingStyle.Stroke
                strokeWidth = 1.dp.toPx()
                pathEffect = PathEffect.cornerPathEffect(radius)
            }
        )

        val textSize = 10.sp.toPx()
        val textPaint = android.graphics.Paint().apply {
            color = Color.Black.toArgb()
        }

        points.forEachIndexed { index, offsetPoint ->
            drawCircle(
                Color.Black,
                1.5.dp.toPx(),
                offsetPoint
            )

            if (index < maxTemperatures.size) {
                val maxTemperature = maxTemperatures[index].toInt()
                canvas.nativeCanvas.drawText(
                    maxTemperature.toString(),
                    offsetPoint.x - textSize / 2,
                    offsetPoint.y + textSize * 1.5f,
                    textPaint
                )
            }
        }
    }
}

private fun DrawScope.drawCanvasLineChart(
    cur: DailyWeather?,
    dailyWeather: DailyWeather,
    animateFloat: Float,
    increment: Float,
    min: Int,
    dy: Float,
    temperatureData: List<Int>,
) {
    drawIntoCanvas { canvas ->
        if (cur != dailyWeather) {
            canvas.clipRect(Rect(0f, 0f, size.width * animateFloat, size.height))
        }

        val path = Path()
        val points = temperatureData.mapIndexed { index, temperature ->
            Offset(
                increment * index + increment / 2,
                (1 - (temperature - min) / dy) * (size.height * 0.3f) + size.height * 0.2f
            )
        }

        if (points.isNotEmpty()) {
            path.moveTo(0f, points.first().y)
            path.lineTo(points.first().x, points.first().y)

            for (index in 0 until points.size - 1) {
                val startP = points[index]
                val endP = points[index + 1]

                val cx = (startP.x + endP.x) / 2
                val distanceY = abs((endP.y - startP.y) / 4)

                val (p2, p3) = if (endP.y < startP.y) {
                    Offset(cx, startP.y - distanceY) to Offset(cx, endP.y + distanceY)
                } else {
                    Offset(cx, startP.y + distanceY) to Offset(cx, endP.y - distanceY)
                }

                path.cubicTo(p2.x, p2.y, p3.x, p3.y, endP.x, endP.y)
            }

            path.lineTo(points.last().x + increment / 2, points.last().y)
            path.lineTo(points.last().x + increment / 2, size.height)
            path.lineTo(0f, size.height)
            path.lineTo(0f, points.first().y)

            drawPathLineChart(canvas, path)
            drawPoints(canvas, points)

            // Draw temperature text
            val textSize = 14.sp.toPx()
            val textPaint = android.graphics.Paint().apply {
                color = Color.Black.toArgb()
                alpha = 90
            }

            points.forEachIndexed { index, offsetPoint ->
                if (index < temperatureData.size) {
                    canvas.nativeCanvas.drawText(
                        temperatureData[index].toString(),
                        offsetPoint.x - textSize / 2,
                        offsetPoint.y + textSize * 1.5f,
                        textPaint
                    )
                }
            }
        }
    }
}

@Composable
fun WeatherIcon(modifier: Modifier, weatherIcon: Weather) {
    val (cur, setCur) = remember { mutableStateOf(weatherIcon) }
    var trigger by remember { mutableFloatStateOf(0f) }

    DisposableEffect(weatherIcon.composedIcon) {
        trigger = 1f
        onDispose { }
    }

    val animateFloat by animateFloatAsState(
        targetValue = trigger,
        animationSpec = tween(1000),
        label = "weather_icon_animation",
    ) {
        setCur(weatherIcon)
        trigger = 0f
    }

    val composeInfo = remember(animateFloat, cur, weatherIcon) {
        cur.composedIcon + (weatherIcon.composedIcon - cur.composedIcon) * animateFloat
    }

    ComposedIcon(modifier, composeInfo)
}