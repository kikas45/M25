import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.R
import com.example.inprideexchange.Utils.UtilityImagesSeize
import com.example.inprideexchange.Utils.UtilityScreenSize


@Composable
fun TopBarFlat(
    onBack: () -> Unit,
    showChatIcon: Boolean = false,
    onChat: (() -> Unit)? = null,
    helpText: String = "Help",
    tint: Color = Color.Unspecified
) {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                top = UtilityScreenSize.adaptiveHeight(
                    phoneDp = 4.dp,
                    tabletDp = 18.dp
                )
            )
            .height(
                UtilityScreenSize.adaptiveHeight(
                    phoneDp = 40.dp,
                    tabletDp = 64.dp
                )
            )
    ) {

        val colorScheme = MaterialTheme.colorScheme

        val backBtn = createRef()
        val helpBtn = createRef()

        // -------------------------------------------
        // ADAPTIVE MARGINS & SIZES
        // -------------------------------------------

        val backStartMargin = UtilityScreenSize.adaptiveMargin(
            phoneDp = 12.dp,
            tabletDp = 38.dp
        )

        val helpEndMargin = UtilityScreenSize.adaptiveMargin(
            phoneDp = 20.dp,
            tabletDp = 34.dp
        )

        val helpFontSize = UtilityScreenSize.adaptiveFontSize(
            phoneSp = 16.sp,
            tabletSp = 20.sp
        )


        val adaptiveBackIconSize = UtilityScreenSize.adaptiveIconSize(
            phoneDp = 30.dp,
            tabletDp = 40.dp
        )

        val paddingIcon = UtilityScreenSize.adaptiveMargin(2.dp, 4.dp)

        // -------------------------------------------
        // BACK ICON (same logic as SimpleConstraintTopBar)
        // -------------------------------------------
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .constrainAs(backBtn) {
                    start.linkTo(parent.start, margin = backStartMargin)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    height = Dimension.fillToConstraints
                }
                .clickable { onBack() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_back_arrow),
                contentDescription = "Back",
                tint = if (tint == Color.Unspecified) colorScheme.primary else tint,
                modifier = Modifier
                    .size(adaptiveBackIconSize)
                    .padding(paddingIcon)
            )
        }

        // -------------------------------------------
        // RIGHT HELP / CHAT
        // -------------------------------------------
        if (showChatIcon) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .constrainAs(helpBtn) {
                        end.linkTo(parent.end, margin = helpEndMargin)
                        top.linkTo(parent.top)
                        bottom.linkTo(parent.bottom)
                        height = Dimension.fillToConstraints
                    }
                    .clickable { onChat?.invoke() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = helpText,
                    color = colorScheme.primary,
                    fontSize = helpFontSize,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}
