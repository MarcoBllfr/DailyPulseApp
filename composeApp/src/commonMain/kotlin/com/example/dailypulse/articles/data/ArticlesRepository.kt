package com.example.dailypulse.articles.data

import com.example.dailypulse.articles.data.ArticlesService

class ArticlesRepository(private val dataSource: ArticlesDataSource,
                         private val service: ArticlesService
) {
    suspend fun getArticles(forceFetch: Boolean): List<ArticleRaw>{
        if (forceFetch){
            dataSource.clearArticles()
            return fetchArticles()
        }
        val articleDb = dataSource.getAllArticles()
        println("got ${articleDb.size} from the db")
        if (articleDb.isEmpty()){
            return fetchArticles()
        }
        return articleDb
    }

    private suspend fun fetchArticles(): List<ArticleRaw> {
        val fetchedArticles = service.fetchArticles()
        dataSource.insertArticles(fetchedArticles)
        return fetchedArticles
    }
}