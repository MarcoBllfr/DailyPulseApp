package com.example.dailypulse.sources.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailypulse.sources.application.SourcesState
import com.example.dailypulse.sources.application.SourcesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SourcesViewModel (
    private val useCase: SourcesUseCase
): ViewModel(){
    private val _sourcesState: MutableStateFlow<SourcesState> = MutableStateFlow(
        SourcesState(loading = true)
    )
    val sourceStat: StateFlow<SourcesState>get() = _sourcesState
    init {
        getSources()
    }

    fun getSources(forceFetch: Boolean = false) {
        viewModelScope.launch {
            _sourcesState.value = _sourcesState.value.copy(loading = true)
            try {
                val fetchedSources = useCase.getSources(forceFetch)
                _sourcesState.emit(SourcesState(sources = fetchedSources, loading = false))
            }catch (e: Exception){
                _sourcesState.emit(SourcesState(error=e.message,loading = false))
            }
        }
    }
}