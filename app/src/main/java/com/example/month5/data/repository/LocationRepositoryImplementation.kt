package com.example.month5.data.repository

import com.example.month5.data.datasource.RickyMortyApi
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Location
import com.example.month5.domain.repository.LocationRepository

class LocationRepositoryImplementation(
    private val api: RickyMortyApi
) : LocationRepository {
    override suspend fun getLocationsByPage(number: Int): ApiResponse<Location> {
        TODO("Not yet implemented")
    }

    override suspend fun getLocationById(id: Int): Location {
        TODO("Not yet implemented")
    }
}