package com.example.dailypulse.articles

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class ArticlesViewModel(
    private val useCase : ArticlesUseCase
): ViewModel() {
    private val _articleState: MutableStateFlow<ArticleState> = MutableStateFlow(ArticleState(loading = true))

     val articleState: StateFlow<ArticleState> get() = _articleState
    //esegue il codice quando il  ArticlesViewModel viene istanziato
    //executes the code when the ArticlesViewModel is instantiated
    init {
        getArticles()
    }

    private fun getArticles() {
        // Usa viewModelScope: gestisce automaticamente la cancellazione su Android e iOS
        viewModelScope.launch {
            val fetchedArticles = useCase.getArticles()
            _articleState.emit(ArticleState(articles = fetchedArticles))
        }
    }




}
