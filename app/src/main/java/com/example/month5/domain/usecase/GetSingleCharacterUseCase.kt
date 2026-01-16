package com.example.month5.domain.usecase

import com.example.month5.domain.repository.CharacterRepository

class GetSingleCharacterUseCase(
    private val characterRepository: CharacterRepository
) {
    suspend operator fun invoke(id: Int) = characterRepository.getCharacterById(id)
}