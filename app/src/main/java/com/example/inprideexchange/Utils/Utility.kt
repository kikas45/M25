package com.example.inprideexchange.Utils

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import java.util.regex.Pattern


class Utility {

    companion object {

        fun isValidEmail(email: String): Boolean {
            val emailPattern =
                "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?"
            return Pattern.compile(emailPattern).matcher(email).matches()
        }


        fun isNetworkAvailable(context: Context): Boolean {
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val activeNetworkInfo = connectivityManager.activeNetworkInfo
            return activeNetworkInfo != null && activeNetworkInfo.isConnected
        }


    /*    fun hasRepeatedOrConsecutiveDigits(password: String): Boolean {

            if (password.length != 6) return true

            var repeatCount = 1

            for (i in 1 until password.length) {

                val prev = password[i - 1].digitToInt()
                val curr = password[i].digitToInt()

                // 🔴 Repeated digits
                if (curr == prev) {
                    repeatCount++
                    if (repeatCount >= 3) return true
                } else {
                    repeatCount = 1
                }

                // 🔴 Increasing consecutive
                if (curr == prev + 1) return true

                // 🔴 Decreasing consecutive
                if (curr == prev - 1) return true
            }

            return false
        }
        */



        fun hasRepeatedOrConsecutiveDigits(password: String): Boolean {
            if (password.length != 6) return true

            var repeatCount = 1

            for (i in 1 until password.length) {

                val prevChar = password[i - 1]
                val currChar = password[i]

                // 🔴 Count repeated digits
                if (currChar == prevChar) {
                    repeatCount++
                    if (repeatCount >= 3) return true   // ❌ 3+ repeated digits
                } else {
                    repeatCount = 1
                }

                // 🔴 Check consecutive increasing digits (e.g. 1,2,3)
                val prevDigit = prevChar.digitToIntOrNull()
                val currDigit = currChar.digitToIntOrNull()

                if (prevDigit != null && currDigit != null) {
                    if (currDigit == prevDigit + 1) return true
                }
            }

            return false // ✅ Valid password
        }



    }

}



