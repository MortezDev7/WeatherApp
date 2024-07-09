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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.State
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
import androidx.compose.ui.draw.shadow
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
import com.morteza.weather.viewmodels.WeatherUIState
import com.morteza.weather.viewmodels.WindViewModel
import kotlin.math.abs

private const val STROKE_WIDTH = 8f
private const val ALPHA = 0.6f

private const val X0 = 0f
private const val X1 = 0f
private const val Y0 = 0f
private const val Y1 = 200f

lateinit var state: State<WeatherUIState>
val weatherIcon = WeatherIcon

@Composable
fun WeatherScreen(
    viewModel: WindViewModel = hiltViewModel(),
    pViewModel: PrecipitationViewModel = hiltViewModel()
) {
    state = viewModel.state.collectAsState()

    val selectedDay =
        WeatherDataProvider.dailyWeather[state.value.selectedDayIndex]
    val currentWeather = selectedDay.weather()

    val color1 by animateColorAsState(currentWeather.background.first, label = "")
    val color2 by animateColorAsState(currentWeather.background.second, label = "")
    val color3 by animateColorAsState(currentWeather.background.third, label = "")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    listOf(
                        when (state.value.selectedDayIndex) {
                            0 -> {
                                if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[0] > 0) {
                                    listOf(Color.LightGray, Color.Gray, Color.White)
                                } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[0] > 0) {
                                    listOf(Color.LightGray, Color.White, WeatherColor.teal700)
                                } else {
                                    listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
                                }
                            }
                            1 -> {
                                if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[1] > 0) {
                                    listOf(Color.LightGray, Color.Gray, Color.White)
                                } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[1] > 0) {
                                    listOf(Color.LightGray, Color.White, WeatherColor.teal700)
                                } else {
                                    listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
                                }
                            }
                            2 -> {
                                if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[2] > 0) {
                                    listOf(Color.LightGray, Color.Gray, Color.White)
                                } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[2] > 0) {
                                    listOf(Color.LightGray, Color.White, WeatherColor.teal700)
                                } else {
                                    listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
                                }
                            }
                            3 -> {
                                if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[3] > 0) {
                                    listOf(Color.LightGray, Color.Gray, Color.White)
                                } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[3] > 0) {
                                    listOf(Color.LightGray, Color.White, WeatherColor.teal700)
                                } else {
                                    listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
                                }
                            }
                            4 -> {
                                if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[4] > 0) {
                                    listOf(Color.LightGray, Color.Gray, Color.White)
                                } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[4] > 0) {
                                    listOf(Color.LightGray, Color.White, WeatherColor.teal700)
                                } else {
                                    listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
                                }
                            }
                            5 -> {
                                if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[5] > 0) {
                                    listOf(Color.LightGray, Color.Gray, Color.White)
                                } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[5] > 0) {
                                    listOf(Color.LightGray, Color.White, WeatherColor.teal700)
                                } else {
                                    listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
                                }
                            }
                            6 -> {
                                if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[6] > 0) {
                                    listOf(Color.LightGray, Color.Gray, Color.White)
                                } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[6] > 0) {
                                    listOf(Color.LightGray, Color.White, WeatherColor.teal700)
                                } else {
                                    listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
                                }
                            }
                            else -> {
                                listOf(WeatherColor.yellow200, WeatherColor.teal500, WeatherColor.yellow500)
                            }
                        }
                    ).flatten()
                )
            )
            .padding(8.dp)
    ) {
        WeatherIcon(
            modifier = Modifier
                .size(250.dp)
                .align(Alignment.TopCenter),
            weatherIcon = when (state.value.selectedDayIndex) {
                0 -> {
                    if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[0] > 0) {
                        Weather.CloudyRain
                    } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[0] > 0) {
                        Weather.Snowy
                    } else
                        Weather.Sunny
                }

                1 -> {
                    if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[1] > 0) {
                        Weather.CloudyRain
                    } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[1] > 0) {
                        Weather.Snowy
                    } else
                        Weather.Sunny
                }

                2 -> {
                    if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[2] > 0) {
                        Weather.CloudyRain
                    } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[2] > 0) {
                        Weather.Snowy
                    } else
                        Weather.Sunny
                }

                3 -> {
                    if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[3] > 0) {
                        Weather.CloudyRain
                    } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[3] > 0) {
                        Weather.Snowy
                    } else
                        Weather.Sunny
                }

                4 -> {
                    if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[4] > 0) {
                        Weather.CloudyRain
                    } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[4] > 0) {
                        Weather.Snowy
                    } else
                        Weather.Sunny
                }

                5 -> {
                    if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[5] > 0) {
                        Weather.CloudyRain
                    } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[5] > 0) {
                        Weather.Snowy
                    } else
                        Weather.Sunny
                }

                6 -> {
                    if (pViewModel.dailyRain.isNotEmpty() && pViewModel.dailyRain[6] > 0) {
                        Weather.CloudyRain
                    } else if (pViewModel.currentSnow.isNotEmpty() && pViewModel.currentSnow[6] > 0) {
                        Weather.Snowy
                    } else
                        Weather.Sunny
                }


                else -> Weather.Sunny
            }
        )

        WeatherTemperatureBox(currentWeather)

        Column(
            modifier = Modifier.align(Alignment.TopStart),
        ) {
            ItemWeatherInfo(color3)
        }
        Column(
            modifier = Modifier.align(Alignment.BottomCenter),
        ) {
            HourlyWeatherChart(
                dailyWeather = selectedDay
            )
            DailyWeatherChart(
                dailyWeathers = WeatherDataProvider.dailyWeather,
                selectedIndex = state.value.selectedDayIndex
            ) {
                viewModel.setSelectedIndex(it)
            }
        }
    }
}

@Composable
fun BoxScope.WeatherTemperatureBox(
    currentWeather: Weather,
) {
    LeftToRight {
        val textColor = animateColorAsState(
            animationSpec = tween(durationMillis = 1000),
            targetValue = if (currentWeather == Weather.Storm) {
                Color.White
            } else {
                Color.Black
            },
            label = "",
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
                MinMaxTemperature(textColor)
            }
        }
    }
}

@Composable
private fun RowScope.MinMaxTemperature(
    textColor: State<Color>,
    viewModel: TemperatureViewModel = hiltViewModel(),
    maxViewModel: MaxAndMinViewModel = hiltViewModel(),

    ) {
    val temperature = viewModel.temperature
    val min = maxViewModel.minTemperature
    val max = maxViewModel.maxTemperature
    Column(modifier = Modifier.Companion.align(Alignment.CenterVertically)) {
        Text(
            if (max.isNotEmpty()) {
                when (state.value.selectedDayIndex) {
                    0 -> "${max[0]}↑"
                    1 -> "${max[1]}↑"
                    2 -> "${max[2]}↑"
                    3 -> "${max[3]}↑"
                    4 -> "${max[4]}↑"
                    5 -> "${max[5]}↑"
                    6 -> "${max[6]}↑"
                    else -> ""
                }
            } else
                "",
            style = TextStyle(
                fontSize = 30.sp,
                color = textColor.value,
                fontWeight = FontWeight.Normal,
            ),
            modifier = Modifier.align(Alignment.End)
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
            if (min.isNotEmpty()) {
                when (state.value.selectedDayIndex) {
                    0 -> "${min[0]}↓"
                    1 -> "${min[1]}↓"
                    2 -> "${min[2]}↓"
                    3 -> "${min[3]}↓"
                    4 -> "${min[4]}↓"
                    5 -> "${min[5]}↓"
                    6 -> "${min[6]}↓"
                    else -> ""
                }
            } else
                "",
            style = TextStyle(
                fontSize = 30.sp,
                color = textColor.value,
                fontWeight = FontWeight.Normal,
            ),
            modifier = Modifier.align(Alignment.End)
        )
    }

    val animateTween by rememberInfiniteTransition(label = "").animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(2000, easing = LinearEasing),
            RepeatMode.Reverse
        ),
        label = "",
    )

    Text(
        temperature.toString(),
        style = TextStyle(
            fontSize = 80.sp,
            color = textColor.value,
            fontWeight = FontWeight.SemiBold
        ),
        letterSpacing = 0.sp,
        modifier = Modifier.offset(0.dp, (-5).dp * animateTween)
    )
    Text(
        TemperatureUnit.Centigrade.text,
        style = TextStyle(
            fontSize = 50.sp,
            color = textColor.value,
            fontWeight = FontWeight.SemiBold
        ),
        modifier = Modifier.padding(top = 10.dp)
    )
}

/**
 * Hourly weather chart
 * @param [dailyWeather] rendered daily weather
 */
@Composable
fun HourlyWeatherChart(
    modifier: Modifier = Modifier,
    dailyWeather: DailyWeather,
    viewModel: PrecipitationViewModel = hiltViewModel(),
) {
    LazyRow(
        modifier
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
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .alpha(0.9f)
                                .align(Alignment.Bottom)
                        ) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.CenterHorizontally)
                                    .scale(1f)
                            ) {
                                when (state.value.selectedDayIndex) {
                                    0 -> {
                                        if (index < viewModel.currentRain.size && viewModel.currentRain[index] > 1) {
                                            weatherIcon.RainIcon()
                                        } else if (index < viewModel.currentSnow.size && viewModel.currentSnow[index] > 1) {
                                            weatherIcon.SnowyIcon()
                                        } else if (index < viewModel.currentCloud.size && viewModel.currentCloud[index] > 30) {
                                            weatherIcon.MostlyClearIcon()
                                        } else {
                                            weatherIcon.SunnyIcon()
                                        }
                                    }

                                    1 -> {
                                        if (index < viewModel.currentRain1.size && viewModel.currentRain1[index] > 1) {
                                            weatherIcon.RainIcon()
                                        } else if (index < viewModel.currentSnow1.size && viewModel.currentSnow1[index] > 1) {
                                            weatherIcon.SnowyIcon()
                                        } else if (index < viewModel.currentCloud1.size && viewModel.currentCloud1[index] > 30) {
                                            weatherIcon.MostlyClearIcon()
                                        } else {
                                            weatherIcon.SunnyIcon()
                                        }
                                    }

                                    2 -> {
                                        if (index < viewModel.currentRain2.size && viewModel.currentRain2[index] > 1) {
                                            weatherIcon.RainIcon()
                                        } else if (index < viewModel.currentSnow2.size && viewModel.currentSnow2[index] > 1) {
                                            weatherIcon.SnowyIcon()
                                        } else if (index < viewModel.currentCloud2.size && viewModel.currentCloud2[index] > 30) {
                                            weatherIcon.MostlyClearIcon()
                                        } else {
                                            weatherIcon.SunnyIcon()
                                        }
                                    }

                                    3 -> {
                                        if (index < viewModel.currentRain3.size && viewModel.currentRain3[index] > 1) {
                                            weatherIcon.RainIcon()
                                        } else if (index < viewModel.currentSnow3.size && viewModel.currentSnow3[index] > 1) {
                                            weatherIcon.SnowyIcon()
                                        } else if (index < viewModel.currentCloud3.size && viewModel.currentCloud3[index] > 30) {
                                            weatherIcon.MostlyClearIcon()
                                        } else {
                                            weatherIcon.SunnyIcon()
                                        }
                                    }

                                    4 -> {
                                        if (index < viewModel.currentRain4.size && viewModel.currentRain4[index] > 1) {
                                            weatherIcon.RainIcon()
                                        } else if (index < viewModel.currentSnow4.size && viewModel.currentSnow4[index] > 1) {
                                            weatherIcon.SnowyIcon()
                                        } else if (index < viewModel.currentCloud4.size && viewModel.currentCloud4[index] > 30) {
                                            weatherIcon.MostlyClearIcon()
                                        } else {
                                            weatherIcon.SunnyIcon()
                                        }
                                    }

                                    5 -> {
                                        if (index < viewModel.currentRain5.size && viewModel.currentRain5[index] > 1) {
                                            weatherIcon.RainIcon()
                                        } else if (index < viewModel.currentSnow5.size && viewModel.currentSnow5[index] > 1) {
                                            weatherIcon.SnowyIcon()
                                        } else if (index < viewModel.currentCloud5.size && viewModel.currentCloud5[index] > 30) {
                                            weatherIcon.MostlyClearIcon()
                                        } else {
                                            weatherIcon.SunnyIcon()
                                        }
                                    }

                                    6 -> {
                                        if (index < viewModel.currentRain6.size && viewModel.currentRain6[index] > 1) {
                                            weatherIcon.RainIcon()
                                        } else if (index < viewModel.currentSnow6.size && viewModel.currentSnow6[index] > 1) {
                                            weatherIcon.SnowyIcon()
                                        } else if (index < viewModel.currentCloud6.size && viewModel.currentCloud6[index] > 30) {
                                            weatherIcon.MostlyClearIcon()
                                        } else {
                                            weatherIcon.SunnyIcon()
                                        }
                                    }
                                }
                            }

                            Text(
                                if (index < 12) {
                                    "${(index + 1)} AM"
                                } else {
                                    "${(index - 11)} PM"
                                },
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier
                                    .align(Alignment.CenterHorizontally)
                                    .clearAndSetSemantics { }
                            )
                        }
                    }
                }
                LineChart(Modifier.fillMaxSize(), dailyWeather)
            }
        }
    }
}


/**
 * Render hourly temperature with curve-line chart
 * show with animation
 */
@Composable
fun LineChart(
    modifier: Modifier,
    dailyWeather: DailyWeather,
    viewModel: TemperatureViewModel = hiltViewModel()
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
        label = ""
    ) {
        setCur(dailyWeather)
        trigger = 0f
    }


    Canvas(modifier) {
        if (viewModel.weekDailyTemperature.isNotEmpty()) {
            var test = viewModel.weekDailyTemperature.map { it.toInt() }
            when (state.value.selectedDayIndex) {
                0 -> {
                    test = viewModel.weekDailyTemperature.map { it.toInt() }
                }

                1 -> {
                    test = viewModel.weekDailyTemperature1.map { it.toInt() }
                }

                2 -> {
                    test = viewModel.weekDailyTemperature2.map { it.toInt() }
                }

                3 -> {
                    test = viewModel.weekDailyTemperature3.map { it.toInt() }
                }

                4 -> {
                    test = viewModel.weekDailyTemperature4.map { it.toInt() }
                }

                5 -> {
                    test = viewModel.weekDailyTemperature5.map { it.toInt() }
                }

                6 -> {
                    test = viewModel.weekDailyTemperature6.map { it.toInt() }
                }

            }
            val increment = size.width / dailyWeather.hourly.size
            val max = test.maxOf { it }
            val min = test.minOf { it }
            val dy = (max - min).toFloat()

            drawCanvasLineChart(cur, dailyWeather, animateFloat, increment, min, dy, viewModel)
        }
    }
}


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
                X0,
                Y0,
                X1,
                Y1,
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

/**
 * Daily weather chart
 */
@Composable
fun DailyWeatherChart(
    modifier: Modifier = Modifier,
    dailyWeathers: List<DailyWeather>,
    selectedIndex: Int,
    viewModel: MaxAndMinViewModel = hiltViewModel(),
    onSelect: (index: Int) -> Unit,

    ) {
    Box(modifier = modifier.fillMaxWidth()
    ) {
        Canvas(
            modifier = Modifier
                .height(60.dp)
                .fillMaxWidth()
                .padding(bottom = 35.dp)
                .align(Alignment.BottomCenter)
        ) {
            val increment = size.width / dailyWeathers.size
            val min = dailyWeathers.minOf { it.averageTemperature }
            val max = dailyWeathers.maxOf { it.averageTemperature }
            val dy = (max - min).toFloat()

            val points = dailyWeathers.mapIndexed { index, dailyWeather ->
                Offset(
                    increment * index + increment / 2,
                    (1 - (dailyWeather.averageTemperature - min) / dy) * size.height
                )
            }

            val path = androidx.compose.ui.graphics.Path()
            path.moveTo(points.first().x, points.first().y)

            for (index in 0..points.size - 2) {
                path.lineTo(points[index + 1].x, points[index + 1].y)
            }

            drawChartDailyWeather(path, dailyWeathers, points, viewModel)
        }

        Row(
            modifier = Modifier
                .height(170.dp)
                .fillMaxWidth()
            ) {
            (dailyWeathers.indices).forEachIndexed { index, weather ->
                val accessibilityContent = stringResource(
                    id = R.string.ok,
                    dailyWeathers[weather].date.dayOfWeekFull,
                    dailyWeathers[weather].weather(),
                    dailyWeathers[weather].temperature().displayName(TemperatureUnit.Centigrade)
                )

                ItemDailyWeather(
                    onSelect,
                    index,
                    accessibilityContent,
                    weather,
                    dailyWeathers,
                )
                Spacer(modifier = Modifier.width(10.dp))

                if (weather < 6) {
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
}

private fun DrawScope.drawChartDailyWeather(
    path: androidx.compose.ui.graphics.Path,
    dailyWeathers: List<DailyWeather>?,
    points: List<Offset>?,
    viewModel: MaxAndMinViewModel?
) {
    if (dailyWeathers == null || points == null || viewModel?.listMaxTemperature == null) {
        return
    }

    if (dailyWeathers.size != points.size || dailyWeathers.size != viewModel.listMaxTemperature.size) {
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

        val size = 10.sp.toPx()
        val textPaint = android.graphics.Paint().apply {
            color = Color.Black.toArgb()
            textSize = size
        }

        dailyWeathers.asSequence().zip(points.asSequence())
            .forEachIndexed { index, pair ->
                val (_, offsetPoints) = pair
                drawCircle(
                    Color.Black,
                    1.5.dp.toPx(),
                    Offset(offsetPoints.x, offsetPoints.y)
                )

                val yDivideNumber = 1.5f
                val maxTemperature = viewModel.listMaxTemperature[index]
                canvas.nativeCanvas.drawText(
                    maxTemperature.toString(),
                    offsetPoints.x - size / 2,
                    offsetPoints.y + size * yDivideNumber,
                    textPaint
                )
            }
    }
}

@Composable
private fun RowScope.ItemDailyWeather(
    onSelect: (index: Int) -> Unit,
    index: Int,
    accessibilityContent: String,
    weather: Int,
    dailyWeathers: List<DailyWeather>,
    viewModel: PrecipitationViewModel = hiltViewModel()
) {
    Box(
        Modifier
            .weight(1f)
            .height(115.dp)
            .clickable { onSelect(index) }
            .padding(4.dp) // Add padding to create space between items
            .background(
                color = if (index == state.value.selectedDayIndex) Blue10 else Color.Transparent,
                shape = RoundedCornerShape(40.dp)
            )
            .clip(RoundedCornerShape(40.dp))
            .semantics(mergeDescendants = true) {
                contentDescription = accessibilityContent
            }
    ) {
        Column(
            Modifier.align(Alignment.TopCenter)
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = when (weather) {
                    0 -> stringResource(id = R.string.today)
                    1 -> stringResource(id = R.string.tomorrow)
                    else -> dailyWeathers[weather].date.dayOfWeek
                },
                style = TextStyle(fontSize = 14.sp),
                textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Box(
                modifier = Modifier
                    .padding(5.dp)
            ) {
                val anim = WeatherAnimatableIcon
                val icon = WeatherIcon
                if (index == state.value.selectedDayIndex) {
                    when (index) {
                        0 -> {
                            if (viewModel.dailyRain.isNotEmpty() && viewModel.dailyRain[0] > 0) {
                                anim.RainAnimatableIcon()
                            } else if (viewModel.currentSnow.isNotEmpty() && viewModel.currentSnow[0] > 0) {
                                anim.SnowAnimatableIcon()
                            } else {
                                anim.SunnyAnimatableIcon()
                            }
                        }

                        1 -> {
                            if (viewModel.dailyRain.size > 1 && viewModel.dailyRain[1] > 0) {
                                anim.RainAnimatableIcon()
                            } else if (viewModel.currentSnow.size > 1 && viewModel.currentSnow[1] > 0) {
                                anim.SnowAnimatableIcon()
                            } else {
                                anim.SunnyAnimatableIcon()
                            }
                        }

                        2 -> {
                            if (viewModel.dailyRain.size > 2 && viewModel.dailyRain[2] > 0) {
                                anim.RainAnimatableIcon()
                            } else if (viewModel.currentSnow.size > 2 && viewModel.currentSnow[2] > 0) {
                                anim.SnowAnimatableIcon()
                            } else {
                                anim.SunnyAnimatableIcon()
                            }
                        }

                        3 -> {
                            if (viewModel.dailyRain.size > 3 && viewModel.dailyRain[3] > 0) {
                                anim.RainAnimatableIcon()
                            } else if (viewModel.currentSnow.size > 3 && viewModel.currentSnow[3] > 0) {
                                anim.SnowAnimatableIcon()
                            } else {
                                anim.SunnyAnimatableIcon()
                            }
                        }

                        4 -> {
                            if (viewModel.dailyRain.size > 4 && viewModel.dailyRain[4] > 0) {
                                anim.RainAnimatableIcon()
                            } else if (viewModel.currentSnow.size > 4 && viewModel.currentSnow[4] > 0) {
                                anim.SnowAnimatableIcon()
                            } else {
                                anim.SunnyAnimatableIcon()
                            }
                        }

                        5 -> {
                            if (viewModel.dailyRain.size > 5 && viewModel.dailyRain[5] > 0) {
                                anim.RainAnimatableIcon()
                            } else if (viewModel.currentSnow.size > 5 && viewModel.currentSnow[5] > 0) {
                                anim.SnowAnimatableIcon()
                            } else {
                                anim.SunnyAnimatableIcon()
                            }
                        }

                        6 -> {
                            if (viewModel.dailyRain.size > 6 && viewModel.dailyRain[6] > 0) {
                                anim.RainAnimatableIcon()
                            } else if (viewModel.currentSnow.size > 6 && viewModel.currentSnow[6] > 0) {
                                anim.SnowAnimatableIcon()
                            } else {
                                anim.SunnyAnimatableIcon()
                            }
                        }

                        else -> {
                            anim.SunnyAnimatableIcon()
                        }
                    }
                } else {
                    when (index) {
                        0 -> {
                            if (viewModel.dailyRain.size > 0 && viewModel.dailyRain[0] > 0) {
                                icon.RainIcon()
                            } else if (viewModel.currentSnow.size > 0 && viewModel.currentSnow[0] > 0) {
                                icon.SnowyIcon()
                            } else {
                                icon.SunnyIcon()
                            }
                        }

                        1 -> {
                            if (viewModel.dailyRain.size > 1 && viewModel.dailyRain[1] > 0) {
                                icon.RainIcon()
                            } else if (viewModel.currentSnow.size > 1 && viewModel.currentSnow[1] > 0) {
                                icon.SnowyIcon()
                            } else {
                                icon.SunnyIcon()
                            }
                        }

                        2 -> {
                            if (viewModel.dailyRain.size > 2 && viewModel.dailyRain[2] > 0) {
                                icon.RainIcon()
                            } else if (viewModel.currentSnow.size > 2 && viewModel.currentSnow[2] > 0) {
                                icon.SnowyIcon()
                            } else {
                                icon.SunnyIcon()
                            }
                        }

                        3 -> {
                            if (viewModel.dailyRain.size > 3 && viewModel.dailyRain[3] > 0) {
                                icon.RainIcon()
                            } else if (viewModel.currentSnow.size > 3 && viewModel.currentSnow[3] > 0) {
                                icon.SnowyIcon()
                            } else {
                                icon.SunnyIcon()
                            }
                        }

                        4 -> {
                            if (viewModel.dailyRain.size > 4 && viewModel.dailyRain[4] > 0) {
                                icon.RainIcon()
                            } else if (viewModel.currentSnow.size > 4 && viewModel.currentSnow[4] > 0) {
                                icon.SnowyIcon()
                            } else {
                                icon.SunnyIcon()
                            }
                        }

                        5 -> {
                            if (viewModel.dailyRain.size > 5 && viewModel.dailyRain[5] > 0) {
                                icon.RainIcon()
                            } else if (viewModel.currentSnow.size > 5 && viewModel.currentSnow[5] > 0) {
                                icon.SnowyIcon()
                            } else {
                                icon.SunnyIcon()
                            }
                        }

                        6 -> {
                            if (viewModel.dailyRain.size > 6 && viewModel.dailyRain[6] > 0) {
                                icon.RainIcon()
                            } else if (viewModel.currentSnow.size > 6 && viewModel.currentSnow[6] > 0) {
                                icon.SnowyIcon()
                            } else {
                                icon.SunnyIcon()
                            }
                        }

                        else -> {
                            icon.SunnyIcon()
                        }

                    }
                }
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
    viewModel: TemperatureViewModel,
) {
    drawIntoCanvas { canvas ->
        if (cur != dailyWeather) {
            //  change visible range according to animation
            canvas.clipRect(Rect(0f, 0f, size.width * animateFloat, size.height))
        }
        val test = viewModel.weekDailyTemperature.map { it.toInt() }
        val test1 = viewModel.weekDailyTemperature1.map { it.toInt() }
        val test2 = viewModel.weekDailyTemperature2.map { it.toInt() }
        val test3 = viewModel.weekDailyTemperature3.map { it.toInt() }
        val test4 = viewModel.weekDailyTemperature4.map { it.toInt() }
        val test5 = viewModel.weekDailyTemperature5.map { it.toInt() }
        val test6 = viewModel.weekDailyTemperature6.map { it.toInt() }

        val path = Path()

        val points = when (state.value.selectedDayIndex) {
            0 -> {
                test.mapIndexed { index, hourlyWeather ->
                    Offset(
                        increment * index + increment / 2,
                        (1 - (hourlyWeather - min) / dy) * (size.height * 0.3f) +
                                size.height * 0.2f // reserve space for drawText
                    )
                }
            }

            1 -> {
                test1.mapIndexed { index, hourlyWeather ->
                    Offset(
                        increment * index + increment / 2,
                        (1 - (hourlyWeather - min) / dy) * (size.height * 0.3f) +
                                size.height * 0.2f // reserve space for drawText
                    )
                }
            }

            2 -> {
                test2.mapIndexed { index, hourlyWeather ->
                    Offset(
                        increment * index + increment / 2,
                        (1 - (hourlyWeather - min) / dy) * (size.height * 0.3f) +
                                size.height * 0.2f // reserve space for drawText
                    )
                }
            }

            3 -> {
                test3.mapIndexed { index, hourlyWeather ->
                    Offset(
                        increment * index + increment / 2,
                        (1 - (hourlyWeather - min) / dy) * (size.height * 0.3f) +
                                size.height * 0.2f // reserve space for drawText
                    )
                }
            }

            4 -> {
                test4.mapIndexed { index, hourlyWeather ->
                    Offset(
                        increment * index + increment / 2,
                        (1 - (hourlyWeather - min) / dy) * (size.height * 0.3f) +
                                size.height * 0.2f // reserve space for drawText
                    )
                }
            }

            5 -> {
                test5.mapIndexed { index, hourlyWeather ->
                    Offset(
                        increment * index + increment / 2,
                        (1 - (hourlyWeather - min) / dy) * (size.height * 0.3f) +
                                size.height * 0.2f // reserve space for drawText
                    )
                }
            }

            6 -> {
                test6.mapIndexed { index, hourlyWeather ->
                    Offset(
                        increment * index + increment / 2,
                        (1 - (hourlyWeather - min) / dy) * (size.height * 0.3f) +
                                size.height * 0.2f // reserve space for drawText
                    )
                }
            }

            else -> test.mapIndexed { index, hourlyWeather ->
                Offset(
                    increment * index + increment / 2,
                    (1 - (hourlyWeather - min) / dy) * (size.height * 0.3f) +
                            size.height * 0.2f // reserve space for drawText
                )
            }
        }

        path.moveTo(0f, points.first().y)
        path.lineTo(points.first().x, points.first().y)

        for (index in 0..points.size - 2) {
            val startP = points[index]
            val endP = points[index + 1]

            val p2: Offset
            val p3: Offset
            val cx = (startP.x + endP.x) / 2
            val distanceY = abs((endP.y - startP.y) / 4)
            if (endP.y < startP.y) {
                p2 = Offset(cx, startP.y - distanceY)
                p3 = Offset(cx, endP.y + distanceY)
            } else {
                p2 = Offset(cx, startP.y + distanceY)
                p3 = Offset(cx, endP.y - distanceY)
            }
            path.cubicTo(p2.x, p2.y, p3.x, p3.y, endP.x, endP.y)
        }

        path.lineTo(points.last().x + increment / 2, points.last().y)
        path.lineTo(points.last().x + increment / 2, size.height)
        path.lineTo(0f, size.height)
        path.lineTo(0f, points.first().y)

        //  draw path
        drawPathLineChart(canvas, path)
        //  draw points
        drawPoints(canvas, points)

        // draw text
        val size = 14.sp.toPx()
        val textPaint = android.graphics.Paint().apply {
            color = Color.Black.toArgb()
            textSize = size
            alpha = 90
        }
        dailyWeather.hourly.asSequence().zip(points.asSequence())
            .forEachIndexed { index, pair ->
                val (weather, offsetPoints) = pair
                val yDivideNumber = 1.5f
                val temperature = when (state.value.selectedDayIndex) {
                    0 -> if (index < viewModel.weekDailyTemperature.size) viewModel.weekDailyTemperature[index] else ""
                    1 -> if (index < viewModel.weekDailyTemperature1.size) viewModel.weekDailyTemperature1[index] else ""
                    2 -> if (index < viewModel.weekDailyTemperature2.size) viewModel.weekDailyTemperature2[index] else ""
                    3 -> if (index < viewModel.weekDailyTemperature3.size) viewModel.weekDailyTemperature3[index] else ""
                    4 -> if (index < viewModel.weekDailyTemperature4.size) viewModel.weekDailyTemperature4[index] else ""
                    5 -> if (index < viewModel.weekDailyTemperature5.size) viewModel.weekDailyTemperature5[index] else ""
                    6 -> if (index < viewModel.weekDailyTemperature6.size) viewModel.weekDailyTemperature6[index] else ""
                    else -> "".toInt()
                }
                canvas.nativeCanvas.drawText(
                    temperature.toString(),
                    offsetPoints.x - size / 2,
                    offsetPoints.y + size * yDivideNumber,
                    textPaint
                )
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
        label = "",
    ) {
        setCur(weatherIcon)
        trigger = 0f
    }
    val composeInfo = remember(animateFloat) {
        cur.composedIcon + (weatherIcon.composedIcon - cur.composedIcon) * animateFloat
    }
    ComposedIcon(
        modifier,
        composeInfo
    )
}