package com.ai.advent.challenge.data.dto

class ChatRepository(
    private val api: OpenRouterApi
) {

    suspend fun ask(question: String): String {
        val response = api.chat(
            ChatRequest(
                messages = listOf(
                    Message("user", question)
                )
            )
        )

        return response.choices.firstOrNull()?.message?.content
            ?: "No response"
    }
}