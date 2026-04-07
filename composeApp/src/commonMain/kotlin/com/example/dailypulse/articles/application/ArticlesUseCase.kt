package com.example.dailypulse.articles.application

import com.example.dailypulse.articles.data.ArticleRaw
import com.example.dailypulse.articles.data.ArticlesRepository
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.math.abs
import kotlin.time.Clock
import kotlin.time.Instant

class ArticlesUseCase(private val repo: ArticlesRepository) {
    suspend fun getArticles(forceFetch: Boolean): List<Article>{
        val articlesRaw = repo.getArticles(forceFetch)
        return mapArticles(articlesRaw)
    }

    private fun mapArticles(articlesRaw: List<ArticleRaw>): List<Article> =  articlesRaw.map { raw ->
        Article(
            raw.title,
            //if desc is null use a default value
            raw.desc ?: "Click to find out more",
            getDaysAgoString(raw.date),
            raw.imgUrl
                ?: "https://image.cnbcfm.com/api/v1/image/108282201-1774362684747-gettyimages-2267701107-AFP_A4J94E4.jpeg?v=1774362727&w=1920&h=1080"
        )
    }
    private fun getDaysAgoString(date:String): String{
        val today = Clock.System.todayIn(TimeZone.Companion.currentSystemDefault())
        val days = today.daysUntil(Instant.Companion.parse(date).toLocalDateTime(TimeZone.Companion.currentSystemDefault()).date)
        val result = when{
            abs(days) > 1 -> "${abs(days)} days ago"
            abs(days) == 1 -> "Yesterday"
            else -> "Today"
        }
        return result
    }
}