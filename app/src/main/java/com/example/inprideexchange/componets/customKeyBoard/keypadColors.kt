package com.example.inprideexchange.componets.customKeyBoard

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.inprideexchange.ui.theme.BrandText


@Composable
fun keypadColors(): Triple<Color, Color, Color> {
    val scheme = MaterialTheme.colorScheme
    return Triple(
        scheme.surfaceVariant.copy(alpha = 0.7f),
        scheme.surfaceVariant.copy(alpha =1f),
        scheme.onSurface
    )
}


@Composable
fun keypadOutlinedColors(): Triple<Color, Color, Color> {
    val scheme = MaterialTheme.colorScheme
    return Triple(
        scheme.surfaceVariant.copy(alpha = 0.0f),
        scheme.surfaceVariant.copy(alpha =0.2f),
        BrandText.heroAsh()
    )
}


