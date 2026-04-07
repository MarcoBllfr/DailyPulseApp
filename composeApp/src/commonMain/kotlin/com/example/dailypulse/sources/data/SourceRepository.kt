package com.example.dailypulse.sources.data

class SourceRepository(
    private val dataSource: SourceDataSource,
    private val service : SourceService
) {
    suspend fun getSources(forceFetch: Boolean): List<SourceRaw>{
        if (forceFetch){
            dataSource.clearSource()
            return fetchSources()
        }
        val sourceDb = dataSource.getAllSources()
        if (sourceDb.isEmpty()){
            return fetchSources()
        }
        return sourceDb
    }

    private suspend fun fetchSources(): List<SourceRaw> {
        val fetchedSources=service.fetchSources()
        dataSource.insertSources(fetchedSources)
        return fetchedSources
    }
}