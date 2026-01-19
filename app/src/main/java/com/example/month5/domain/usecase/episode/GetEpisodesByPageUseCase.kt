package com.example.month5.domain.usecase.episode

import com.example.month5.domain.repository.EpisodeRepository

class GetEpisodesByPageUseCase(
    private val episodeRepository: EpisodeRepository
) {
    suspend operator fun invoke(page: Int) = episodeRepository.getEpisodesByPage(page)
}