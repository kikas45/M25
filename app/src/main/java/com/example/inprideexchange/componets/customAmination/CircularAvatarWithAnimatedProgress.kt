package com.example.inprideexchange.componets.customAmination

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize
import kotlin.math.cos
import kotlin.math.sin
import coil.compose.AsyncImagePainter
import androidx.compose.runtime.*
import coil.compose.AsyncImage


@Composable
fun CircularAvatarWithAnimatedProgress(
    imageUrl: String?,
    fallbackName: String,
    progress: Float, // from ViewModel
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.LightGray,
) {
    val avatarSize = UtilityScreenSize.adaptiveHeight(80.dp, 120.dp)
    val ringPadding = UtilityScreenSize.adaptiveHeight(4.dp, 8.dp)
    val initial = fallbackName.firstOrNull()?.uppercase() ?: ""
    val progressColor = MaterialTheme.colorScheme.primary

    var isImageLoaded by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.size(avatarSize + ringPadding * 2),
        contentAlignment = Alignment.Center
    ) {

        AsyncImage(
            model = imageUrl,
            contentDescription = "Avatar",
            modifier = Modifier
                .size(avatarSize)
                .clip(CircleShape)
                .background(backgroundColor),
            contentScale = ContentScale.Crop,
            onState = { state ->
                isImageLoaded = state is AsyncImagePainter.State.Success
            }
        )

        if (!isImageLoaded) {
            Box(
                modifier = Modifier
                    .size(avatarSize)
                    .clip(CircleShape)
                    .background(backgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initial,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        Canvas(modifier = Modifier.size(avatarSize + ringPadding * 2)) {
            val strokeWidth = 2.dp.toPx()
            val radius = size.minDimension / 2
            val innerRadius = radius - strokeWidth / 2

            // Circular arc
            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = progress * 360f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            // Moving ball
            if (progress < 0.999f) {
                val angleRad = Math.toRadians((-90f + progress * 360f).toDouble())
                val centerX = size.width / 2
                val centerY = size.height / 2
                val ballX = centerX + innerRadius * cos(angleRad).toFloat()
                val ballY = centerY + innerRadius * sin(angleRad).toFloat()

                drawCircle(progressColor.copy(alpha = 0.1f), strokeWidth * 5.2f, Offset(ballX, ballY))
                drawCircle(progressColor, strokeWidth * 2.1f, Offset(ballX, ballY))
            }
        }
    }
}




/*
@Composable
fun CircularAvatarWithAnimatedProgress(
    imageUrl: String?,
    fallbackName: String,
    progress: Float, // provided by ViewModel
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.LightGray,
) {
    val avatarSize = UtilityScreenSize.adaptiveHeight(80.dp, 120.dp)
    val ringPadding = UtilityScreenSize.adaptiveHeight(4.dp, 8.dp)
    val initial = fallbackName.firstOrNull()?.uppercase() ?: ""
    val progressColor = MaterialTheme.colorScheme.primary

    var isImageLoaded by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.size(avatarSize + ringPadding * 2),
        contentAlignment = Alignment.Center
    ) {

        AsyncImage(
            model = imageUrl,
            contentDescription = "Avatar",
            modifier = Modifier
                .size(avatarSize)
                .clip(CircleShape)
                .background(backgroundColor),
            contentScale = ContentScale.Crop,
            onState = { state ->
                isImageLoaded = state is AsyncImagePainter.State.Success
            }
        )

        if (!isImageLoaded) {
            // Fallback text while loading or on error
            Box(
                modifier = Modifier
                    .size(avatarSize)
                    .clip(CircleShape)
                    .background(backgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initial,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        // Circular progress
        Canvas(modifier = Modifier.size(avatarSize + ringPadding * 2)) {
            val strokeWidth = 2.dp.toPx()
            val radius = size.minDimension / 2
            val innerRadius = radius - strokeWidth / 2

            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = progress * 360f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            if (progress < 0.999f) {
                val angleRad = Math.toRadians((-90f + progress * 360f).toDouble())
                val centerX = size.width / 2
                val centerY = size.height / 2
                val ballX = centerX + innerRadius * cos(angleRad).toFloat()
                val ballY = centerY + innerRadius * sin(angleRad).toFloat()

                drawCircle(progressColor.copy(alpha = 0.1f), strokeWidth * 5.2f, Offset(ballX, ballY))
                drawCircle(progressColor, strokeWidth * 2.1f, Offset(ballX, ballY))
            }
        }
    }
}

*/
