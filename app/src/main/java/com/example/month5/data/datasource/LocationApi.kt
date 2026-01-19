package com.example.month5.data.datasource

import com.example.month5.data.models.ApiResponseDto
import com.example.month5.data.models.LocationDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface LocationApi {

    @GET("location")
    suspend fun getLocationsByPage(@Query("page") page: Int): ApiResponseDto<LocationDto>


    @GET("location")
    suspend fun getLocations(): ApiResponseDto<LocationDto>

    @GET("location/{id}")
    suspend fun getLocationById(@Path("id") id: Int): LocationDto

}