package com.example.month5.di

import com.example.month5.presentation.fragment.character.CharactersViewModel
import com.example.month5.presentation.fragment.episode.EpisodesViewModel
import com.example.month5.presentation.fragment.location.LocationsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val uiModule = module {
    viewModelOf(::CharactersViewModel)
    viewModelOf(::LocationsViewModel)
    viewModelOf(::EpisodesViewModel)
}