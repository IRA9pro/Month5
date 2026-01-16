package com.example.month5.data.mapper

import com.example.month5.data.models.ApiResponseDto
import com.example.month5.data.models.CharacterDto
import com.example.month5.data.models.EpisodeDto
import com.example.month5.data.models.LocationDto
import com.example.month5.data.models.PageInfoDto
import com.example.month5.data.models.PlaceDto
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Character
import com.example.month5.domain.models.Episode
import com.example.month5.domain.models.Location
import com.example.month5.domain.models.PageInfo
import com.example.month5.domain.models.Place


// Api

fun PageInfoDto.toDomain() =
    PageInfo(
        count = count,
        pages = pages,
        next = next,
        prev = prev
    )

fun <T, R> ApiResponseDto<T>.toDomain(
    mapper: (T) -> R
): ApiResponse<R> =
    ApiResponse(
        info = info.toDomain(),
        results = results.map(mapper)
    )

// Character

fun CharacterDto.toDomain() =
    Character(
        id = id,
        name = name,
        status = status,
        species = species,
        type = type,
        gender = gender,
        origin = origin.toDomain(),
        location = location.toDomain(),
        image = image,
        episode = episode,
        url = url,
        created = created
    )

fun PlaceDto.toDomain() =
    Place(
        name = name,
        url = url
    )


// Location

fun LocationDto.toDomain() =
    Location(
        id = id,
        name = name,
        type = type,
        dimension = dimension,
        residents = residents,
        url = url,
        created = created
    )


// Location

fun EpisodeDto.toDomain() =
    Episode(
        id = id,
        name = name,
        airDate = airDate,
        episode = episode,
        characters = characters,
        url = url,
        created = created
    )
