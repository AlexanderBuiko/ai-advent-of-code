package com.ai.advent.challenge.data.dto

data class ChatResponse(
    val choices: List<Choice>
)

data class Choice(
    val message: Message
)