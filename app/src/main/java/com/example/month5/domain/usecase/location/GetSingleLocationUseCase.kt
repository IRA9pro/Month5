package com.example.month5.domain.usecase.location

import com.example.month5.domain.repository.LocationRepository

class GetSingleLocationUseCase(
    private val locationRepository: LocationRepository
) {
    suspend operator fun invoke(id: Int) = locationRepository.getLocationById(id)
}