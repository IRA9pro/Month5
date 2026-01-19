package com.example.month5.domain.usecase.character

import com.example.month5.domain.repository.CharacterRepository

class GetCharactersUseCase(
    private val characterRepository: CharacterRepository
) {
    suspend operator fun invoke() = characterRepository.getCharacters()
}