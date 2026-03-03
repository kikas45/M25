import androidx.compose.animation.core.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.R
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes


@Composable
fun SimpleConstraintTopBar(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onBackground,
    enableBackShake: Boolean = true
) {
    val haptic = LocalHapticFeedback.current

    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .height(
                UtilityScreenSize.adaptiveHeight(phoneDp = 49.dp, tabletDp = 64.dp)
            )
    ) {
        val (backBtn, titleText) = createRefs()

        val iconSize = UtilityScreenSize.adaptiveIconSize(25.dp, 35.dp)
        val paddingIcon = UtilityScreenSize.adaptiveMargin(2.dp, 4.dp)
        val backStartMargin = UtilityScreenSize.adaptiveMargin(16.dp, 38.dp)
        val titleStartMargin = UtilityScreenSize.adaptiveMargin(8.dp, 16.dp)
        val titleEndMargin = UtilityScreenSize.adaptiveMargin(16.dp, 20.dp)
        val titleFontSize = UtilityScreenSize.adaptiveFontSize(18.sp, 30.sp)
        val letterSpacing = UtilityScreenSize.adaptiveFontSize(0.1.sp, 0.3.sp)

        // -------------------------------
        // Back arrow shake animation
        // -------------------------------
        val offsetX by rememberInfiniteTransition().animateFloat(
            initialValue = 0f,
            targetValue = if (enableBackShake) 5f else 0f,
            animationSpec = infiniteRepeatable(
                animation = keyframes {
                    durationMillis = 600
                    0f at 0
                    5f at 200
                    -5f at 400
                    0f at 600
                },
                repeatMode = RepeatMode.Restart
            )
        )

        Icon(
            painter = painterResource(id = R.drawable.ic_back_arrow),
            contentDescription = "Back",
            tint = tint,
            modifier = Modifier
                .size(iconSize)
                .clip(AppShapes.Circle)
                .padding(paddingIcon)
               // .offset(x = offsetX.dp)
                .offset(x = 2.dp)
                .clickable {
                    onBack()
                }
                .constrainAs(backBtn) {
                    start.linkTo(parent.start, margin = backStartMargin)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                }
        )

        Text(
            text = title,
            fontSize = titleFontSize,
            letterSpacing = letterSpacing,
            maxLines = 1,
            modifier = Modifier.constrainAs(titleText) {
                start.linkTo(backBtn.end, margin = titleStartMargin)
                end.linkTo(parent.end, margin = titleEndMargin)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
                width = Dimension.fillToConstraints
            }
        )
    }
}
