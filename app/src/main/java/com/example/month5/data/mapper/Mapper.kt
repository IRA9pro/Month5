package com.example.month5.data.mapper

import com.example.month5.data.model.CountDto
import com.example.month5.domain.model.Count
import com.example.month5.domain.model.TypeOfOperations
import kotlin.Int

fun CountDto.toDomain() = Count(
    count = count.orDefault,
    countOfIncrement = countOfIncrement.orDefault,
    countOfDecrement = countOfDecrement.orDefault,
    typeOfOperation = TypeOfOperations.toTypeOfOperations(typeOfOperation)
)

val Int?.orDefault: Int
    get() = this ?: 0