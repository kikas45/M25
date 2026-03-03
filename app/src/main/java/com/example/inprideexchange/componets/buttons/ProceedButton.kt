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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes


@Composable
 fun ProceedButton(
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

    val shape = AppShapes.Round6dp
    val interactionSource = remember { MutableInteractionSource() }



    Box(
        modifier = modifier
            .fillMaxWidth(UtilityScreenSize.adaptiveWidthFraction(phoneFraction = 0.48f, tabletFraction = 0.68f))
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
            fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 18.sp),
            fontWeight = FontWeight.SemiBold
        )
    }
}







/*
@Composable
 fun ProceedButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Button(
        onClick = onClick,
        modifier = modifier.width(160.dp)
            .height(UtilityScreenSize.adaptiveHeight(45.dp, 56.dp)),
        shape = AppShapes.Round6dp,
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.primary,
            contentColor = colors.onPrimary
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        )
    ) {
        Text(
            text = "Proceed",
            fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 16.sp),
            fontWeight = FontWeight.SemiBold
        )
    }
}
*/
