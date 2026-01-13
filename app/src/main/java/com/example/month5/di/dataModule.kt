package com.example.month5.di

import com.example.month5.data.datasource.CountDataSource
import org.koin.dsl.module
import com.example.month5.data.repository.CounterRepositoryImplementation
import com.example.month5.domain.repository.CounterRepository

val dataModule = module {
    single { CountDataSource() }

    single<CounterRepository> { CounterRepositoryImplementation(api = get()) }
}