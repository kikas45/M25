package com.example.inprideexchange.componets.customAmination

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


@Composable
fun Modifier.shake(
    trigger: Int,
    distance: Dp = 8.dp,
    durationMillis: Int = 400
): Modifier {
    val offsetX = remember { Animatable(0f) }

    LaunchedEffect(trigger) {
        // ✅ Prevent animation on first composition
        if (trigger == 0) return@LaunchedEffect

        offsetX.snapTo(0f)
        offsetX.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis)
        )
        offsetX.snapTo(0f)
    }

    val shakeOffset =
        kotlin.math.sin(offsetX.value * 6 * Math.PI).toFloat()

    return this.offset(x = distance * shakeOffset)
}

