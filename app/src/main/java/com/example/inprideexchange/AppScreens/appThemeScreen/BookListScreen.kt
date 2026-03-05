package com.example.inprideexchange.AppScreens.appThemeScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

// BookListScreen.kt
@Composable
fun BookListScreen() {
    // Add a dummy list of books for practice
    Column {
        Text("Book 1")
        Text("Book 2")
    }
}

@Composable
@Preview(showBackground = true)
fun BookPreview(){
    BookListScreen()
   // BookListScreen()
}