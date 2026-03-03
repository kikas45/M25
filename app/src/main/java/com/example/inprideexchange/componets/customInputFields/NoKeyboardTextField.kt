package com.example.inprideexchange.componets.customInputFields
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation // Import this
import com.example.inprideexchange.Utils.UtilityScreenSize
import kotlinx.coroutines.delay

@Composable
fun NoKeyboardTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    autoFocus: Boolean = true,
    // Add this new parameter
    visualTransformation: VisualTransformation = VisualTransformation.None
) {

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    var isFocused by remember { mutableStateOf(false) }

    // LaunchedEffects for focus/hiding remain identical to previous answer
    // Use an effect to focus initially
    LaunchedEffect(Unit) {
        if (autoFocus) {
            keyboardController?.hide()
            delay(1200)
            focusRequester.requestFocus()
            keyboardController?.hide()

        }
    }

    // *** FIX: Continuously hide the keyboard while focused ***
    LaunchedEffect(isFocused) {
        if (isFocused) {
            // Keep hiding the keyboard as long as focus is present
            while (isFocused) {
                delay(4)
                keyboardController?.hide()
            }
        }
    }


    Box(
        modifier = modifier
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.hide()
            }
    ) {
        BasicTextField(
            value = value,
            onValueChange = {
                onValueChange(it)
                keyboardController?.hide()
            },
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged { focusState ->
                    isFocused = focusState.isFocused
                    keyboardController?.hide()
                },
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            textStyle = TextStyle(
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = UtilityScreenSize.adaptiveFontSize(18.sp, 22.sp),
            ),
            readOnly = false,
            singleLine = true,
            // *** FIX: Apply the provided visual transformation here ***
            visualTransformation = visualTransformation
        )

        if (value.text.isEmpty() && placeholder.isNotEmpty()) {
            Text(
                text = placeholder,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 16.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}



/*
@Composable
fun NoKeyboardTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    autoFocus: Boolean = true,
    isPassword: Boolean = false
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    var isFocused by remember { mutableStateOf(false) }

    // Use an effect to focus initially
    LaunchedEffect(Unit) {
        if (autoFocus) {
            focusRequester.requestFocus()
        }
    }

    // *** FIX: Continuously hide the keyboard while focused ***
    LaunchedEffect(isFocused) {
        if (isFocused) {
            // Keep hiding the keyboard as long as focus is present
            while (isFocused) {
                kotlinx.coroutines.delay(5) // Small delay to aggressively keep it hidden
                keyboardController?.hide()
            }
        }
    }

    Box(
        modifier = modifier
            // Added clickable so the whole box responds to touch to request focus
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.hide()
            }
    ) {
        BasicTextField(
            value = value,
            onValueChange = {
                onValueChange(it)
                keyboardController?.hide() // Hide on every change just in case
            },
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged { focusState ->
                    isFocused = focusState.isFocused
                    keyboardController?.hide()
                },
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            textStyle = androidx.compose.ui.text.TextStyle(
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 18.sp
            ),
            // *** FIX: readOnly is now false to enable the blinking cursor ***
            readOnly = false,
            singleLine = true
        )

        if (value.text.isEmpty() && placeholder.isNotEmpty()) {
            Text(
                text = placeholder,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 16.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
*/





/*

@Composable
fun NoKeyboardTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    autoFocus: Boolean = true,
    isPassword: Boolean = false // This parameter isn't strictly needed here as we use `visibleText` in the parent
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    var isFocused by remember { mutableStateOf(false) }

    // Aggressive keyboard hiding on launch and focus gain
    LaunchedEffect(Unit) {
        if (autoFocus) {
            focusRequester.requestFocus()
        }
    }

    LaunchedEffect(isFocused) {
        if (isFocused) {
            keyboardController?.hide()
        }
    }

    Box(modifier = modifier) {
        BasicTextField(
            value = value,
            onValueChange = {
                onValueChange(it)
                keyboardController?.hide() // Hide on every change just in case
            },
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged { focusState ->
                    isFocused = focusState.isFocused
                    // Hide immediately on any focus change
                    keyboardController?.hide()
                },
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            textStyle = androidx.compose.ui.text.TextStyle(
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 18.sp
            ),
            // Setting readOnly = true tells Android that the IME isn't needed for this field
            readOnly = true,
            singleLine = true
        )

        if (value.text.isEmpty() && placeholder.isNotEmpty()) {
            Text(
                text = placeholder,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 16.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
*/





/*
@Composable
fun NoKeyboardTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    autoFocus: Boolean = true,
    isPassword: Boolean = false
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    var isFocused by remember { mutableStateOf(false) }

    keyboardController?.hide()

    // Aggressive keyboard hiding
    LaunchedEffect(Unit) {
        // Hide keyboard before anything else
        keyboardController?.hide()
        delay(10)
        keyboardController?.hide()

        if (autoFocus) {
            delay(30)
            focusRequester.requestFocus()
            // Hide again after focus
            delay(10)
            keyboardController?.hide()
        }
    }

    // Continuous hiding when focused
    LaunchedEffect(isFocused) {
        keyboardController?.hide()
        if (isFocused) {
            // Hide repeatedly while focused
            keyboardController?.hide()
            while (isFocused) {
                keyboardController?.hide()
                delay(5) // ~60fps
            }
        }
    }

    Box(modifier = modifier) {
        BasicTextField(
            value = value,
            onValueChange = {
                onValueChange(it)
                keyboardController?.hide()
            },
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged { focusState ->
                    val wasFocused = isFocused
                    isFocused = focusState.isFocused

                    // Hide immediately on any focus change
                    keyboardController?.hide()

                    // If gaining focus, start aggressive hiding
                    if (focusState.isFocused && !wasFocused) {
                        keyboardController?.hide()
                    }
                },
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            textStyle = androidx.compose.ui.text.TextStyle(
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 18.sp
            )
        )

        if (value.text.isEmpty() && placeholder.isNotEmpty()) {
            Text(
                text = placeholder,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 16.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

*/
