package com.example.mykhanaapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface FoodUiState {
    object Loading : FoodUiState
    data class Success(val meals: List<Meal>) : FoodUiState
    data class Error(val message: String) : FoodUiState
}

class FoodViewModel(
    private val repository: FoodRepository = FoodRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<FoodUiState>(FoodUiState.Loading)
    val uiState: StateFlow<FoodUiState> = _uiState

    init {
        fetchMeals()
    }

    fun fetchMeals(query: String = "") {
        viewModelScope.launch {
            _uiState.value = FoodUiState.Loading
            repository.getMeals(query).fold(
                onSuccess = { _uiState.value = FoodUiState.Success(it) },
                onFailure = { _uiState.value = FoodUiState.Error(it.message ?: "Unknown Error") }
            )
        }
    }
}
