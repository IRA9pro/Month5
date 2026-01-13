package com.example.month5.data.repository

import com.example.month5.data.datasource.CountDataSource
import com.example.month5.data.mapper.toDomain
import com.example.month5.domain.model.Count
import com.example.month5.domain.repository.CounterRepository

class CounterRepositoryImplementation(
    private val api: CountDataSource
) : CounterRepository {
    override suspend fun getCount() = api.getCount().toDomain()
    override suspend fun increment() = api.increment()
    override suspend fun decrement() = api.decrement()
    override suspend fun reset() = api.reset()
}