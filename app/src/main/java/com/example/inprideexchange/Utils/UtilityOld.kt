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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.regex.Pattern

class UtilityOld {

    companion object {

        fun isValidEmail(email: String): Boolean {
            val emailPattern =
                "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?"
            return Pattern.compile(emailPattern).matcher(email).matches()
        }


        // ✅ for al Text font sizing
        @Composable
        fun responsiveFontSize(
            baseFontSize: Float = 16f,
            minSp: Float = 14f,
            maxSp: Float = 32f  // Increased max for tablets
        ): TextUnit {
            val config = LocalConfiguration.current

            // Better scaling for modern devices
            val widthScale = config.screenWidthDp.toFloat() / 360f  // 360dp = small phone baseline
            val heightScale = config.screenHeightDp.toFloat() / 800f // 800dp = small phone height

            val scale = (widthScale + heightScale) / 2f
            val scaledFont = baseFontSize * scale

            return scaledFont.coerceIn(minSp, maxSp).sp
        }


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
            modifier: Modifier = Modifier.Companion,
            contentDescription: String = "Image",
            contentScale: ContentScale = ContentScale.Companion.Fit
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
            backgroundColor: Color = Color.Companion.Transparent, // Circle background, can be transparent
            targetPadding: Float = 4f,          // Padding inside circle (space around icon)
            minPadding: Float = 2f,
            maxPadding: Float = 11f,
            tint: Color = Color.Companion.Unspecified,    // For icon tinting
            modifier: Modifier = Modifier.Companion,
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
                contentAlignment = Alignment.Companion.Center
            ) {
                Icon(
                    painter = painterResource(id = imageRes),
                    contentDescription = contentDescription,
                    modifier = Modifier.Companion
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
            backgroundColor: Color = Color.Companion.Transparent,
            targetPadding: Float = 4f,
            minPadding: Float = 2f,
            maxPadding: Float = 11f,
            tint: Color = Color.Companion.Unspecified,
            modifier: Modifier = Modifier.Companion,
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
                contentAlignment = Alignment.Companion.Center
            ) {
                Icon(
                    imageVector = imageVector,
                    contentDescription = contentDescription,
                    modifier = Modifier.Companion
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
            backgroundColor: Color = Color.Companion.Transparent, // Gray, Blue, or Transparent
            targetPadding: Float = 8f,          // Perfect padding on Infinix
            minPadding: Float = 4f,             // Smaller padding on small phones
            maxPadding: Float = 16f,            // Larger padding on tablets
            contentDescription: String = "Circular Image",
            modifier: Modifier = Modifier.Companion,
            contentScale: ContentScale = ContentScale.Companion.Crop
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
                contentAlignment = Alignment.Companion.Center
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = contentDescription,
                    modifier = Modifier.Companion
                        .size(responsiveSize)
                        .clip(CircleShape),
                    contentScale = contentScale
                )
            }
        }





        // ✅ FOR TOP SPACING (headers, logos, main content)
        @Composable
        fun responsiveTopSpacing(
            targetedDevice: Float = 60f,    // Usually larger for visual hierarchy
            minDp: Float = 40f,
            maxDp: Float = 180f
        ): Dp {
            val config = LocalConfiguration.current

            // Use the same pattern as your other responsive functions
            val widthScale = config.screenWidthDp.toFloat() / 360f  // Infinix baseline
            val heightScale = config.screenHeightDp.toFloat() / 800f
            val scale = (widthScale + heightScale) / 2f

            val scaled = targetedDevice * scale
            return scaled.coerceIn(minDp, maxDp).dp
        }




        @Composable
        fun responsivePaddingStart(
            basePadding: Float,     // e.g. 20f for normal phone baseline
            minDp: Float = basePadding * 0.7f,
            maxDp: Float = basePadding * 2.0f  // slightly less aggressive than vertical version
        ): Dp {
            val config = LocalConfiguration.current
            val screenWidth = config.screenWidthDp.toFloat()

            // 📏 Reference baseline (e.g. Infinix Smart 8 ≈ 360dp width)
            val referenceWidth = 360f

            // Scale purely based on width
            val widthScale = screenWidth / referenceWidth

            // 🎨 Apply easing for smoother scaling (avoid harsh jumps)
            val easedScale = 1f + (widthScale - 1f) * 0.75f

            // 🧮 Apply scale
            val scaledPadding = basePadding * easedScale

            // 🛡️ Clamp to safe range
            return scaledPadding.coerceIn(minDp, maxDp).dp
        }








        @Composable
        fun responsivePaddingDP(
            basePadding: Float,     // target for a 360dp phone
            minDp: Float = basePadding * 0.7f,
            maxDp: Float = basePadding * 2.5f  // allows bigger expansion on tablets
        ): Dp {
            val config = LocalConfiguration.current
            val screenWidth = config.screenWidthDp.toFloat()
            val screenHeight = config.screenHeightDp.toFloat()

            // 📏 Reference (Infinix Smart 8 ≈ 360×800dp)
            val referenceWidth = 360f
            val referenceHeight = 800f

            val widthScale = screenWidth / referenceWidth
            val heightScale = screenHeight / referenceHeight

            // 📈 Weighted scaling: 70% width, 30% height
            val scale = ((widthScale * 0.7f) + (heightScale * 0.3f))
                .coerceIn(0.8f, 2.2f) // allow up to 2.2× on tablets/foldables

            // 🎨 Easing: softens jump but still noticeable on large screens
            val easedScale = 1f + (scale - 1f) * 0.75f

            val scaledPadding = basePadding * easedScale
            return scaledPadding.coerceIn(minDp, maxDp).dp
        }



        @Composable
        fun responsiveHeight(
            baseHeight: Float = 48f,
            minDp: Float = 48f,
            maxDp: Float = 80f
        ): Dp {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 720f
            val heightScale = config.screenHeightDp.toFloat() / 1600f
            var scaled = baseHeight * (widthScale + heightScale) / 2f
            if (config.smallestScreenWidthDp >= 600) scaled *= 1.3f
            return scaled.coerceIn(minDp, maxDp).dp
        }






        ///// Below requires testing and optimization
        ///// Below requires testing and optimization
        // for button

        @Composable
        fun responsivePadding(
            basePadding: Float = 8f,
            minDp: Float = 6f,
            maxDp: Float = 28f
        ): Dp {
            val config = LocalConfiguration.current
            val w = config.screenWidthDp.toFloat()
            val h = config.screenHeightDp.toFloat()

            // Unified scale (800dp + responds smoother)
            val scale = ((w * 0.65f) + (h * 0.35f)) / 800f

            // Non-linear soft boost (prevents lag on large screens)
            val boostedScale = scale * (1f + (scale - 1f) * 0.6f)

            var scaled = basePadding * boostedScale

            // Add tablet bonus (same as responsiveHeight)
            if (config.smallestScreenWidthDp >= 600) {
                scaled *= 1.22f
            }

            return scaled.coerceIn(minDp, maxDp).dp
        }


        @Composable
        fun responsiveBorder(
            baseBorder: Float = 0.9f,
            minDp: Float = 0.7f,
            maxDp: Float = 1.5f
        ): Dp {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 720f
            val scaled = baseBorder * widthScale
            return scaled.coerceIn(minDp, maxDp).dp
        }

        @Composable
        fun responsiveWidthFraction(
            baseFraction: Float = 1f,
            minFraction: Float = 0.6f,
            maxFraction: Float = 1f
        ): Float {
            val config = LocalConfiguration.current
            val scale = config.screenWidthDp.toFloat() / 720f
            return (baseFraction * scale).coerceIn(minFraction, maxFraction)
        }

        // ✅ Input Field Specific Functions
        @Composable
        fun responsiveInputHeight(
            baseHeight: Float = 56f,
            minDp: Float = 48f,
            maxDp: Float = 72f
        ): Dp {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 720f
            val heightScale = config.screenHeightDp.toFloat() / 1600f
            var scaled = baseHeight * (widthScale + heightScale) / 2f
            if (config.smallestScreenWidthDp >= 600) scaled *= 1.2f // tablet boost
            return scaled.coerceIn(minDp, maxDp).dp
        }

        @Composable
        fun responsiveInputPadding(
            basePadding: Float = 8f,
            minDp: Float = 6f,
            maxDp: Float = 16f
        ): Dp {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 720f
            val heightScale = config.screenHeightDp.toFloat() / 1600f
            val scaled = basePadding * (widthScale + heightScale) / 2f
            return scaled.coerceIn(minDp, maxDp).dp
        }

        @Composable
        fun responsiveInputBorder(
            baseBorder: Float = 1f,
            minDp: Float = 0.8f,
            maxDp: Float = 1.5f
        ): Dp {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 720f
            val scaled = baseBorder * widthScale
            return scaled.coerceIn(minDp, maxDp).dp
        }

        @Composable
        fun responsiveInputCornerRadius(
            baseRadius: Float = 8f,
            minDp: Float = 6f,
            maxDp: Float = 16f
        ): Dp {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 720f
            val scaled = baseRadius * widthScale
            return scaled.coerceIn(minDp, maxDp).dp
        }

        @Composable
        fun responsiveInputTextSize(
            baseFontSize: Float = 16f,
            minSp: Float = 14f,
            maxSp: Float = 20f
        ): TextUnit {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 720f
            val heightScale = config.screenHeightDp.toFloat() / 1600f
            val scale = (widthScale + heightScale) / 2f
            val scaledFont = baseFontSize * scale * 1.1f
            return scaledFont.coerceIn(minSp, maxSp).sp
        }

        @Composable
        fun responsivePlaceholderSize(
            baseFontSize: Float = 14f,
            minSp: Float = 12f,
            maxSp: Float = 18f
        ): TextUnit {
            val config = LocalConfiguration.current
            val widthScale = config.screenWidthDp.toFloat() / 720f
            val heightScale = config.screenHeightDp.toFloat() / 1600f
            val scale = (widthScale + heightScale) / 2f
            val scaledFont = baseFontSize * scale
            return scaledFont.coerceIn(minSp, maxSp).sp
        }



    }
}