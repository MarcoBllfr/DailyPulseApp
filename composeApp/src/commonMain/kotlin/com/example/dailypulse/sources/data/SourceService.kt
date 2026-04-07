package com.example.dailypulse.sources.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class SourceService (private val httpClient: HttpClient){
    private val apiKey = "93e05181c218457187ab29868c27e752"
    suspend fun fetchSources(): List<SourceRaw>{
        val response: SourceResponse = httpClient.get("https://newsapi.org/v2/top-headlines/sources?apiKey=$apiKey").body()
        return response.sources
    }
}