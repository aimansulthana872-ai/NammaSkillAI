package com.nammaskill.ai.data

data class ChatResponse(
    val id: String,
    val choices: List<Choice>
)

data class Choice(
    val message: Message,
    val index: Int
)
