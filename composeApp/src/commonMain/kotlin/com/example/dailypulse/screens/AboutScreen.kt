package com.example.dailypulse.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.dailypulse.Platform


//UI
@Composable
fun AboutScreen(){
    Column {
        ToolBar()
        ContentView()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ToolBar() {
    TopAppBar(
        title = {
            Text(text="About Device")
                },
    )
}

@Composable
private fun ContentView() {
    val itemsAbout = makeItems()
    LazyColumn(modifier = Modifier.fillMaxSize()) {items(itemsAbout){row->RowView(title = row.first, subtitle = row.second)} }
}

private fun makeItems(): List<Pair<String, String>> {
    val platform = Platform()
    platform.logSystemInfo()

    return listOf(
        Pair("Operating System","${platform.osName} ${platform.osVersion}"),
        Pair("Device", platform.deviceModel),
        Pair("Density", platform.density.toString())
    )
}
@Composable
private fun RowView(title: String, subtitle: String) {
  Column (Modifier.padding(8.dp)){
      Text(
          text = title,
          style = MaterialTheme.typography.bodySmall,
          color = Color.Gray
      )
      Text(
          text = subtitle,
          style = MaterialTheme.typography.bodyLarge,
          color = Color.Gray
      )
      HorizontalDivider()
  }
}