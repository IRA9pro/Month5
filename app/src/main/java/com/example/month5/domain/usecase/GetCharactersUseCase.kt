package com.example.month5.domain.usecase

import com.example.month5.domain.repository.CharacterRepository

class GetCharactersUseCase(
    private val characterRepository: CharacterRepository
) {
    suspend operator fun invoke(page: Int) = characterRepository.getCharactersByPage(page)
}