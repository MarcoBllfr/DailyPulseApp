package com.example.dailypulse


import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.dailypulse.articles.presentation.ArticlesViewModel
import com.example.dailypulse.screens.ArticlesScreen
import org.koin.compose.viewmodel.koinViewModel
import org.koin.compose.KoinContext

@Composable
@Preview
fun App() {
    MaterialTheme {
        val articlesViewModel = koinViewModel<ArticlesViewModel>()
        AppScaffold(articlesViewModel = articlesViewModel)
    }
}