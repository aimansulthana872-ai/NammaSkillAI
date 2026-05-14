package com.nammaskill.ai.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.ai.data.ChatResponse
import com.nammaskill.ai.repository.ChatRepository
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {
    private val chatRepository = ChatRepository()
    
    private val _messages = MutableLiveData<List<Pair<String, Boolean>>>()
    val messages: LiveData<List<Pair<String, Boolean>>> = _messages
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    init {
        _messages.value = listOf()
    }
    
    fun sendMessage(message: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            val currentList = _messages.value.orEmpty().toMutableList()
            currentList.add(Pair(message, true))
            _messages.value = currentList
            
            val result = chatRepository.sendMessage(message)
            result.onSuccess { response ->
                val botMessage = response.choices.firstOrNull()?.message?.content ?: "No response"
                val updatedList = _messages.value.orEmpty().toMutableList()
                updatedList.add(Pair(botMessage, false))
                _messages.value = updatedList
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
