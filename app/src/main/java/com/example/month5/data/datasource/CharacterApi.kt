package com.example.month5.data.datasource

import com.example.month5.data.models.ApiResponseDto
import com.example.month5.data.models.CharacterDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CharacterApi {

    @GET("character")
    suspend fun getCharactersByPage(@Query("page") page: Int): ApiResponseDto<CharacterDto>

    @GET("character")
    suspend fun getCharacters(): ApiResponseDto<CharacterDto>

    @GET("character/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): CharacterDto

}