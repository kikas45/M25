package com.example.inprideexchange.UserLoginComponets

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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes

@Composable
fun BlueButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    filled: Boolean = false,
    fontSize: TextUnit? = null
) {
    val shape = AppShapes.Circle

    // 🎨 Use adaptive Material 3 color tokens
    val primaryColor = MaterialTheme.colorScheme.primary
    val onPrimaryColor = MaterialTheme.colorScheme.onPrimary
    val backgroundColor = if (filled) primaryColor else Color.Transparent
    val textColor = if (filled) onPrimaryColor else primaryColor

    val interactionSource = remember { MutableInteractionSource() }

    val dynamicHeight = UtilityScreenSize.adaptiveHeight()
    val borderWidth = if (filled) 0.dp else UtilityScreenSize.adaptiveBorder()

    Box(
        modifier = modifier
            .fillMaxWidth(UtilityScreenSize.adaptiveWidthFraction())
            .clip(shape)
            .height(dynamicHeight)
            .background(backgroundColor)
            .border(borderWidth, primaryColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(
                    bounded = true,
                    color = if (filled)
                        onPrimaryColor.copy(alpha = 0.3f)
                    else
                        primaryColor.copy(alpha = 0.2f)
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
