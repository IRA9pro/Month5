package com.example.month5.domain.usecase.episode

import com.example.month5.domain.repository.EpisodeRepository

class GetSingleEpisodeUseCase(
    private val episodeRepository: EpisodeRepository
) {
    suspend operator fun invoke(id: Int) = episodeRepository.getEpisodeById(id)
}