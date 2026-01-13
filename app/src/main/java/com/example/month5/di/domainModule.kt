package com.example.month5.di

import com.example.month5.domain.usecase.DecrementUseCase
import com.example.month5.domain.usecase.GetCountUseCase
import com.example.month5.domain.usecase.IncrementUseCase
import com.example.month5.domain.usecase.ResetUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetCountUseCase(get()) }
    factory { IncrementUseCase(get()) }
    factory { DecrementUseCase(get()) }
    factory { ResetUseCase(get()) }
}