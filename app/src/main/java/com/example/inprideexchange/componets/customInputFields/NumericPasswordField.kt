package com.example.inprideexchange.componets.customInputFields
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.R
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes

@Composable
fun NumericPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String = "Enter PIN",
    modifier: Modifier = Modifier,
    autoFocus: Boolean = false,
    maskCharacter: String = "●",
    onFocusChanged: (Boolean) -> Unit = {}
) {
    var isFocused by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }
    val colorScheme = MaterialTheme.colorScheme

    val keyboardController = LocalSoftwareKeyboardController.current


    val placeholderAlpha by animateFloatAsState(
        targetValue = if (value.isEmpty()) if (isFocused) 0.6f else 1f else 0f,
        animationSpec = tween(150)
    )

    val backgroundAlpha by animateFloatAsState(
        targetValue = if (isFocused) 0.06f else 0f,
        animationSpec = tween(250)
    )

    val borderColor = if (isFocused) colorScheme.primary else colorScheme.outline
    val borderWidth = if (isFocused) 1.5.dp else UtilityScreenSize.adaptiveBorder()

    val backgroundColor = colorScheme.surface
        .compositeOver(colorScheme.primary.copy(alpha = backgroundAlpha))

    val visualTransformation = if (passwordVisible) VisualTransformation.None
    else PasswordVisualTransformation(mask = maskCharacter.first())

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
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = UtilityScreenSize.adaptiveWidth(20.dp, 24.dp), end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = label,
                        color = colorScheme.onSurfaceVariant,
                        modifier = Modifier.alpha(placeholderAlpha),
                        fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 18.sp)
                    )
                }

                BasicTextField(
                    value = value,
                    onValueChange = { newText ->
                        val filtered = newText.filter { it.isDigit() }
                        if (filtered.length <= 6) onValueChange(filtered)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                        color = colorScheme.onSurface
                    ),
                    visualTransformation = visualTransformation,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done   // ✅ shows ✔ / Enter
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            keyboardController?.hide()
                        }
                    ),
                    cursorBrush = SolidColor(colorScheme.primary)
                )


            }

            if (value.isNotEmpty()) {
                Icon(
                    painter = painterResource(
                        if (passwordVisible) R.drawable.ic_icon_visibile
                        else R.drawable.ic_not_visibility_off_24
                    ),
                    contentDescription = "Toggle visibility",
                    tint = colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .clickable { passwordVisible = !passwordVisible }
                )
            }
        }
    }
}
