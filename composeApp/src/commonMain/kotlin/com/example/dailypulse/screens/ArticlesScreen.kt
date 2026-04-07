package com.example.dailypulse.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconButtonShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.dailypulse.articles.application.Article
import com.example.dailypulse.articles.presentation.ArticlesViewModel
import dailypulse.composeapp.generated.resources.Res
import dailypulse.composeapp.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.painterResource
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticlesScreen(
    onAboutButtonClick: () -> Unit,
    articlesViewModel: ArticlesViewModel,
    onSourcesButtonClick : () -> Unit,
){
    val articlesState by articlesViewModel.articleState.collectAsState()

    Column {
        AppBar(onAboutButtonClick,onSourcesButtonClick)


        PullToRefreshBox(
            isRefreshing = articlesState.loading,
            onRefresh = { articlesViewModel.getArticles(forceFetch = true) },
            modifier = Modifier.fillMaxSize()
        ) {
            if (articlesState.error != null && articlesState.articles.isEmpty()) {
                ErrorMessage(articlesState.error!!)
            } else {
                ArticlesListView(articlesState.articles)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppBar(
    onAboutButtonClick: () -> Unit,
    onSourcesButtonClick: () -> Unit) {
    TopAppBar(
        title={Text(text="Articles")},
        actions = {
            IconButton(onClick = onAboutButtonClick){
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "About Device Button"
                )
            }
            IconButton(onClick = onSourcesButtonClick) {
                Icon(imageVector = Icons.Outlined.Menu, contentDescription = "Sources")
            }
        }
    )
}

@Composable
fun ArticlesListView(articles: List<Article>) {
    //uso LazyColumn invece del semplice Column perchè virtualmente non dovrei avere una lista fissa o pochi elementi da visualizzare, si occupa lui del count man mano si scorre
    //I'm using LazyColumn instead of a regular Column because I don't really have a fixed list or many items to display; it handles the count as the user scrolls
    LazyColumn(modifier = Modifier.fillMaxSize()){
        items(articles){ article ->
            //vado a chiamare la funzione ArticleItemView in cui ho definito come dovranno essere impostati gli articoli
            //I'm going to call the ArticleItemView function, where I've defined how the articles should be configured
            ArticleItemView(article=article)
        }
    }
}

//Creo la "forma" dell'articolo
//I create the “layout” of the article
@Composable
fun ArticleItemView(article: Article) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp)){
        //use coil3.compose library
            AsyncImage(
                model = article.imgUrl,
                contentDescription = null,
                placeholder = painterResource(Res.drawable.compose_multiplatform)
            )
            Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = article.title,
            style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(text=article.desc)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = article.date,
            style = TextStyle(color = Color.Gray),
            modifier = Modifier.align(Alignment.End)
        )
        Spacer(modifier = Modifier.height(4.dp))
        }

}
@Composable
fun Loader() {
    Box(modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center){
        CircularProgressIndicator(
            modifier = Modifier.width(64.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            trackColor = MaterialTheme.colorScheme.secondary
        )
    }
}
@Composable
fun ErrorMessage(message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = message,
            style = TextStyle(fontSize = 28.sp, textAlign = TextAlign.Center)
        )
    }
}


