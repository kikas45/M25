package com.example.inprideexchange.componets.customInputFields

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityImagesSeize
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes

@Composable
fun CustomInputFieldForInformationPage(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    autoFocus: Boolean = false,
    onInteracted: (() -> Unit)? = null
) {
    var isFocused by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }
    val colorScheme = MaterialTheme.colorScheme

    val isValid = value.isNotBlank()

    /* -------------------------
     * Outline (VISIBLE in light theme)
     * ------------------------- */
    val borderColor by animateColorAsState(
        targetValue = when {
            isFocused -> colorScheme.primary
            isValid -> colorScheme.primary.copy(alpha = 0.7f)
            else -> colorScheme.outline   // ✅ FIXED
        },
        animationSpec = tween(250)
    )

    val borderWidth by animateDpAsState(
        targetValue = if (isFocused) 1.5.dp else UtilityScreenSize.adaptiveBorder(),
        animationSpec = tween(200)
    )

    /* -------------------------
     * Background feedback
     * ------------------------- */
    val backgroundAlpha by animateFloatAsState(
        targetValue = if (isFocused) 0.06f else 0f,
        animationSpec = tween(250)
    )

    val backgroundColor = colorScheme.surface
        .compositeOver(colorScheme.primary.copy(alpha = backgroundAlpha))

    /* -------------------------
     * Placeholder animation
     * ------------------------- */
    val placeholderAlpha by animateFloatAsState(
        targetValue = if (value.isEmpty()) {
            if (isFocused) 0.6f else 1f
        } else 0f,
        animationSpec = tween(150)
    )

    LaunchedEffect(autoFocus) {
        if (autoFocus) focusRequester.requestFocus()
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(UtilityScreenSize.adaptiveHeight(55.dp, 68.dp))
            .background(backgroundColor, AppShapes.Rounded12)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = AppShapes.Rounded12
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            BasicTextField(
                value = value,
                singleLine = true,
                onValueChange = { newText ->
                    // 🚫 BLOCK SPACES
                    val filtered = newText.replace(" ", "")
                    onInteracted?.invoke()
                    onValueChange(filtered)
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 20.dp)
                    .focusRequester(focusRequester)
                    .onFocusChanged { isFocused = it.isFocused },
                textStyle = TextStyle(
                    fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface,
                    letterSpacing = 0.sp // 🚫 NO character spacing
                ),
                cursorBrush = SolidColor(colorScheme.primary),
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (value.isEmpty()) {
                            Text(
                                text = "Enter $label",
                                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 18.sp),
                                color = colorScheme.onSurfaceVariant,
                                modifier = Modifier.alpha(placeholderAlpha)
                            )
                        }
                        innerTextField()
                    }
                }
            )

            if (value.isNotEmpty() && isFocused) {
                UtilityImagesSeize.ResponsiveCircularVectorIcon(
                    imageVector = Icons.Default.Close,
                    targetSize = 18f,
                    minSize = 12f,
                    maxSize = 20f,
                    backgroundColor = colorScheme.surfaceVariant,
                    tint = colorScheme.onSurface,
                    modifier = Modifier
                        .padding(end = 14.dp)
                        .clickable {
                            onInteracted?.invoke()
                            onValueChange("")
                        }
                )
            }
        }
    }
}
