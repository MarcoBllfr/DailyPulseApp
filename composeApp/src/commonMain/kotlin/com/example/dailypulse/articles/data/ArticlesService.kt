package com.example.dailypulse.articles.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ArticlesService(private val httpClient: HttpClient) {
    private val country="us"
    private val category="technology"
    //use the api key from https://newsapi.org/
    private val apiKey = "93e05181c218457187ab29868c27e752"

    suspend fun fetchArticles(): List<ArticleRaw>{
        val response : ArticlesResponse = httpClient.get("https://newsapi.org/v2/top-headlines?country=$country&category=$category&apiKey=$apiKey").body()
        return response.articles
    }
}