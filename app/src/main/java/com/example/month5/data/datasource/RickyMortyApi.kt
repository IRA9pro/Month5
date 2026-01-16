package com.example.month5.data.datasource

import com.example.month5.data.models.ApiResponseDto
import com.example.month5.data.models.CharacterDto
import com.example.month5.data.models.EpisodeDto
import com.example.month5.data.models.LocationDto
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Character
import retrofit2.http.GET

interface RickyMortyApi {

    //    Character
    @GET("character/?page={page}")
    suspend fun getCharactersByPage(page: Int): ApiResponseDto<CharacterDto>

    @GET("character/{id}")
    suspend fun getCharacterById(id: Int): CharacterDto

    //    Location
    @GET("location?page={page}")
    suspend fun getLocationsByPage(page: Int): ApiResponseDto<LocationDto>

    @GET("location/{id}")
    suspend fun getLocationById(id: Int): LocationDto

    //    Episode
    @GET("location?page={page}")
    suspend fun getEpisodesByPage(page: Int): ApiResponseDto<EpisodeDto>

    @GET("location/{id}")
    suspend fun getEpisodeById(id: Int): EpisodeDto
}