package com.example.month5.domain.usecase

import com.example.month5.domain.repository.CounterRepository

class DecrementUseCase(
    private val repository: CounterRepository
) {
    suspend operator fun invoke() { repository.decrement() }
}