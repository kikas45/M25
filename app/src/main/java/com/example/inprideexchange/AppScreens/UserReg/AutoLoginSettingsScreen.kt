package com.example.inprideexchange.AppScreens.UserReg
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.R
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.UtilityImagesSeize
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.buttons.DeepOrangeButton
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.componets.layoutWrappers.BaseScreenNoToolBar
import com.example.inprideexchange.ui.theme.AppShapes

@Composable
fun AutoLoginSettingsScreen(themeViewModel: ThemeViewModel) {

    var allowPasswordFree by rememberSaveable { mutableStateOf(true) }
    var biometricEnabled by rememberSaveable { mutableStateOf(false) }

    BackHandler {
        // do nothing
    }

    BaseScreenNoToolBar {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = UtilityScreenSize.adaptiveHeight(20.dp, 30.dp),
                    start = UtilityScreenSize.adaptiveWidth(11.dp, 32.dp),
                    end = UtilityScreenSize.adaptiveWidth(11.dp, 32.dp)
                )
                .background(MaterialTheme.colorScheme.background)
        ) {

            AutoLoginTopBar(
                title = "Auto-logout Setting"
            )

            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(28.dp, 50.dp)))

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = UtilityScreenSize.adaptiveWidth(10.dp, 32.dp))
            ) {

                // ✅ OPTION 1
                PreferenceRadioCard(
                    title = "Password-Free Login",
                    description = "You can access your account without password for the next 30 days",
                    selected = allowPasswordFree,
                    onClick = { allowPasswordFree = true }
                )

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(35.dp, 55.dp)))

                // ✅ OPTION 2
                PreferenceRadioCard(
                    title = "Password Required",
                    description = "You would need to enter password every time you login to your account.",
                    selected = !allowPasswordFree,
                    onClick = { allowPasswordFree = false }
                )

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(32.dp, 50.dp)))

                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = UtilityScreenSize.adaptiveWidth(5.dp, 8.dp)),
                    text = "Biometric Login Option",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = UtilityScreenSize.adaptiveFontSize(18.sp, 24.sp)
                    ),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(12.dp, 20.dp)))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = UtilityScreenSize.adaptiveWidth(8.dp, 16.dp)),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Log in with Fingerprint",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = UtilityScreenSize.adaptiveFontSize(14.sp, 18.sp)
                        ),
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Switch(
                        checked = biometricEnabled,
                        onCheckedChange = { biometricEnabled = it }
                    )




                }

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(58.dp, 74.dp)))

                DeepOrangeButton(
                    text = "Continue",
                    filled = true,
                    onClick = {
                        themeViewModel.navigateForward(Constants.SCREEN_THEME)
                        themeViewModel.saveSource("")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = UtilityScreenSize.adaptiveWidth(10.dp, 40.dp))
                )

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(60.dp, 80.dp)))
            }
        }
    }
}



///// The Top tool bar
///// The Top tool bar
@Composable
private fun AutoLoginTopBar(title: String) {
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(UtilityScreenSize.adaptiveHeight(90.dp, 120.dp))
            .background(colors.onPrimaryContainer.copy(alpha = 0.009999999999999f))
            .padding(horizontal = UtilityScreenSize.adaptiveWidth(16.dp, 32.dp)),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontSize = UtilityScreenSize.adaptiveFontSize(26.sp, 34.sp)
            ),
            color = colors.primary,
            fontWeight = FontWeight.SemiBold
        )

        Icon(
            // painter = painterResource(id = R.drawable.ic_security_24),
            imageVector = Icons.Default.Security,
            contentDescription = null,
            modifier = Modifier.padding(end = 1.dp)
                .align(Alignment.CenterEnd)
                .size(UtilityScreenSize.adaptiveHeight(68.dp, 90.dp)).offset( x = 10.dp)
                .alpha(0.08f),
            tint = colors.primary)

    }
}



/// The preference Card
/// The preference Card

@Composable
private fun PreferenceRadioCard(
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val iconRes = if (selected) R.drawable.ic_radio_selected else R.drawable.ic_radio_unselected
    val tinter = if (selected) colors.primary else
    // colors.primary.copy(alpha = 0.4f
        colors.outline.copy(alpha = 0.3f)

    val interactionSource = remember { MutableInteractionSource() }
    val onPrimaryColor = MaterialTheme.colorScheme.onPrimary


    val marginStart = UtilityScreenSize.adaptiveMargin(
        phoneDp = 12.dp,
        tabletDp = 16.dp
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(
                    bounded = true,
                    color = onPrimaryColor.copy(alpha = 0.3f)
                ),
            ) {
                onClick()

            },
        shape = AppShapes.Rounded16,
        colors = CardDefaults.cardColors(
            containerColor = if (selected)
                colors.primaryContainer.copy(alpha = 0.08f)
            else
                colors.surfaceDim.copy(alpha = 0.09f)
        ),
        border = BorderStroke(
            width = UtilityScreenSize.adaptiveBorder(1.dp, 1.5.dp),
            color = if (selected)
                colors.primary.copy(alpha = 0.6f)
            else
                colors.outline.copy(alpha = 0.3f)
            //  colors.primary.copy(alpha = 0.4f)
        )
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
                .padding(UtilityScreenSize.adaptiveWidth(16.dp, 24.dp))
        ) {
            val (textColumn, icon) = createRefs()




            Column(
                modifier = Modifier.constrainAs(textColumn) {
                    start.linkTo(parent.start)
                    end.linkTo(icon.start, margin = marginStart)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    width = Dimension.fillToConstraints
                }
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp)
                    ),
                    color = colors.onSurface,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(4.dp, 6.dp)))


                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = UtilityScreenSize.adaptiveFontSize(14.sp, 18.sp),
                        lineHeight = UtilityScreenSize.adaptiveHeight(
                            phoneDp = 18.dp,
                            tabletDp = 24.dp
                        ).value.sp
                    ),
                    color = colors.onSurfaceVariant
                )
            }

            // Adaptive circular icon
            UtilityImagesSeize.ResponsiveCircularIcon(
                imageRes = iconRes,
                targetSize = 24f,
                minSize = 18f,
                maxSize = 32f,
                targetPadding = 4f,
                minPadding = 2f,
                maxPadding = 6f,
                tint = tinter,
                modifier = Modifier.constrainAs(icon) {
                    end.linkTo(parent.end)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                }
            )
        }
    }
}



