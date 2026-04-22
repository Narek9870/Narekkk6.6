package com.example.narekkk.presentation

import com.example.narekkk.domain.Laureate

sealed class LaureatesState {
    object Loading : LaureatesState()
    data class Success(val laureates: List<Laureate>) : LaureatesState()
    data class Error(val message: String) : LaureatesState()
}