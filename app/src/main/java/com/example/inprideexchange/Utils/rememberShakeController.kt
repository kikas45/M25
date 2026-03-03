package com.example.inprideexchange.Utils
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.keyframes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
fun rememberShakeController(): Pair<Animatable<Float, *>, suspend () -> Unit> {
    val offsetX = remember { Animatable(0f) }

    val shake: suspend () -> Unit = {
        offsetX.snapTo(0f)
        offsetX.animateTo(
            targetValue = 0f,
            animationSpec = keyframes {
                durationMillis = 500
                -20f at 0
                20f at 100
                -20f at 200
                20f at 300
                -10f at 400
                0f at 500
            }
        )
    }

    return offsetX to shake
}
