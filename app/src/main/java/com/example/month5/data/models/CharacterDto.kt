package com.example.month5.data.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterDto(
    @SerialName("id")
    val id: Int?,
    @SerialName("name")
    val name: String?,
    @SerialName("status")
    val status: String?,
    @SerialName("species")
    val species: String?,
    @SerialName("type")
    val type: String?,
    @SerialName("gender")
    val gender: String?,
    @SerialName("origin")
    val origin: PlaceDto?,
    @SerialName("location")
    val location: PlaceDto?,
    @SerialName("image")
    val image: String?,
    @SerialName("episode")
    val episode: List<String>?,
    @SerialName("url")
    val url: String?,
    @SerialName("created")
    val created: String?
)

@Serializable
data class PlaceDto(
    @SerialName("name")
    val name: String?,
    @SerialName("url")
    val url: String?
)
