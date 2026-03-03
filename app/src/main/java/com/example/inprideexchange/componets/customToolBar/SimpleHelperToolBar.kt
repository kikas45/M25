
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
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.inprideexchange.R
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes


@Composable
fun SimpleHelperToolBar(
    title: String,
    onBack: () -> Unit,
    onTitleClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onBackground,
) {

    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .height(
                UtilityScreenSize.adaptiveHeight(phoneDp = 49.dp, tabletDp = 64.dp)
            )
    ) {
        val (backBtn, titleText) = createRefs()

        val iconSize = UtilityScreenSize.adaptiveIconSize(22.dp, 30.dp)
        val paddingIcon = UtilityScreenSize.adaptiveMargin(2.dp, 4.dp)
        val backStartMargin = UtilityScreenSize.adaptiveMargin(16.dp, 38.dp)
        val titleStartMargin = UtilityScreenSize.adaptiveMargin(2.dp, 12.dp)
        val titleEndMargin = UtilityScreenSize.adaptiveMargin(24.dp, 40.dp)
        val titleFontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 22.sp)
        val letterSpacing = UtilityScreenSize.adaptiveFontSize(0.1.sp, 0.3.sp)


        Icon(
            painter = painterResource(id = R.drawable.ic_back_arrow),
            contentDescription = "Back",
            tint = tint,
            modifier = Modifier
                .size(iconSize)
                .clip(AppShapes.Circle)
                .padding(paddingIcon)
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
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .clickable {
                    onTitleClick()
                }
                .constrainAs(titleText) {
                    end.linkTo(parent.end, margin = titleEndMargin)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                }
        )

    }
}
