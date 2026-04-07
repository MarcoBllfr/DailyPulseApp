package com.example.dailypulse.sources.di

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dailypulse.sources.application.SourcesUseCase
import com.example.dailypulse.sources.data.SourceDataSource
import com.example.dailypulse.sources.data.SourceRepository
import com.example.dailypulse.sources.data.SourceService
import com.example.dailypulse.sources.presentation.SourcesViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val sourcesModule = module {
    single<SourceService>{ SourceService(get()) }
    single<SourcesUseCase> { SourcesUseCase(get())  }
    single<SourceDataSource>{ SourceDataSource(get()) }
    single<SourceRepository>{SourceRepository(get(),get())}
    viewModel<SourcesViewModel>{ SourcesViewModel(get()) }
}