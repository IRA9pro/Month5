package com.example.month5.domain.usecase.character

import com.example.month5.domain.repository.CharacterRepository

class GetCharactersByPageUseCase(
    private val characterRepository: CharacterRepository
) {
    suspend operator fun invoke(page: Int) = characterRepository.getCharactersByPage(page)
}