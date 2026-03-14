package com.example.dailypulse


import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.dailypulse.screens.AboutScreen

@Composable
@Preview
fun App() {
    Platform().logSystemInfo()
    MaterialTheme {
        AboutScreen()
        }
}
