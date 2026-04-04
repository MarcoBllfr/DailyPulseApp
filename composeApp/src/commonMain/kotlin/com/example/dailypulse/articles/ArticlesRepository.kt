package com.example.dailypulse.articles

class ArticlesRepository(private val dataSource: ArticlesDataSource,
                         private val service: ArticlesService) {
    suspend fun getArticles(): List<ArticleRaw>{
        val articleDb = dataSource.getAllArticles()
        println("got ${articleDb.size} from the db")
        if (articleDb.isEmpty()){
            val fetchedArticles = service.fetchArticles()
            dataSource.insertArticles(fetchedArticles)
            return fetchedArticles
        }
        return articleDb
    }
}