package com.example.month5.domain.usecase.location

import com.example.month5.domain.repository.LocationRepository

class GetLocationsByPageUseCase(
    private val characterRepository: LocationRepository
) {
    suspend operator fun invoke(page: Int) = characterRepository.getLocationsByPage(page)
}