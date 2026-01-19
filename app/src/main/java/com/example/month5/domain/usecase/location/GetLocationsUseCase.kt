package com.example.month5.domain.usecase.location

import com.example.month5.domain.repository.LocationRepository

class GetLocationsUseCase(
    private val characterRepository: LocationRepository
) {
    suspend operator fun invoke() = characterRepository.getLocations()
}