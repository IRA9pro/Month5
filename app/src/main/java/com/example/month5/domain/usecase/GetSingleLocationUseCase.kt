package com.example.month5.domain.usecase

import com.example.month5.domain.repository.LocationRepository

class GetSingleLocationUseCase(
    private val locationRepository: LocationRepository
) {
    suspend operator fun invoke(id: Int) = locationRepository.getLocationById(id)
}