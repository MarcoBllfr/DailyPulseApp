package com.example.dailypulse.articles

class ArticlesUseCase(private val service: ArticlesService) {
    suspend fun getArticles(): List<Article>{
        val articlesRaw = service.fetchArticles()
        return mapArticles(articlesRaw)
    }

    private fun mapArticles(articlesRaw: List<ArticleRaw>): List<Article> =  articlesRaw.map { raw ->
        Article(
            raw.title,
            //if desc is null use a default value
            raw.desc ?: "Click to find out more",
            raw.date,
            raw.imgUrl ?: "https://image.cnbcfm.com/api/v1/image/108282201-1774362684747-gettyimages-2267701107-AFP_A4J94E4.jpeg?v=1774362727&w=1920&h=1080"
        )
    }

}