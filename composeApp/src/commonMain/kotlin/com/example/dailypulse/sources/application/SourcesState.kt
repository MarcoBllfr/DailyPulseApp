package com.example.dailypulse.sources.application

data class SourcesState (
    val sources: List<Source> = listOf(),
    val loading: Boolean = false,
    val error : String? = null,
)