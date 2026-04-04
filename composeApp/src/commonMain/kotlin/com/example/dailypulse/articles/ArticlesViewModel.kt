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

    fun getArticles(forceFetch: Boolean = false) {
        viewModelScope.launch {
            _articleState.value = _articleState.value.copy(loading = true)

            try {
                val fetchedArticles = useCase.getArticles(forceFetch)
                _articleState.emit(ArticleState(articles = fetchedArticles, loading = false))
            } catch (e: Exception) {
                _articleState.emit(ArticleState(error = e.message, loading = false))
            }
        }
    }
}
