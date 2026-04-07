package com.example.dailypulse.articles.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ArticleRaw(
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val desc: String?,
    @SerialName("urlToImage")
    val imgUrl: String?,
    @SerialName("publishedAt")
    val date: String
)