package com.example.month5.presentation.counter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.month5.domain.model.Count
import com.example.month5.domain.usecase.DecrementUseCase
import com.example.month5.domain.usecase.GetCountUseCase
import com.example.month5.domain.usecase.IncrementUseCase
import com.example.month5.domain.usecase.ResetUseCase
import com.example.month5.presentation.model.UIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CounterViewModel(
    private val incrementUseCase: IncrementUseCase,
    private val decrementUseCase: DecrementUseCase,
    private val resetUseCase: ResetUseCase,
    private val getCountUseCase: GetCountUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<UIState<Count>>(UIState.Loading)
    val state = _state.asStateFlow()

    init {
        loadCount()
    }

    fun loadCount() {
        viewModelScope.launch {
            _state.value = UIState.Loading

            try {
                val count = getCountUseCase()
                _state.value = UIState.Success(count)
            } catch (e: Exception) {
                _state.value = UIState.Error(e.message ?: "")
            }
        }
    }

    fun increment() {
        viewModelScope.launch {
            incrementUseCase()
            loadCount()
        }
    }

    fun decrement() {
        viewModelScope.launch {
            decrementUseCase()
            loadCount()
        }
    }

    fun reset() {
        viewModelScope.launch {
            resetUseCase()
            loadCount()
        }
    }
}