package com.morteza.weather.ui.weather.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.morteza.weather.ui.weather.component.weather_icons.AnimatableCloud
import com.morteza.weather.ui.weather.component.weather_icons.AnimatableRains
import com.morteza.weather.ui.weather.component.weather_icons.AnimatableSnow
import com.morteza.weather.ui.weather.component.weather_icons.AnimatableSun
import com.morteza.weather.ui.weather.component.weather_icons.AnimatableThunder
import com.morteza.weather.ui.weather.component.weather_icons.Cloud
import com.morteza.weather.ui.weather.component.weather_icons.ComposeInfo
import com.morteza.weather.ui.weather.component.weather_icons.ComposedIcon
import com.morteza.weather.ui.weather.component.weather_icons.IconInfo
import com.morteza.weather.ui.weather.component.weather_icons.Rains
import com.morteza.weather.ui.weather.component.weather_icons.Snow
import com.morteza.weather.ui.weather.component.weather_icons.Sun
import com.morteza.weather.ui.weather.component.weather_icons.Thunder
import com.morteza.weather.ui.weather.utils.WeatherAnimatableIcon.CloudyAnimatableIcon
import com.morteza.weather.ui.weather.utils.WeatherAnimatableIcon.HeavyRainAnimatableIcon
import com.morteza.weather.ui.weather.utils.WeatherAnimatableIcon.MostlyClearAnimatableIcon
import com.morteza.weather.ui.weather.utils.WeatherAnimatableIcon.RainAnimatableIcon
import com.morteza.weather.ui.weather.utils.WeatherAnimatableIcon.SnowAnimatableIcon
import com.morteza.weather.ui.weather.utils.WeatherAnimatableIcon.SunnyAnimatableIcon
import com.morteza.weather.ui.weather.utils.WeatherAnimatableIcon.ThunderStormAnimatableIcon
import com.morteza.weather.ui.weather.utils.WeatherBackground.ClearBg
import com.morteza.weather.ui.weather.utils.WeatherBackground.CloudyBg
import com.morteza.weather.ui.weather.utils.WeatherBackground.RainBg
import com.morteza.weather.ui.weather.utils.WeatherBackground.ShowersBg
import com.morteza.weather.ui.weather.utils.WeatherBackground.SnowBg
import com.morteza.weather.ui.weather.utils.WeatherBackground.StormBg
import com.morteza.weather.ui.weather.utils.WeatherBackground.SunnyBg
import com.morteza.weather.ui.weather.utils.WeatherComposedInfo.CloudyComposed
import com.morteza.weather.ui.weather.utils.WeatherComposedInfo.CloudyRainComposed
import com.morteza.weather.ui.weather.utils.WeatherComposedInfo.HeavyRainComposed
import com.morteza.weather.ui.weather.utils.WeatherComposedInfo.MostlyClearComposed
import com.morteza.weather.ui.weather.utils.WeatherComposedInfo.SnowyComposed
import com.morteza.weather.ui.weather.utils.WeatherComposedInfo.SunnyComposed
import com.morteza.weather.ui.weather.utils.WeatherComposedInfo.ThunderStormComposed
import com.morteza.weather.ui.weather.utils.WeatherIcon.CloudyIcon
import com.morteza.weather.ui.weather.utils.WeatherIcon.HeavyRainIcon
import com.morteza.weather.ui.weather.utils.WeatherIcon.MostlyClearIcon
import com.morteza.weather.ui.weather.utils.WeatherIcon.RainIcon
import com.morteza.weather.ui.weather.utils.WeatherIcon.SnowyIcon
import com.morteza.weather.ui.weather.utils.WeatherIcon.SunnyIcon
import com.morteza.weather.ui.weather.utils.WeatherIcon.ThunderStormIcon

enum class Weather(
    val text: String = "",
    val composedIcon: ComposeInfo,
    val icon: @Composable () -> Unit,
    val animatableIcon: @Composable () -> Unit,
    val background: BgColors
) {
    Sunny(
        "Sunny",
        SunnyComposed,
        SunnyIcon,
        SunnyAnimatableIcon,
        SunnyBg
    ),

    MostlyClear(
        "Clear with periodic clouds",
        MostlyClearComposed,
        MostlyClearIcon,
        MostlyClearAnimatableIcon,
        ClearBg
    ),

    Cloudy(
        "Cloudy",
        CloudyComposed,
        CloudyIcon,
        CloudyAnimatableIcon,
        CloudyBg
    ),

    CloudyRain(
        "Cloudy with periodic showers",
        CloudyRainComposed,
        RainIcon,
        RainAnimatableIcon,
        ShowersBg
    ),

    HeavyRain(
        "Heavy rain",
        HeavyRainComposed,
        HeavyRainIcon,
        HeavyRainAnimatableIcon,
        RainBg
    ),

    Snowy(
        "Snowy",
        SnowyComposed,
        SnowyIcon,
        SnowAnimatableIcon,
        SnowBg
    ),

    Storm(
        "Thundery storm",
        ThunderStormComposed,
        ThunderStormIcon,
        ThunderStormAnimatableIcon,
        StormBg
    )
}

/**
 * background color for each type of weather
 */
typealias BgColors = Triple<Color, Color, Color>

object WeatherBackground {

    val ShowersBg = BgColors(
        WeatherColor.teal700,
        Color.LightGray,
        WeatherColor.teal900
    )

    val RainBg = BgColors(
        Color.LightGray,
        Color.Gray,
        Color.White
    )

    val CloudyBg = BgColors(
        WeatherColor.teal700,
        WeatherColor.teal500,
        Color.White
    )

    val SunnyBg = BgColors(
        WeatherColor.yellow200,
        WeatherColor.teal500,
        WeatherColor.yellow500
    )

    val ClearBg = BgColors(
        WeatherColor.teal500,
        WeatherColor.teal900,
        WeatherColor.teal500
    )

    val SnowBg = BgColors(
        Color.LightGray,
        Color.White,
        WeatherColor.teal700
    )

    val StormBg = BgColors(
        Color.Black,
        Color.White,
        Color.DarkGray
    )
}

/**
 * used in central area
 */
object WeatherComposedInfo {

    val IconSize = 200.dp // ComposedIcon size

    val SunnyComposed = ComposeInfo(
        sun = IconInfo(1f),
        cloud = IconInfo(0.8f, Offset(-0.1f, 0.1f), 0f),
        lightCloud = IconInfo(0.5f, Offset(-0.15f, 0.35f), 0f),
        rains = IconInfo(0.4f, Offset(0.225f, 0.3f), 0f),
        lightRain = IconInfo(0.4f, Offset(0.225f, 0.3f), 0f),
        snow = IconInfo(0.5f, Offset(0.1f, 0.3f), alpha = 0f),
        thunder = IconInfo(0.45f, Offset(0.29f, 0.6f), alpha = 0f)

    )

    val MostlyClearComposed = ComposeInfo(
        sun = IconInfo(0.85f, Offset(0.1f, 0f)),
        cloud = IconInfo(0.5f, Offset(-0.1f, 0.1f), 0f),
        lightCloud = IconInfo(0.4f, Offset(0.175f, 0.375f), 1f),
        rains = IconInfo(0.4f, Offset(0.225f, 0.3f), 0f),
        lightRain = IconInfo(0.4f, Offset(0.225f, 0.3f), 0f),
        snow = IconInfo(0.5f, Offset(0.1f, 0.3f), alpha = 0f),
        thunder = IconInfo(0.45f, Offset(0.29f, 0.6f), alpha = 0f)
    )

    val CloudyComposed = ComposeInfo(
        sun = IconInfo(0.1f, Offset(0.75f, 0.2f), alpha = 0f),
        cloud = IconInfo(0.8f, Offset(0.1f, 0.1f)),
        lightCloud = IconInfo(0.5f, Offset(0.05f, 0.125f)),
        rains = IconInfo(0.4f, Offset(0.1f, 0.4f), alpha = 0f),
        lightRain = IconInfo(0.4f, Offset(0.1f, 0.4f), 0f),
        snow = IconInfo(0.5f, Offset(0.1f, 0.3f), alpha = 0f),
        thunder = IconInfo(0.45f, Offset(0.29f, 0.6f), alpha = 0f)
    )

    val CloudyRainComposed = ComposeInfo(
        sun = IconInfo(0.1f, Offset(0.75f, 0.2f), alpha = 0f),
        cloud = IconInfo(0.8f, Offset(0.1f, 0.1f)),
        lightCloud = IconInfo(0.5f, Offset(0.05f, 0.125f)),
        rains = IconInfo(0.4f, Offset(0.1f, 0.4f), alpha = 0f),
        lightRain = IconInfo(0.4f, Offset(0.1f, 0.4f), 1f),
        snow = IconInfo(0.5f, Offset(0.1f, 0.3f), alpha = 0f),
        thunder = IconInfo(0.45f, Offset(0.29f, 0.6f), alpha = 0f)
    )

    val HeavyRainComposed = ComposeInfo(
        sun = IconInfo(0.1f, Offset(0.75f, 0.2f), alpha = 0f),
        cloud = IconInfo(0.8f, Offset(0.1f, 0.1f)),
        lightCloud = IconInfo(0.5f, Offset(0.05f, 0.125f)),
        rains = IconInfo(0.4f, Offset(0.1f, 0.4f), alpha = 1f),
        lightRain = IconInfo(0.4f, Offset(0.1f, 0.4f), 0f),
        snow = IconInfo(0.5f, Offset(0.1f, 0.3f), alpha = 0f),
        thunder = IconInfo(0.45f, Offset(0.29f, 0.6f), alpha = 0f)

    )

    val SnowyComposed = ComposeInfo(
        sun = IconInfo(0.1f, Offset(0.75f, 0.2f), alpha = 0f),
        cloud = IconInfo(0.8f, Offset(0.1f, 0.1f)),
        lightCloud = IconInfo(0.5f, Offset(-0.15f, 0.35f), 0f),
        rains = IconInfo(0.4f, Offset(0.225f, 0.3f), alpha = 0f),
        lightRain = IconInfo(0.4f, Offset(0.225f, 0.3f), 0f),
        snow = IconInfo(0.5f, Offset(0.2f, 0.3f), alpha = 1f),
        thunder = IconInfo(0.45f, Offset(0.29f, 0.6f), alpha = 0f)

    )

    val ThunderStormComposed = ComposeInfo(
        sun = IconInfo(0.1f, Offset(0.75f, 0.2f), alpha = 0f),
        cloud = IconInfo(0.9f, Offset(0.06f, 0.05f)),
        lightCloud = IconInfo(0.5f, Offset(-0.05f, 0.125f), 0f),
        rains = IconInfo(0.45f, Offset(0.2f, 0.3f), alpha = 0f),
        lightRain = IconInfo(0.4f, Offset(0.225f, 0.3f), 0f),
        snow = IconInfo(0.5f, Offset(0.1f, 0.3f), alpha = 0f),
        thunder = IconInfo(0.5f, Offset(0.27f, 0.6f), alpha = 1f)

    )
}

/**
 * used in chart or navigation bar
 */
object WeatherIcon {
    val SunnyIcon = @Composable {
        Sun(Modifier.size(40.dp))
    }

    val MostlyClearIcon = @Composable {
        Box(Modifier.size(40.dp)) {
            Sun(
                Modifier
                    .size(40.dp)
                    .offset(3.dp)
            )
            Cloud(
                Modifier
                    .size(16.dp)
                    .offset(8.dp, 18.dp)
            )
        }
    }

    val CloudyIcon = @Composable {
        Cloud(
            Modifier
                .size(40.dp)
                .padding(3.dp)
        )
    }

    val RainIcon = @Composable {
        Box(Modifier.size(40.dp)) {
            Rains(
                Modifier
                    .size(25.dp)
                    .offset(3.dp, 12.dp),
                lightRain = true
            )
            Cloud(
                Modifier
                    .size(30.dp)
                    .align(Alignment.TopCenter)
            )
        }
    }

    val HeavyRainIcon = @Composable {
        Box(
            Modifier.size(40.dp)
        ) {
            Rains(
                Modifier
                    .size(25.dp)
                    .offset(3.dp, 12.dp)
            )
            Cloud(
                Modifier
                    .size(30.dp)
                    .align(Alignment.TopCenter)
            )
        }
    }

    val SnowyIcon = @Composable {
        Box(Modifier.size(40.dp)) {
            Snow(
                Modifier
                    .size(20.dp)
                    .offset(6.dp, 8.dp),
            )
            Cloud(
                Modifier
                    .size(30.dp)
                    .align(Alignment.TopCenter)
            )
        }
    }

    val ThunderStormIcon = @Composable {
        Box(Modifier.size(40.dp)) {

            Cloud(
                Modifier
                    .size(30.dp)
                    .align(Alignment.TopCenter)
            )
            Thunder(
                Modifier
                    .size(20.dp)
                    .offset(10.dp, 18.dp),
            )
        }
    }
}

/**
 * used in navigation bar for selected item
 */
object WeatherAnimatableIcon {
    val SunnyAnimatableIcon = @Composable {
        AnimatableSun(
            Modifier
                .size(40.dp)
                .padding(2.dp)
        )
    }

    val MostlyClearAnimatableIcon = @Composable {
        Box(
            Modifier
                .size(40.dp)
        ) {
            AnimatableSun(
                Modifier
                    .size(40.dp)
                    .offset(3.dp)
            )
            Cloud(
                Modifier
                    .size(16.dp)
                    .offset(8.dp, 18.dp)
            )
        }
    }

    val CloudyAnimatableIcon = @Composable {
        AnimatableCloud(
            Modifier
                .size(40.dp)
                .padding(3.dp),
            800
        )
    }

    val RainAnimatableIcon = @Composable {
        Box(Modifier.size(40.dp)) {
            AnimatableRains(
                Modifier
                    .size(25.dp)
                    .offset(3.dp, 12.dp),
                true
            )
            Cloud(
                Modifier
                    .size(30.dp)
                    .align(Alignment.TopCenter)
            )
        }
    }

    val HeavyRainAnimatableIcon = @Composable {
        Box(Modifier.size(40.dp)) {
            AnimatableRains(
                Modifier
                    .size(25.dp)
                    .offset(4.dp, 12.dp)
            )
            Cloud(
                Modifier
                    .size(30.dp)
                    .align(Alignment.TopCenter)
            )
        }
    }

    val SnowAnimatableIcon = @Composable {
        Box(Modifier.size(40.dp)) {
            AnimatableSnow(
                Modifier
                    .size(20.dp)
                    .offset(6.dp, 8.dp),
            )
            Cloud(
                Modifier
                    .size(30.dp)
                    .align(Alignment.TopCenter)
            )
        }
    }

    val ThunderStormAnimatableIcon = @Composable {
        Box(Modifier.size(40.dp)) {
            Cloud(
                Modifier
                    .size(30.dp)
                    .align(Alignment.TopCenter)
            )
            AnimatableThunder(
                Modifier
                    .size(20.dp)
                    .offset(10.dp, 18.dp),
                300
            )
        }
    }
}

@Preview(heightDp = 300)
@Composable
fun PreviewIcon() {
    Column {
        Row(Modifier.weight(1f)) {
            SunnyIcon()
            SunnyAnimatableIcon()
        }
        Row(Modifier.weight(1f)) {
            MostlyClearIcon()
            MostlyClearAnimatableIcon()
        }
        Row(Modifier.weight(1f)) {
            CloudyIcon()
            CloudyAnimatableIcon()
        }
        Row(Modifier.weight(1f)) {
            RainIcon()
            RainAnimatableIcon()
        }
        Row(Modifier.weight(1f)) {
            HeavyRainIcon()
            HeavyRainAnimatableIcon()
        }
        Row(Modifier.weight(1f)) {
            SnowyIcon()
            SnowAnimatableIcon()
        }
        Row(Modifier.weight(1f)) {
            ThunderStormIcon()
            ThunderStormAnimatableIcon()
        }
    }
}

@Preview(widthDp = 960, heightDp = 640)
@Composable
fun PreviewComposedIcon() {
    Column(
        Modifier
            .background(Color.White)
            .padding(40.dp)
    ) {
        val modifier = Modifier
            .padding(2.5.dp)
            .background(Color.Black)
            .padding(5.dp)

        Row(Modifier.align(Alignment.CenterHorizontally)) {
            ComposedIcon(
                modifier,
                SunnyComposed
            )
            ComposedIcon(
                modifier,
                CloudyComposed
            )
            ComposedIcon(
                modifier,
                CloudyRainComposed
            )
            ComposedIcon(
                modifier,
                ThunderStormComposed
            )
        }
        Row(Modifier.align(Alignment.CenterHorizontally)) {
            ComposedIcon(
                modifier,
                HeavyRainComposed
            )
            ComposedIcon(
                modifier,
                MostlyClearComposed
            )
            ComposedIcon(
                modifier,
                SnowyComposed
            )
        }
    }
}
