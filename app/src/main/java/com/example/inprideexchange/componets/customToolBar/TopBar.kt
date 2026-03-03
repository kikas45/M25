package com.example.inprideexchange.componets.customToolBar

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.R
import com.example.inprideexchange.componets.buttons.CircularIconButton

@Composable
fun TopBar(
    onBack: () -> Unit,
    showChatIcon: Boolean = false,
    onChat: (() -> Unit)? = null
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp

    // Adaptive sizing
    val buttonSize = when {
        screenWidth < 600 -> 40.dp
        screenWidth < 840 -> 44.dp
        else -> 50.dp
    }
    val iconSize = buttonSize * 0.5f

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 14.dp).padding(top = 40.dp, bottom = 0.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        CircularIconButton(
            iconRes = R.drawable.ic_back_arrow,
            onClick = onBack,
            buttonSize = buttonSize,
            iconSize = iconSize
        )

        if (showChatIcon) {
            CircularIconButton(
                iconRes = R.drawable.ic_chat_users,
                onClick = { onChat?.invoke() },
                buttonSize = buttonSize,
                iconSize = iconSize
            )
        } else {
            Spacer(modifier = Modifier.width(buttonSize))
        }
    }
}
