package com.example.month5.domain.usecase

import com.example.month5.domain.repository.CounterRepository

class GetCountUseCase(
    private val repository: CounterRepository
) {
    suspend operator fun invoke() = repository.getCount()
}