package com.example.inprideexchange.UserLoginComponets

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityImagesSeize
import com.example.inprideexchange.Utils.UtilityScreenSize


@Composable
fun CustomInputFieldUnderlined(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    autoFocus: Boolean = false,
    onInteracted: (() -> Unit)? = null
) {
    val focusRequester = remember { FocusRequester() }
    val colorScheme = MaterialTheme.colorScheme

    val isTyping = value.isNotEmpty()

    /* -------------------------
     * Background color (primary tint only if text entered)
     * ------------------------- */

    // val backgroundColor = colorScheme.primary.copy(alpha = 0.08f)


    val backgroundColor  = if (isTyping){
       // colorScheme.background
        colorScheme.primary.copy(alpha = 0.02f)
    }else{
        colorScheme.primary.copy(alpha = 0.07f)

    }



    /* -------------------------
     * Divider color (only changes if text entered)
     * ------------------------- */
    val dividerColor by animateColorAsState(
        targetValue = if (isTyping)
            colorScheme.primary.copy(alpha = 0.6f)
        else
            colorScheme.primary.copy(alpha = 0.4f),
        animationSpec = tween(250)
    )


    val dividerThickness by animateDpAsState(
        targetValue = if (isTyping) 1.2.dp else 1.dp,
        animationSpec = tween(200)
    )


    /* -------------------------
     * Placeholder animation
     * ------------------------- */
    val placeholderAlpha by animateFloatAsState(
        targetValue = if (value.isEmpty()) 1f else 0.6f,
        animationSpec = tween(150)
    )

    LaunchedEffect(autoFocus) {
        if (autoFocus) focusRequester.requestFocus()
    }

    Column(modifier = modifier.fillMaxWidth()) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(UtilityScreenSize.adaptiveHeight(48.dp, 60.dp))
                .background(backgroundColor)
                .padding(horizontal = 4.dp),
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
                        // Allow spaces now
                        onInteracted?.invoke()
                        onValueChange(newText)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 2.dp)
                        .focusRequester(focusRequester),
                    textStyle = TextStyle(
                        fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                        fontWeight = FontWeight.Medium,
                        color = colorScheme.onSurface
                    ),
                    cursorBrush = SolidColor(colorScheme.primary),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (value.isEmpty()) {
                                Text(
                                    text = label,
                                    fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 18.sp),
                                    color = colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                                    modifier = Modifier.alpha(placeholderAlpha)
                                )
                            }
                            innerTextField()
                        }
                    }
                )
                if (value.isNotEmpty()) {
                    UtilityImagesSeize.ResponsiveCircularVectorIcon(
                        imageVector = Icons.Default.Close,
                        targetSize = 18f,
                        minSize = 12f,
                        maxSize = 20f,
                        backgroundColor = colorScheme.surfaceVariant,
                        tint = colorScheme.onSurface,
                        modifier = Modifier
                            .padding(end = 4.dp)
                            .clickable {
                                onInteracted?.invoke()
                                onValueChange("")
                            }
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(dividerThickness)
                .background(dividerColor)
        )
    }
}






