package com.example.month5.data.repository

import com.example.month5.data.datasource.CharacterApi
import com.example.month5.data.mapper.toDomain
import com.example.month5.data.models.CharacterDto
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Character
import com.example.month5.domain.repository.CharacterRepository

class CharacterRepositoryImplementation(
    private val api: CharacterApi
) : CharacterRepository {
    override suspend fun getCharactersByPage(page: Int): ApiResponse<Character> {
        return api.getCharactersByPage(page).toDomain(CharacterDto::toDomain)
    }

    override suspend fun getCharacters(): ApiResponse<Character> {
        return api.getCharacters().toDomain(CharacterDto::toDomain)
    }

    override suspend fun getCharacterById(id: Int): Character {
        return api.getCharacterById(id).toDomain()
    }
}