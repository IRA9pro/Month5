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

val Int?.orDefault: Int
    get() = this ?: 0

// Api

fun <T, R> ApiResponseDto<T>.toDomain(mapper: (T) -> R) =
    ApiResponse(
        info = info?.toDomain() ?: PageInfo.empty(),
        results = results?.map(mapper).orEmpty()
    )

fun PageInfoDto.toDomain() =
    PageInfo(
        count = count.orDefault,
        pages = pages.orDefault,
        next = next,
        prev = prev
    )

// Character

fun CharacterDto.toDomain() =
    Character(
        id = id ?: -1,
        name = name.orEmpty(),
        status = status.orEmpty(),
        species = species.orEmpty(),
        type = type.orEmpty(),
        gender = gender.orEmpty(),
        origin = origin?.toDomain() ?: Place.empty(),
        location = location?.toDomain() ?: Place.empty(),
        image = image.orEmpty(),
        episode = episode.orEmpty(),
        url = url.orEmpty(),
        created = created.orEmpty()
    )

fun PlaceDto.toDomain() =
    Place(
        name = name.orEmpty(),
        url = url.orEmpty()
    )


// Location

fun LocationDto.toDomain() =
    Location(
        id = id ?: -1,
        name = name.orEmpty(),
        type = type.orEmpty(),
        dimension = dimension.orEmpty(),
        residents = residents.orEmpty(),
        url = url.orEmpty(),
        created = created.orEmpty()
    )


// Location

fun EpisodeDto.toDomain() =
    Episode(
        id = id ?: -1,
        name = name.orEmpty(),
        airDate = airDate.orEmpty(),
        episode = episode.orEmpty(),
        characters = characters.orEmpty(),
        url = url.orEmpty(),
        created = created.orEmpty()
    )