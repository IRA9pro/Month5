package com.example.month5.domain.usecase

import com.example.month5.domain.repository.LocationRepository

class GetLocationsUseCase(
    private val characterRepository: LocationRepository
) {
    suspend operator fun invoke(page: Int) = characterRepository.getLocationsByPage(page)
}