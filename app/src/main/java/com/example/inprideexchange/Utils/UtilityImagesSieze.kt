package com.example.inprideexchange.Utils

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import java.util.regex.Pattern

class UtilityImagesSeize {

    companion object {

        // ✅  For Image Rendering
        @Composable
        fun ResponsiveImage(
            imageRes: Int,
            targetWidth: Float,
            targetHeight: Float,
            minWidth: Float = targetWidth * 0.7f,
            maxWidth: Float = targetWidth * 1.5f,
            minHeight: Float = targetHeight * 0.7f,
            maxHeight: Float = targetHeight * 1.5f,
            modifier: Modifier = Modifier,
            contentDescription: String = "Image",
            contentScale: ContentScale = ContentScale.Fit
        ) {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 360f
            val heightScale = config.screenHeightDp.toFloat() / 800f
            val scale = (widthScale + heightScale) / 2f

            val scaledWidth = (targetWidth * scale).coerceIn(minWidth, maxWidth)
            val scaledHeight = (targetHeight * scale).coerceIn(minHeight, maxHeight)

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = contentDescription,
                modifier = modifier.size(
                    width = scaledWidth.dp,
                    height = scaledHeight.dp
                ),
                contentScale = contentScale
            )
        }


        @Composable
        fun ResponsiveCircularIcon(
            imageRes: Int,
            targetSize: Float = 20f,           // Perfect on Infinix baseline
            minSize: Float = targetSize * 0.6f, // Smaller on small phones
            maxSize: Float = targetSize * 1.4f, // Larger on tablets
            backgroundColor: Color = Color.Transparent, // Circle background, can be transparent
            targetPadding: Float = 4f,          // Padding inside circle (space around icon)
            minPadding: Float = 2f,
            maxPadding: Float = 11f,
            tint: Color = Color.Unspecified,    // For icon tinting
            modifier: Modifier = Modifier,
            contentDescription: String = "Circular Icon"
        ) {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 360f  // Infinix Smart 8 baseline
            val heightScale = config.screenHeightDp.toFloat() / 800f
            val scale = (widthScale + heightScale) / 2f

            // Scale icon size and padding responsively
            val responsiveSize = (targetSize * scale).coerceIn(minSize, maxSize).dp
            val responsivePadding = (targetPadding * scale).coerceIn(minPadding, maxPadding).dp

            // Total circle container (icon + padding)
            val totalSize = responsiveSize + responsivePadding * 2

            Box(
                modifier = modifier
                    .size(totalSize)
                    .background(color = backgroundColor, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = imageRes),
                    contentDescription = contentDescription,
                    modifier = Modifier
                        .size(responsiveSize)
                        .clip(CircleShape),
                    tint = tint
                )
            }
        }


        @Composable
        fun ResponsiveCircularVectorIcon(
            imageVector: ImageVector,
            targetSize: Float = 20f,           // Baseline size (e.g., 20.dp on 360dp width)
            minSize: Float = targetSize * 0.6f,
            maxSize: Float = targetSize * 1.4f,
            backgroundColor: Color = Color.Transparent,
            targetPadding: Float = 4f,
            minPadding: Float = 2f,
            maxPadding: Float = 11f,
            tint: Color = Color.Unspecified,
            modifier: Modifier = Modifier,
            contentDescription: String = "Circular Icon"
        ) {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 360f   // Infinix Smart 8 baseline
            val heightScale = config.screenHeightDp.toFloat() / 800f
            val scale = (widthScale + heightScale) / 2f

            val responsiveSize = (targetSize * scale).coerceIn(minSize, maxSize).dp
            val responsivePadding = (targetPadding * scale).coerceIn(minPadding, maxPadding).dp
            val totalSize = responsiveSize + responsivePadding * 2

            Box(
                modifier = modifier
                    .size(totalSize)
                    .background(color = backgroundColor, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = imageVector,
                    contentDescription = contentDescription,
                    modifier = Modifier
                        .size(responsiveSize)
                        .clip(CircleShape),
                    tint = tint
                )
            }
        }


        // ✅ FOR CIRCULAR IMAGES (same width & height)
        @Composable
        fun ResponsiveCircularImage(
            imageRes: Int,
            targetSize: Float = 120f,           // Perfect circle size on Infinix
            minSize: Float = targetSize * 0.7f, // Smaller on small phones (84f)
            maxSize: Float = targetSize * 1.8f, // Larger on tablets (216f)
            backgroundColor: Color = Color.Transparent, // Gray, Blue, or Transparent
            targetPadding: Float = 8f,          // Perfect padding on Infinix
            minPadding: Float = 4f,             // Smaller padding on small phones
            maxPadding: Float = 16f,            // Larger padding on tablets
            contentDescription: String = "Circular Image",
            modifier: Modifier = Modifier,
            contentScale: ContentScale = ContentScale.Crop
        ) {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 360f  // Infinix baseline
            val heightScale = config.screenHeightDp.toFloat() / 800f
            val scale = (widthScale + heightScale) / 2f

            // Calculate responsive size and padding
            val responsiveSize = (targetSize * scale).coerceIn(minSize, maxSize).dp
            val responsivePadding = (targetPadding * scale).coerceIn(minPadding, maxPadding).dp

            Box(
                modifier = modifier
                    .size(responsiveSize + responsivePadding * 2) // Total container size
                    .background(
                        color = backgroundColor,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = contentDescription,
                    modifier = Modifier
                        .size(responsiveSize)
                        .clip(CircleShape),
                    contentScale = contentScale
                )
            }
        }


    }


}