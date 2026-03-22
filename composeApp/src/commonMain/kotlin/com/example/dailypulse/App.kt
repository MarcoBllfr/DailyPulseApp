package com.example.dailypulse


import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.dailypulse.articles.ArticlesViewModel
import com.example.dailypulse.screens.ArticlesScreen

@Composable
@Preview
fun App() {
    val articlesViewModel = remember { ArticlesViewModel() }
    MaterialTheme {
        AppScaffold(articlesViewModel=articlesViewModel)
    }
}