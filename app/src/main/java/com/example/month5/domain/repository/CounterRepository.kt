package com.example.month5.domain.repository

import com.example.month5.domain.model.Count

interface CounterRepository {
    suspend fun getCount(): Count
    suspend fun increment()
    suspend fun decrement()
    suspend fun reset()
}