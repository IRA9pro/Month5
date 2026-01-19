package com.example.month5.domain.models

import kotlin.Int

data class ApiResponse<T>(
    val info: PageInfo,
    val results: List<T>
)

data class PageInfo(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
) {
    companion object {
        fun empty() = PageInfo(
            count = 0,
            pages = 0,
            next = null,
            prev = null
        )
    }
}