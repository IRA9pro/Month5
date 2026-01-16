package com.example.month5.domain.repository

import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Episode

interface EpisodeRepository {
    suspend fun getEpisodesByPage(number: Int): ApiResponse<Episode>

    suspend fun getEpisodeById(id: Int): Episode
}