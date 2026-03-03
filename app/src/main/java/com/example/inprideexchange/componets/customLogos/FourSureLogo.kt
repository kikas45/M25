package com.example.inprideexchange.componets.customLogos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp


@Composable
fun FourSureLogo(
    modifier: Modifier = Modifier,
    width: Dp? = null,
    height: Dp? = null,
    fontSize: TextUnit? = null,
    numberScale: Float = 1.15f, // Control how much larger the "4" should be
    verticalOffset: Dp = 3.dp, // Fine-tune vertical positioning
    horizontalOffset: Dp = (-8).dp // Fine-tune horizontal positioning
) {
    val colorScheme = MaterialTheme.colorScheme

    // Determine the base size for calculations
    val baseSize = when {
        width != null && height != null -> minOf(width, height)
        width != null -> width
        height != null -> height
        else -> 48.dp // Default fallback
    }

    val finalFontSize = fontSize ?: (baseSize.value * 0.4).sp
    val actualWidth = width ?: (baseSize * 2.5f)
    val actualHeight = height ?: baseSize

    val capsuleBg = colorScheme.primary
    val textOnCapsule = colorScheme.onPrimary
    val textColorRight = colorScheme.primary

    Row(
        modifier = modifier
            .width(actualWidth)
            .height(actualHeight),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        // Capsule "4" - with larger font size
        Box(
            modifier = Modifier
                .background(capsuleBg, RoundedCornerShape(actualHeight * 0.12f))
                .padding(
                    horizontal = actualWidth * 0.08f,
                    vertical = actualHeight * 0.04f
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "M",
                color = textOnCapsule,
                fontSize = finalFontSize * numberScale, // Scalable size difference
                fontWeight = FontWeight.Bold
            )
        }

        // "Sure" text - original size with positioning adjustments
        Text(
            text = "25",
            color = textColorRight,
            fontSize = finalFontSize,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(start = actualWidth * 0.09f)
                .offset(x = horizontalOffset, y = verticalOffset)
        )
    }
}

