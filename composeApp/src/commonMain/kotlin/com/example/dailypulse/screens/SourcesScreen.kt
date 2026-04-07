package com.example.dailypulse.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailypulse.sources.application.Source
import com.example.dailypulse.sources.presentation.SourcesViewModel

@Composable
fun SourcesScreen(
    onUpButtonClick: () -> Unit,
    sourcesViewModel: SourcesViewModel
){
    val sourcesState by sourcesViewModel.sourceStat.collectAsState()
    Column {
        ToolBar(onUpButtonClick)
        PullToRefreshBox(
            isRefreshing = sourcesState.loading,
            onRefresh = { sourcesViewModel.getSources(forceFetch = true) },
            modifier = Modifier.fillMaxSize()
        ) {
            if (sourcesState.error != null && sourcesState.sources.isEmpty()) {
                ErrorMessage(sourcesState.error!!)
            } else {
                SourcesListView(sourcesState.sources)
            }
        }
    }
}

@Composable
fun SourcesListView(sources: List<Source>) {
    LazyColumn(modifier = Modifier.fillMaxSize()){
        items(sources) { source ->
            SourceItemView(source = source)
        }
    }
}

@Composable
fun SourceItemView(source: Source) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp)
    ) {
        Text(
            text = source.name,
            style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = source.description)
        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "${source.country} - ${source.language}",
            style = TextStyle(color = Color.Gray),
            modifier = Modifier.align(Alignment.End)
        )
        Spacer(modifier = Modifier.height(4.dp))
        HorizontalDivider() //separatore
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ToolBar(onUpButtonClick:() -> Unit){
    TopAppBar(
        title = {
            Text(text="Sources")
        },
        navigationIcon = {
            IconButton(onClick = onUpButtonClick){
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Up Button"
                )
            }
        }
    )
}


