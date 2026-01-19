package com.example.month5.presentation.fragment.episode

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.month5.domain.models.ApiResponse
import com.example.month5.domain.models.Episode
import com.example.month5.domain.usecase.episode.GetEpisodesUseCase
import com.example.month5.presentation.models.UIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EpisodesViewModel(
    private val getEpisodesUseCase: GetEpisodesUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<UIState<ApiResponse<Episode>>>(UIState.Loading)
    val state = _state.asStateFlow()

    init {
        loadCharacter()
    }

    fun loadCharacter() {
        viewModelScope.launch {
            _state.value = UIState.Loading
            try {
                val characters = getEpisodesUseCase()
                _state.value = UIState.Success(characters)
            } catch (e: Exception) {
                _state.value = UIState.Error(e.message ?: "")
            }
        }
    }
}