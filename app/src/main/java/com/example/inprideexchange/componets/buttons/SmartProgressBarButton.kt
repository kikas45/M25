package com.example.inprideexchange.componets.buttons

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.Utility
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes

@Composable
fun SmartProgressBarButton(
    text: String,
    isEnabled: Boolean,
    isLoading: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val onPrimary = MaterialTheme.colorScheme.onPrimary
    val disabledBg = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
    val disabledContent = MaterialTheme.colorScheme.onSurfaceVariant

    // 🔑 Button is disabled while loading
    val effectiveEnabled = isEnabled && !isLoading

    val backgroundColor by animateColorAsState(
        targetValue = if (effectiveEnabled) primary else disabledBg,
        label = "buttonBgAnim"
    )

    val textColor by animateColorAsState(
        targetValue = if (effectiveEnabled) onPrimary else disabledContent,
        label = "buttonTextAnim"
    )

    val borderColor by animateColorAsState(
        targetValue = if (effectiveEnabled) primary else disabledBg,
        label = "buttonBorderAnim"
    )

    val shape = AppShapes.Circle
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .shadow(
                elevation = if (effectiveEnabled) 6.dp else 2.dp,
                shape = shape,
                clip = false
            )
            .fillMaxWidth(UtilityScreenSize.adaptiveWidthFraction())
            .clip(shape)
            .height(UtilityScreenSize.adaptiveHeight())
            .background(backgroundColor)
            .border(
                width = UtilityScreenSize.adaptiveBorder(),
                color = borderColor,
                shape = shape
            )
            .clickable(
                enabled = effectiveEnabled,
                interactionSource = interactionSource,
                indication = ripple(
                    bounded = true,
                    color = onPrimary.copy(alpha = if (effectiveEnabled) 0.3f else 0.15f)
                ),
                onClick = onClick
            )
            .padding(horizontal = 16.dp)
    ) {

        // ✅ Centered text (never moves)
        Text(
            text = text,
            color = textColor,
            modifier = Modifier.align(Alignment.Center),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = UtilityScreenSize.adaptiveFontSize(
                    phoneSp = 16.sp,
                    tabletSp = 18.sp
                ),
                fontWeight = FontWeight.Bold
            )
        )

        // ✅ Loader on the right edge
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.CenterEnd).padding(end = UtilityScreenSize.adaptiveWidth(10.dp, 25.dp))
                    .size(UtilityScreenSize.adaptiveIconSize(20.dp, 32.dp)),
                strokeWidth = UtilityScreenSize.adaptiveWidth(2.dp, 3.dp),
                color = textColor
            )
        }
    }
}
