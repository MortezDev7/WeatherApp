package com.morteza.weather.ui.weather.component.weather_icons

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.morteza.weather.R

@Composable
fun AnimatableCloud(modifier: Modifier = Modifier, durationMills: Int = 1500) {
    val transition = rememberInfiniteTransition(label = "")

    val animateTween by transition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(durationMills, easing = LinearEasing),
            RepeatMode.Reverse
        ),
        label = "",
    )

    Cloud(modifier = modifier.offset(5.dp * animateTween))
}

@Composable
fun Cloud(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.ic_cloud),
        contentDescription = "",
        modifier = modifier
            .clearAndSetSemantics { }
    )
}

@Preview
@Composable
fun PreviewAnimatableCloud() {
    AnimatableCloud()
}
