package com.nammaskill.ai.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.ai.repository.ChatRepository
import com.nammaskill.ai.utils.TextUtils
import kotlinx.coroutines.launch

class InterviewViewModel : ViewModel() {
    private val chatRepository = ChatRepository()
    
    private val _interviewContent = MutableLiveData<String>()
    val interviewContent: LiveData<String> = _interviewContent
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    private var currentQuestion: String = ""
    private var currentRole: String = ""
    
    fun startInterview(skill: String) {
        currentRole = skill
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            val prompt = "Act as an expert interviewer for a $skill position. " +
                    "Ask me one challenging technical question. Just the question, no intro."
            
            val result = chatRepository.sendMessage(prompt)
            result.onSuccess { response ->
                val content = response.choices.firstOrNull()?.message?.content ?: ""
                currentQuestion = content
                _interviewContent.value = TextUtils.cleanMarkdown(content)
            }.onFailure { exception ->
                _error.value = exception.message
            }
            
            _isLoading.value = false
        }
    }
    
    fun submitAnswer(answer: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            val evaluationPrompt = "Evaluate this answer for a $currentRole interview:\n" +
                    "Question: $currentQuestion\n" +
                    "User Answer: $answer\n" +
                    "Give professional feedback, a score out of 10, and improvement tips. " +
                    "Then ask the next question."
            
            val result = chatRepository.sendMessage(evaluationPrompt)
            result.onSuccess { response ->
                val content = response.choices.firstOrNull()?.message?.content ?: ""
                // Extract next question if possible, or just show everything sanitized
                _interviewContent.value = TextUtils.cleanMarkdown(content)
                // Update current question for next turn (simplified logic)
                currentQuestion = content
            }.onFailure { exception ->
                _error.value = exception.message
            }
            
            _isLoading.value = false
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}
