package com.example.month5.di

import com.example.month5.presentation.counter.CounterViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.scope.get
import org.koin.dsl.module

val uiModule = module {
    viewModel { CounterViewModel(
        get(),
        get(),
        get(),
        get())
    }
}