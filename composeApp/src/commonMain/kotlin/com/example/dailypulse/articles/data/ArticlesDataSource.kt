package com.example.dailypulse.articles.data

import com.example.dailypulse.db.DailyPulseDatabase

class ArticlesDataSource(private val database: DailyPulseDatabase) {
    fun getAllArticles() : List<ArticleRaw> = database.dailyPulseDatabaseQueries.selectAllArticles(::mapToArticleRaw).executeAsList()

    fun insertArticles(articles: List<ArticleRaw>){
        database.dailyPulseDatabaseQueries.transaction{
            articles.forEach { articleRaw -> insertArticle(articleRaw) }
        }
    }

    private fun insertArticle(articleRaw: ArticleRaw) {
        database.dailyPulseDatabaseQueries.insertArticle(
            articleRaw.title,
            articleRaw.desc,
            articleRaw.date,
            articleRaw.imgUrl
        )
    }

    fun clearArticles() = database.dailyPulseDatabaseQueries.removeAllArticles()
    private fun mapToArticleRaw(
        title: String,
        desc: String?,
        date: String,
        url: String?
    ): ArticleRaw = ArticleRaw(
        title,
        desc,
        url,
        date
    )
}