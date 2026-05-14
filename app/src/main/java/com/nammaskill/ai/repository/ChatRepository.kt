package com.nammaskill.ai.repository

import com.nammaskill.ai.data.ChatRequest
import com.nammaskill.ai.data.ChatResponse
import com.nammaskill.ai.data.Message
import com.nammaskill.ai.network.RetrofitClient

class ChatRepository {
    private val apiService = RetrofitClient.apiService
    
    suspend fun sendMessage(userMessage: String, model: String = "gpt-4o-mini"): Result<ChatResponse> {
        return try {
            val request = ChatRequest(
                model = model,
                messages = listOf(Message(role = "user", content = userMessage))
            )
            val response = apiService.chatCompletions(request)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun sendResumePrompt(name: String, education: String, skill: String): Result<ChatResponse> {
        val prompt = "Generate a professional resume for a student with:\nName: $name\nEducation: $education\nSkill: $skill"
        return sendMessage(prompt)
    }
    
    suspend fun sendInterviewPrompt(skill: String): Result<ChatResponse> {
        val prompt = "Act as an interviewer for $skill job. Ask questions and give feedback."
        return sendMessage(prompt)
    }
}
