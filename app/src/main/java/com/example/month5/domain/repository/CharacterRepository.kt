package com.example.month5.domain.repository

import com.example.month5.data.models.CharacterDto
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Character

interface CharacterRepository {
    suspend fun getCharactersByPage(number: Int): ApiResponse<Character>

    suspend fun getCharacterById(id: Int): CharacterDto
}