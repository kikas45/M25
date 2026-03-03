package com.example.inprideexchange.componets.buttons

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes
import com.example.inprideexchange.ui.theme.BrandText


@Composable
fun ProceedOutlinedButton(
    text: String,
    isEnabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val primary = MaterialTheme.colorScheme.primary
    val disabledBorder = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)

    val borderColor by animateColorAsState(
        targetValue = if (isEnabled) primary else disabledBorder,
        label = "outlinedBorderAnim"
    )

    val shape = AppShapes.Round6dp
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .fillMaxWidth(
                UtilityScreenSize.adaptiveWidthFraction(
                    phoneFraction = 0.48f,
                    tabletFraction = 0.68f
                )
            )
            .clip(shape)
            .height(UtilityScreenSize.adaptiveHeight())
            .background(MaterialTheme.colorScheme.surface) // Transparent look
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
                    color = primary.copy(alpha = 0.25f)
                ),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = text,
            color =   BrandText.heroAsh(),
            fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 18.sp),
            fontWeight = FontWeight.SemiBold
        )

    }
}
