package com.example.mychatasistapplication


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val isLoading: Boolean = false
)

class ChatViewModel(private val repository: ChatRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun sendMessage(text: String) {
        if (text.isBlank()) return

        val userMessage = ChatMessage(text = text.trim(), isUser = true)

        // 1. Append user message immediately and set loading state
        _uiState.update { currentState ->
            currentState.copy(
                messages = currentState.messages + userMessage,
                isLoading = true
            )
        }

        // 2. Fetch AI response asynchronously
        viewModelScope.launch {
            val result = repository.sendMessage(text.trim())

            val botMessage = result.fold(
                onSuccess = { reply ->
                    ChatMessage(text = reply, isUser = false)
                },
                onFailure = { error ->
                    ChatMessage(
                        text = "Error: ${error.localizedMessage ?: "Something went wrong"}",
                        isUser = false,
                        isError = true
                    )
                }
            )

            // 3. Append AI response and clear loading state
            _uiState.update { currentState ->
                currentState.copy(
                    messages = currentState.messages + botMessage,
                    isLoading = false
                )
            }
        }
    }
}
