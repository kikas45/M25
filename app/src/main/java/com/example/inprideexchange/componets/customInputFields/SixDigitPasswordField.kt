package com.example.inprideexchange.componets.customInputFields

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.R
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes

@Composable
fun SixDigitPasswordField(
    passwordValue: TextFieldValue,
    onPasswordChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Enter PIN",
    autoFocus: Boolean = true,
    maskCharacter: String = "●",
    onFocusChanged: (Boolean) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val keyboardController = LocalSoftwareKeyboardController.current
    val isDarkTheme = isSystemInDarkTheme()

    var isFocused by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }

    val length = passwordValue.text.length
    val isValid = length == 6

    /* -------------------------
     * BORDER — DARK THEME SAFE
     * ------------------------- */
    val borderColor by animateColorAsState(
        targetValue = when {
            isFocused -> colorScheme.primary

            isValid -> if (isDarkTheme) {
                colorScheme.primary       // 👈 FULL strength in dark theme
            } else {
                colorScheme.primary.copy(alpha = 0.7f)
            }

            else -> colorScheme.outline
        },
        animationSpec = tween(250),
        label = "pinBorderColor"
    )

    val borderWidth by animateDpAsState(
        targetValue = when {
            isFocused -> 1.5.dp
            isValid -> UtilityScreenSize.adaptiveBorder() + 0.5.dp
            else -> UtilityScreenSize.adaptiveBorder()
        },
        animationSpec = tween(200),
        label = "pinBorderWidth"
    )

    /* -------------------------
     * BACKGROUND FEEDBACK
     * ------------------------- */
    val backgroundAlpha by animateFloatAsState(
        targetValue = if (isFocused) 0.06f else 0f,
        animationSpec = tween(250),
        label = "pinBgAlpha"
    )

    val backgroundColor = colorScheme.surface
        .compositeOver(colorScheme.primary.copy(alpha = backgroundAlpha))

    /* -------------------------
     * PLACEHOLDER (typing-aware)
     * ------------------------- */
    val placeholderAlpha by animateFloatAsState(
        targetValue = when {
            passwordValue.text.isNotEmpty() -> 0f   // hide ONLY when typing
            isFocused -> 0.6f
            else -> 1f
        },
        animationSpec = tween(150),
        label = "pinPlaceholderAlpha"
    )

    /* -------------------------
     * MASKING
     * ------------------------- */
    val visualTransformation = if (passwordVisible) {
        VisualTransformation.None
    } else {
        PasswordVisualTransformation(mask = maskCharacter.first())
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(UtilityScreenSize.adaptiveHeight(55.dp, 65.dp))
            .background(backgroundColor, AppShapes.Rounded12)
            .border(borderWidth, borderColor, AppShapes.Rounded12)
            .onFocusChanged {
                isFocused = it.isFocused
                onFocusChanged(it.isFocused)
            },
        contentAlignment = Alignment.CenterStart
    ) {
        val startPadding = UtilityScreenSize.adaptiveWidth(20.dp, 24.dp)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = startPadding, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            /* -------------------------
             * TEXT FIELD + PLACEHOLDER
             * ------------------------- */
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {

                if (passwordValue.text.isEmpty()) {
                    Text(
                        text = placeholder,
                        color = colorScheme.onSurfaceVariant,
                        modifier = Modifier.alpha(placeholderAlpha)
                    )
                }

                NoKeyboardTextField(
                    value = passwordValue,
                    autoFocus = autoFocus,
                    visualTransformation = visualTransformation,
                    onValueChange = { newValue ->
                        val filtered = newValue.text.filter(Char::isDigit)

                        if (filtered.length <= 6) {
                            onPasswordChange(newValue.copy(text = filtered))
                        } else {
                            keyboardController?.hide()
                        }
                    }
                )
            }

            /* -------------------------
             * VISIBILITY TOGGLE
             * ------------------------- */
            if (passwordValue.text.isNotEmpty()) {
                Icon(
                    painter = painterResource(
                        if (passwordVisible)
                            R.drawable.ic_icon_visibile
                        else
                            R.drawable.ic_not_visibility_off_24
                    ),
                    contentDescription = "Toggle PIN visibility",
                    tint = colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .clickable { passwordVisible = !passwordVisible }
                )
            }
        }
    }
}
