package com.example.inprideexchange.componets.customLogos

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.R



@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun InPrideLogoImage(
    modifier: Modifier = Modifier,
    maxWidthFraction: Float = 0.5f  // 🧠 default = 50% of container width
) {
    BoxWithConstraints(modifier = modifier) {
        val logoWidth = (maxWidth * maxWidthFraction)
            .coerceIn(140.dp, 250.dp)

        Image(
            painter = painterResource(id = R.drawable.logo_in_pride_blue),
            contentDescription = "InPride Logo",
            modifier = Modifier.size(
                width = logoWidth,
                height = logoWidth * 0.32f
            )
        )
    }
}




/*
@Composable
fun InPrideLogoImage(
    modifier: Modifier = Modifier
) {
    val config = LocalConfiguration.current
    val screenWidth = config.screenWidthDp

    // ✅ Dynamically scale image (just like old XML width="0dp" + margin)
    val logoWidth = (screenWidth * 0.50f)   // 50% of screen width
        .coerceIn(140f, 250f)               // safe min & max range
        .dp

    Image(
        painter = painterResource(id = R.drawable.logo_in_pride_blue),
        contentDescription = "InPride Logo",
        modifier = modifier.size(width = logoWidth, height = (logoWidth * 0.32f)) // auto height ratio
    )
}
*/
