package com.example.month5.domain.models

data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: Place,
    val location: Place,
    val image: String,
    val episode: List<String>,
    val url: String,
    val created: String
)

data class Place(
    val name: String,
    val url: String
) {
    companion object {
        fun empty() = Place(
            name = "",
            url = ""
        )
    }
}
