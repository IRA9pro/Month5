package com.example.month5.data.repository

import com.example.month5.data.datasource.RickyMortyApi
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Episode
import com.example.month5.domain.repository.EpisodeRepository

class EpisodeRepositoryImplementation(
    private val api: RickyMortyApi
) : EpisodeRepository {
    override suspend fun getEpisodesByPage(number: Int): ApiResponse<Episode> {
        TODO("Not yet implemented")
    }

    override suspend fun getEpisodeById(id: Int): Episode {
        TODO("Not yet implemented")
    }
}