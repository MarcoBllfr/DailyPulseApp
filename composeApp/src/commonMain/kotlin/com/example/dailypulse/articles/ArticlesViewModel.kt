package com.example.dailypulse.articles

import com.example.dailypulse.BaseViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class ArticlesViewModel: BaseViewModel() {
    private val _articleState: MutableStateFlow<ArticleState> = MutableStateFlow(ArticleState(loading = true))

     val articleState: StateFlow<ArticleState> get() = _articleState
    private val useCase : ArticlesUseCase
    //esegue il codice quando il  ArticlesViewModel viene istanziato
    //executes the code when the ArticlesViewModel is instantiated
    init {
        val httpClient = HttpClient{
            install(ContentNegotiation){
                json(Json{
                    prettyPrint=true
                    isLenient=true
                    ignoreUnknownKeys=true
                })
            }
        }
        val service = ArticlesService(httpClient)
        //service costructor argument
        useCase = ArticlesUseCase(service)
        getArticles()
    }

    private fun getArticles(){
        scope.launch {
            val fetchedArticles = useCase.getArticles()
            _articleState.emit(ArticleState(articles= fetchedArticles))
        }
    }




}
