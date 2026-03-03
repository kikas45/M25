package com.example.inprideexchange.componets.customKeyBoard
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.Utils.UtilityScreenSize




@Composable
fun KeypadOutlinedIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val (idleBg, pressedBg, contentColor) = keypadOutlinedColors()

    val bgColor by animateColorAsState(
        targetValue = if (isPressed) pressedBg else idleBg,
        label = "IconKeypadPress"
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
            .combinedClickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = {
                    vibrateKeypad(context)
                    onClick()
                },
                onLongClick = {
                    vibrateKeypad(context)
                    onLongClick?.invoke()
                }
            ),
        contentAlignment = Alignment.Center
    ) {

        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = contentColor,
            modifier = Modifier.size(UtilityScreenSize.adaptiveMargin(phoneDp = 26.dp, tabletDp = 26.dp))
        )
    }
}
