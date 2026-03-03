package com.example.inprideexchange.componets.customKeyBoard

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize



@Composable
fun KeypadButton(
    value: String,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val (idleBg, pressedBg, textColor) = keypadColors()

    val bgColor by animateColorAsState(
        targetValue = if (isPressed) pressedBg else idleBg,
        label = "KeypadPress"
    )

    Box(
        modifier = modifier
            .size(
                UtilityScreenSize.adaptiveMargin(
                    phoneDp = 72.dp,
                    tabletDp = 88.dp
                )
            )
            .clip(CircleShape)
            .background(bgColor)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                vibrateKeypad(context)
                onClick(value)

              ///  haptic.performHapticFeedback(HapticFeedbackType.LongPress)

            }


        ,
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = value,
            color = textColor,
            fontSize = UtilityScreenSize.adaptiveFontSize(
                phoneSp = 25.sp,
                tabletSp = 28.sp
            ),
            fontWeight = FontWeight.Medium
        )
    }
}

