package com.example.month5.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ApiResponseDto<T>(
    @SerialName("info")
    val info: PageInfoDto?,

    @SerialName("results")
    val results: List<T>?
)

@Serializable
data class PageInfoDto(
    @SerialName("count")
    val count: Int?,

    @SerialName("pages")
    val pages: Int?,

    @SerialName("next")
    val next: String?,

    @SerialName("prev")
    val prev: String?
)