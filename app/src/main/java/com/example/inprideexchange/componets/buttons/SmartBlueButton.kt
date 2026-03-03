package com.example.inprideexchange.componets.buttons
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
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
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes


@Composable
fun SmartBlueButton(
    text: String,
    isEnabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val onPrimary = MaterialTheme.colorScheme.onPrimary
    val disabledBg = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
    val disabledContent = MaterialTheme.colorScheme.onSurfaceVariant

    val backgroundColor by animateColorAsState(
        targetValue = if (isEnabled) primary else disabledBg,
        label = "buttonBgAnim"
    )
    val textColor by animateColorAsState(
        targetValue = if (isEnabled) onPrimary else disabledContent,
        label = "buttonTextAnim"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isEnabled) primary else disabledBg,
        label = "buttonBorderAnim"
    )

    val shape = AppShapes.Circle
    val interactionSource = remember { MutableInteractionSource() }

    // ✅ Apply shadow conditionally and before clip
    val shadowModifier = Modifier.shadow(
        elevation = if (isEnabled) 6.dp else 2.dp,
        shape = shape,
        clip = false
    )

    Box(
        modifier = modifier
            .then(shadowModifier)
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
                enabled = isEnabled,
                interactionSource = interactionSource,
                indication = ripple(
                    bounded = true,
                    color = onPrimary.copy(alpha = if (isEnabled) 0.3f else 0.15f)
                ),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = UtilityScreenSize.adaptiveFontSize(
                    phoneSp = 16.sp,
                    tabletSp = 18.sp
                ),
                fontWeight = FontWeight.Bold
            )
        )
    }
}


