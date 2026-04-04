package com.example.dailypulse.di

import com.example.dailypulse.articles.di.articlesModule

//all shared modules
val sharedKoinModules = listOf(
    articlesModule,
    networkModule,
    databaseModule
)