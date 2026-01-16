package com.example.month5.domain.repository

import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Location

interface LocationRepository {
    suspend fun getLocationsByPage(number: Int): ApiResponse<Location>

    suspend fun getLocationById(id: Int): Location
}