package com.ai.advent.challenge.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ai.advent.challenge.data.dto.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val chatRepository: ChatRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(UiState())
    val state = _state.asStateFlow()

    fun selectQuestion(q: String) {
        _state.update { it.copy(selectedQuestion = q) }
    }

    fun sendRequest() {
        val prompt = when (_state.value.selectedQuestion) {
            "weather_paris" -> "Какая погода в Париже?"
            "weather_london" -> "Какая погода в Лондоне?"
            "weather_rome" -> "Какая погода в Риме?"
            else -> "Какая погода?"
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, answer = null) }

            val result = chatRepository.ask(prompt)

            _state.update {
                it.copy(isLoading = false, answer = result)
            }
        }
    }
}