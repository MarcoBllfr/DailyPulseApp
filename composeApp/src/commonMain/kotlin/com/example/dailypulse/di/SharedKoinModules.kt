package com.example.dailypulse.di

import com.example.dailypulse.articles.di.articlesModule
import com.example.dailypulse.sources.di.sourcesModule

//all shared modules
val sharedKoinModules = listOf(
    articlesModule,
    networkModule,
    databaseModule,
    sourcesModule
)