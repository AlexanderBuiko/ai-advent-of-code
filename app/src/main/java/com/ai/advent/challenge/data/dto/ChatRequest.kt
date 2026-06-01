package com.ai.advent.challenge.data.dto

data class ChatRequest(
    val model: String = "~anthropic/claude-sonnet-latest",
    val messages: List<Message>
)

data class Message(
    val role: String,
    val content: String
)