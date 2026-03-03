package com.example.inprideexchange.componets.customTexts

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize
import kotlinx.coroutines.delay

@Composable
fun ResponsiveTagline(
    text: String,
    modifier: Modifier = Modifier,
    enableAnimation: Boolean = true,
    animationDelay: Long = 400,
    animationDuration: Int = 700,
    phoneFontSize: TextUnit = 19.sp,
    tabletFontSize: TextUnit = 25.sp,
    textAlign: TextAlign = TextAlign.Center,
    fontWeight: FontWeight = FontWeight.Normal
) {
    val colorScheme = MaterialTheme.colorScheme

    // Animation control
    var startAnimation by remember { mutableStateOf(!enableAnimation) }

    // Trigger animation if enabled
    LaunchedEffect(enableAnimation) {
        if (enableAnimation) {
            delay(animationDelay)
            startAnimation = true
        }
    }

    // Fade-in animation
    val animatedAlpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(
            durationMillis = animationDuration,
            easing = FastOutSlowInEasing
        ),
        label = "FadeIn"
    )

    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall.copy(
            color = colorScheme.onBackground,
            fontSize = UtilityScreenSize.adaptiveFontSize(
                phoneSp = phoneFontSize,
                tabletSp = tabletFontSize
            ),
            fontWeight = fontWeight
        ),
        textAlign = textAlign,
        modifier = modifier.alpha(animatedAlpha)
    )
}
