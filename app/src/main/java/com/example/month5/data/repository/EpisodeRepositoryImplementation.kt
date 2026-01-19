package com.example.month5.data.repository

import com.example.month5.data.datasource.EpisodeApi
import com.example.month5.data.mapper.toDomain
import com.example.month5.data.models.EpisodeDto
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Episode
import com.example.month5.domain.repository.EpisodeRepository

class EpisodeRepositoryImplementation(
    private val api: EpisodeApi
) : EpisodeRepository {
    override suspend fun getEpisodesByPage(page: Int): ApiResponse<Episode> {
        return api.getEpisodesByPage(page).toDomain(EpisodeDto::toDomain)
    }

    override suspend fun getEpisodes(): ApiResponse<Episode> {
        return api.getEpisodes().toDomain(EpisodeDto::toDomain)
    }

    override suspend fun getEpisodeById(id: Int): Episode {
        return api.getEpisodeById(id).toDomain()
    }
}