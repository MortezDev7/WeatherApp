package com.morteza.weather.ui.weather.component.weather_icons

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

/**
 * show current weather's animation on top of [WeatherScreen]
 */
@Composable
fun ComposedIcon(modifier: Modifier = Modifier, composeInfo: ComposeInfo) {
    val localDensity = LocalDensity.current

    var sizeIcon by remember {
        mutableStateOf(200.dp)
    }

    Box(
        modifier = modifier
            .size(280.dp)
            .onGloballyPositioned { coordinates ->
                sizeIcon = with(localDensity) { coordinates.size.height.toDp() }
            },
    ) {
        val lambda = { icon: IconInfo ->
            icon.size = sizeIcon
            Modifier
                .offset(
                    icon.size * icon.offset.x,
                    icon.size * icon.offset.y
                )
                .size(icon.size * icon.sizeRatio)
                .alpha(icon.alpha)
        }
        val localModifier = remember(
            key1 = Unit
        ) { lambda }

        AnimatableSun(localModifier(composeInfo.sun))

        AnimatableRains(localModifier(composeInfo.rains))

        AnimatableRains(localModifier(composeInfo.lightRain), true) // light rain

        AnimatableSnow(localModifier(composeInfo.snow))

        AnimatableCloud(localModifier(composeInfo.cloud))

        AnimatableCloud(localModifier(composeInfo.lightCloud), 1000) // light cloud

        AnimatableThunder(localModifier(composeInfo.thunder))
    }
}