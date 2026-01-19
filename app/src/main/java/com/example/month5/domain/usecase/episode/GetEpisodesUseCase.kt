package com.example.month5.domain.usecase.episode

import com.example.month5.domain.repository.EpisodeRepository

class GetEpisodesUseCase(
    private val episodeRepository: EpisodeRepository
) {
    suspend operator fun invoke() = episodeRepository.getEpisodes()
}