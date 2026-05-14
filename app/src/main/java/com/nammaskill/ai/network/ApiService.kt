package com.nammaskill.ai.network

import com.nammaskill.ai.data.ChatRequest
import com.nammaskill.ai.data.ChatResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("chat/completions")
    suspend fun chatCompletions(@Body request: ChatRequest): ChatResponse
}
