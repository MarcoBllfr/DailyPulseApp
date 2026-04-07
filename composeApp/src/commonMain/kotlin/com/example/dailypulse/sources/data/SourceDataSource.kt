package com.example.dailypulse.sources.data

import com.example.dailypulse.db.DailyPulseDatabase

class SourceDataSource(private val database: DailyPulseDatabase) {
    fun getAllSources() : List<SourceRaw> = database.dailyPulseDatabaseQueries.selectAllSources(::mapSourceRaw).executeAsList()

    fun insertSources(sources: List<SourceRaw>){
        database.dailyPulseDatabaseQueries.transaction{
            sources.forEach { sourceRaw -> insertSource(sourceRaw) }
        }
    }

    private fun insertSource(sourceRaw: SourceRaw){
        database.dailyPulseDatabaseQueries.insertSource(
            sourceRaw.id,
            sourceRaw.name,
            sourceRaw.description,
            sourceRaw.language,
            sourceRaw.country
        )
    }
    private fun mapSourceRaw(
        id : String,
        name: String,
        description: String,
        language: String,
        country: String
    ): SourceRaw = SourceRaw(
        id,name,description,language,country
    )

    fun clearSource() = database.dailyPulseDatabaseQueries.removeAllSources()

}