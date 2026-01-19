package com.example.month5.data.repository

import com.example.month5.data.datasource.LocationApi
import com.example.month5.data.mapper.toDomain
import com.example.month5.data.models.LocationDto
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Location
import com.example.month5.domain.repository.LocationRepository

class LocationRepositoryImplementation(
    private val api: LocationApi
) : LocationRepository {
    override suspend fun getLocationsByPage(page: Int): ApiResponse<Location> {
        return api.getLocationsByPage(page).toDomain(LocationDto::toDomain)
    }

    override suspend fun getLocations(): ApiResponse<Location> {
        return api.getLocations().toDomain(LocationDto::toDomain)
    }

    override suspend fun getLocationById(id: Int): Location {
        return api.getLocationById(id).toDomain()
    }
}