package com.nammaskill.ai.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.ai.data.ChatResponse
import com.nammaskill.ai.repository.ChatRepository
import kotlinx.coroutines.launch

class ResumeViewModel : ViewModel() {
    private val chatRepository = ChatRepository()
    
    private val _resumeContent = MutableLiveData<String>()
    val resumeContent: LiveData<String> = _resumeContent
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    fun generateResume(name: String, education: String, skill: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            val result = chatRepository.sendResumePrompt(name, education, skill)
            result.onSuccess { response ->
                _resumeContent.value = response.choices.firstOrNull()?.message?.content ?: ""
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
