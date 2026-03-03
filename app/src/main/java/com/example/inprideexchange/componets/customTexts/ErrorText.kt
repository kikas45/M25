package com.example.inprideexchange.componets.customTexts

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import com.example.inprideexchange.Utils.UtilityScreenSize

@Composable
fun ErrorText(
    text: String,
    visible: Boolean,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = true,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        Text(
            text = text,
            color = if (visible) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.error.copy(
                alpha = 0f
            ),
            fontSize = UtilityScreenSize.adaptiveFontSize(
                phoneSp = 13.sp,
                tabletSp = 15.sp
            ),
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = UtilityScreenSize.adaptiveMargin(5.dp, 10.dp),
                    top = UtilityScreenSize.adaptiveMargin(4.dp, 6.dp)
                )
        )
    }
}


/*
@Composable
fun ErrorText(
    text: String,
    visible: Boolean
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(),     // optional
        exit = fadeOut()      // optional
    ) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.error,
            fontSize = 12.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, top = 4.dp)
        )
    }
}
*/


/*@Composable
fun ErrorText(
    text: String,
    visible: Boolean
) {
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(250),
        label = "errorAlpha"
    )

    Text(
        text = text,
        color = MaterialTheme.colorScheme.error,
        fontSize = 12.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, top = 4.dp)
            .alpha(alpha)
    )
}*/


/*
@Composable
fun ErrorText(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.error,
        fontSize = 12.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 4.dp, top = 4.dp)
    )
}
*/
