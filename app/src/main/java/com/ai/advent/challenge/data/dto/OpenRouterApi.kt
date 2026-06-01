package com.ai.advent.challenge.data.dto

import retrofit2.http.Body
import retrofit2.http.POST

interface OpenRouterApi {

    @POST("chat/completions")
    suspend fun chat(
        @Body request: ChatRequest
    ): ChatResponse
}