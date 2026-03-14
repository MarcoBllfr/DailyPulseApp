package com.example.dailypulse.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.example.dailypulse.articles.Article
import com.example.dailypulse.articles.ArticlesViewModel

@Composable
fun ArticlesScreen(
    articlesViewModel: ArticlesViewModel,
){
    val articlesState = articlesViewModel.articleState.collectAsState()
    Column {
        AppBar()
        if(articlesState.value.loading)
            Loader()
        if (articlesState.value.error != null)
            ErrorMessage(articlesState.value.error!!)
        if (articlesState.value.articles.isNotEmpty())
            ArticlesListView(articlesViewModel.articleState.value.articles)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppBar() {
    TopAppBar(
        title={Text(text="Articles")}
    )
}

@Composable
fun ArticlesListView(x0: List<Article>) {
    TODO("Not yet implemented")
}

@Composable
fun ErrorMessage(x0: String) {
    TODO("Not yet implemented")
}

@Composable
fun Loader() {
    TODO("Not yet implemented")
}

