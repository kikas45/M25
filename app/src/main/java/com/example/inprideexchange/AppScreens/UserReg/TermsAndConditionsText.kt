package com.example.inprideexchange.AppScreens.UserReg

import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.BrandText


@Composable
 fun TermsAndConditionsText(isEnabled: Boolean = true, modifier: Modifier = Modifier) {

    val context = LocalContext.current
    val fontSize = UtilityScreenSize.adaptiveFontSize(13.sp, 20.sp)
    val lineHeight = UtilityScreenSize.adaptiveLineHeight(20.sp, 30.sp)
    val linkColor = MaterialTheme.colorScheme.primary
   //  val normalColor = MaterialTheme.colorScheme.onBackground
    val normalColor = BrandText.heroAsh()

    val annotatedText = buildAnnotatedString {

        withStyle(
            style = ParagraphStyle(
                lineHeight = lineHeight
            )
        ) {

            // Normal text
            withStyle(
                SpanStyle(
                    color = normalColor,
                    fontSize = fontSize
                )
            ) {
              //  append("I have read, understood and agreed to ")
                append("By providing your email, you agree to our ")
            }


            // Privacy
            pushStringAnnotation("PRIVACY", "privacy")
            withStyle(
                SpanStyle(
                    color = linkColor,
                    fontSize = fontSize,
                    fontWeight = FontWeight.Medium
                )
            ) {
                append("Privacy Policy")
            }
            pop()


            // Ampersand
            withStyle(
                SpanStyle(
                    color = normalColor,
                    fontSize = fontSize,
                )
            ) {
                append(" and ")
            }


            // Terms
            pushStringAnnotation("TERMS", "terms")
            withStyle(
                SpanStyle(
                    color = linkColor,
                    fontSize = fontSize,
                    fontWeight = FontWeight.Medium
                )
            ) {
                append("Terms of Use")
            }
            pop()

        }
    }

    ClickableText(
        text = annotatedText,
        modifier = modifier.fillMaxWidth(),
        style = TextStyle(
            fontSize = fontSize,
            lineHeight = lineHeight,
            textAlign = TextAlign.Justify
        ),
        onClick = { offset ->
            if (!isEnabled) return@ClickableText
            annotatedText.getStringAnnotations("TERMS", offset, offset)
                .firstOrNull()?.let {
                    Toast.makeText(context, "Clicked on Terms and Conditions", Toast.LENGTH_SHORT)
                        .show()
                }
            annotatedText.getStringAnnotations("PRIVACY", offset, offset)
                .firstOrNull()?.let {
                    Toast.makeText(context, "Clicked on Privacy Policy", Toast.LENGTH_SHORT).show()
                }
        }
    )
}
