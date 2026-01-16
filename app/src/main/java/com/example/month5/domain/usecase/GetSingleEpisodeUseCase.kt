package com.example.month5.domain.usecase

import com.example.month5.domain.repository.EpisodeRepository
import com.example.month5.domain.repository.LocationRepository

class GetSingleEpisodeUseCase(
    private val episodeRepository: EpisodeRepository
) {
    suspend operator fun invoke(id: Int) = episodeRepository.getEpisodeById(id)
}