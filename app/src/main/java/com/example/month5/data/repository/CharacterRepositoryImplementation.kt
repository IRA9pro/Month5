package com.example.month5.data.repository

import com.example.month5.data.datasource.RickyMortyApi
import com.example.month5.data.models.CharacterDto
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Character
import com.example.month5.domain.repository.CharacterRepository

class CharacterRepositoryImplementation(
    api: RickyMortyApi
) : CharacterRepository {
    override suspend fun getCharactersByPage(number: Int): ApiResponse<Character> {
        TODO("Not yet implemented")
    }

    override suspend fun getCharacterById(id: Int): CharacterDto {
        TODO("Not yet implemented")
    }
}