package com.example.month5.di

import com.example.month5.domain.usecase.character.GetCharactersByPageUseCase
import com.example.month5.domain.usecase.character.GetCharactersUseCase
import com.example.month5.domain.usecase.episode.GetEpisodesByPageUseCase
import com.example.month5.domain.usecase.location.GetLocationsByPageUseCase
import com.example.month5.domain.usecase.character.GetSingleCharacterUseCase
import com.example.month5.domain.usecase.episode.GetEpisodesUseCase
import com.example.month5.domain.usecase.episode.GetSingleEpisodeUseCase
import com.example.month5.domain.usecase.location.GetLocationsUseCase
import com.example.month5.domain.usecase.location.GetSingleLocationUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val domainModule = module {
    factoryOf(::GetCharactersByPageUseCase)
    factoryOf(::GetLocationsByPageUseCase)
    factoryOf(::GetEpisodesByPageUseCase)

    factoryOf(::GetCharactersUseCase)
    factoryOf(::GetLocationsUseCase)
    factoryOf(::GetEpisodesUseCase)

    factoryOf(::GetSingleCharacterUseCase)
    factoryOf(::GetSingleLocationUseCase)
    factoryOf(::GetSingleEpisodeUseCase)
}