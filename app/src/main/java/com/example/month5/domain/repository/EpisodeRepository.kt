package com.example.month5.domain.repository

import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Episode

interface EpisodeRepository {
    suspend fun getEpisodesByPage(page: Int): ApiResponse<Episode>

    suspend fun getEpisodes(): ApiResponse<Episode>

    suspend fun getEpisodeById(id: Int): Episode
}