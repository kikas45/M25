package com.example.inprideexchange.componets.progressbars


import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.*
import androidx.compose.ui.draw.alpha
import com.example.inprideexchange.Utils.UtilityScreenSize


@Composable
fun AnimatedTopProgressBar(
    visible: Boolean, modifier: Modifier = Modifier
) {

    val pgrWidth = UtilityScreenSize.adaptiveHeight(phoneDp = 2.dp, tabletDp = 3.dp)

    val animatedHeight by animateDpAsState(
        targetValue = if (visible) pgrWidth else 0.dp, label = "progressHeight"
    )

    val animatedAlpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f, label = "progressAlpha"
    )

    Box(
        modifier = modifier
            .height(animatedHeight)
            .fillMaxWidth()
            .alpha(animatedAlpha)
    ) {
        if (visible) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
            )
        }
    }
}
