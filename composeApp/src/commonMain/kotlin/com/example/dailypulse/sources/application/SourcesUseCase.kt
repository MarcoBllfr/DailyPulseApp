package com.example.dailypulse.sources.application

import com.example.dailypulse.sources.data.SourceRaw
import com.example.dailypulse.sources.data.SourceRepository

class SourcesUseCase(private val repo: SourceRepository) {

    suspend fun getSources(forceFetch: Boolean): List<Source>{
        val sourceRaw = repo.getSources(forceFetch)
        return mapSource(sourceRaw)
    }

    private fun mapSource(sourceRaw: List<SourceRaw>): List<Source> = sourceRaw.map {
        raw ->
        Source(
            raw.id,
            raw.name,
            raw.description,
            raw.language,
            raw.country
        )
    }
}