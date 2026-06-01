package com.ai.advent.challenge.presentation

data class UiState(
    val isLoading: Boolean = false,
    val selectedQuestion: String = "weather_paris",
    val answer: String? = null
)