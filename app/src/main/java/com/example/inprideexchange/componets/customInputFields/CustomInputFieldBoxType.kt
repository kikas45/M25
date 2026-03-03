package com.example.inprideexchange.UserLoginComponets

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
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.Utility
import com.example.inprideexchange.Utils.UtilityImagesSeize
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes
import kotlinx.coroutines.delay

@Composable
fun CustomInputFieldBoxType(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    isEmailField: Boolean = true,
    autoFocus: Boolean = false
) {
    var isFocused by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }
    val colorScheme = MaterialTheme.colorScheme
    val keyboardController = LocalSoftwareKeyboardController.current

    /* -------------------------
     * Validation
     * ------------------------- */
    val isValid = if (isEmailField) {
        Utility.isValidEmail(value)
    } else {
        value.isNotBlank()
    }

    /* -------------------------
     * Outline (VISIBLE IN LIGHT THEME)
     * ------------------------- */
    val borderColor by animateColorAsState(
        targetValue = when {
              isFocused -> colorScheme.primary
          //  isFocused -> colorScheme.primary.copy(alpha = 0.5f)
            isValid -> colorScheme.primary.copy(alpha = 0.7f)
            else -> colorScheme.outline.copy(alpha = 0.4f)
        },
        animationSpec = tween(250),
        label = "loginBorderColor"
    )

    val borderWidth by animateDpAsState(
        targetValue = if (isFocused) 1.dp else UtilityScreenSize.adaptiveBorder(),
        animationSpec = tween(200),
        label = "loginBorderWidth"
    )

    /* -------------------------
     * Background feedback
     * ------------------------- */
    val backgroundAlpha by animateFloatAsState(
        targetValue = if (isFocused) 0.06f else 0f,
        animationSpec = tween(250),
        label = "loginBgAlpha"
    )

    val backgroundColor = colorScheme.surface
        .compositeOver(colorScheme.primary.copy(alpha = backgroundAlpha))

    /* -------------------------
     * Placeholder behavior
     * ------------------------- */
    val placeholderAlpha by animateFloatAsState(
        targetValue = if (value.isEmpty()) {
            if (isFocused) 0.6f else 1f
        } else 0f,
        animationSpec = tween(150),
        label = "loginPlaceholderAlpha"
    )

    /* -------------------------
     * Clear icon background
     * ------------------------- */
    val clearIconBg by animateColorAsState(
        targetValue = if (value.isNotEmpty())
            colorScheme.primary.copy(alpha = 0.15f)
        else
            colorScheme.surfaceVariant,
        animationSpec = tween(200),
        label = "loginClearBg"
    )

    /*
        LaunchedEffect(autoFocus) {
            if (autoFocus) focusRequester.requestFocus()
        }
    */

    LaunchedEffect(isValid, isFocused) {
        if (isValid && isFocused) {
            // wait 2 seconds before hiding
            delay(2000)
            // Only hide if still focused and no text change happened
            if (isFocused) {
                keyboardController?.hide()
                isFocused = false
            }
        }
    }


    val startPadding = UtilityScreenSize.adaptiveWidth(
        phoneDp = 12.dp,
        tabletDp = 17.dp
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(UtilityScreenSize.adaptiveHeight(55.dp, 70.dp))
            // .background(backgroundColor, AppShapes.Rounded12)
            .background(backgroundColor, AppShapes.Round6dp)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = AppShapes.Round6dp
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            /* -------------------------
             * Text field
             * ------------------------- */
            BasicTextField(
                value = value,
                singleLine = true,
                onValueChange = { newValue ->
                    val filtered = if (isEmailField) {
                        newValue.replace(" ", "") // ❌ no spaces
                    } else {
                        newValue
                    }
                    onValueChange(filtered)
                },
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(focusRequester)
                    .onFocusChanged { isFocused = it.isFocused },
                textStyle = TextStyle(
                    fontSize = UtilityScreenSize.adaptiveFontSize(17.sp, 21.sp),
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Normal,
                    color = colorScheme.onSurface,
                    letterSpacing = 0.sp // ❌ no character spacing
                ),
                cursorBrush = SolidColor(colorScheme.primary),
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = startPadding),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                                color = colorScheme.onSurfaceVariant,
                                modifier = Modifier.alpha(placeholderAlpha)
                            )
                        }
                        innerTextField()
                    }
                }
            )

            /* -------------------------
             * Clear button
             * ------------------------- */
            if (value.isNotEmpty()) {
                UtilityImagesSeize.ResponsiveCircularVectorIcon(
                    imageVector = Icons.Default.Close,
                    targetSize = 18f,
                    minSize = 10f,
                    maxSize = 20f,
                    backgroundColor = clearIconBg,
                    tint = colorScheme.onSurface,
                    modifier = Modifier
                        .padding(
                            end = UtilityScreenSize.adaptiveWidth(
                                phoneDp = 12.dp,
                                tabletDp = 16.dp
                            )
                        )
                        .clickable { onValueChange("") }
                )
            }
        }
    }
}
