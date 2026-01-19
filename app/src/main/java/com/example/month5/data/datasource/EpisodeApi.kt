package com.example.month5.data.datasource

import com.example.month5.data.models.ApiResponseDto
import com.example.month5.data.models.EpisodeDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface EpisodeApi {

    @GET("episode")
    suspend fun getEpisodesByPage(@Query("page") page: Int): ApiResponseDto<EpisodeDto>


    @GET("episode")
    suspend fun getEpisodes(): ApiResponseDto<EpisodeDto>

    @GET("episode/{id}")
    suspend fun getEpisodeById(@Path("id") id: Int): EpisodeDto

}