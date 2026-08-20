package com.example.game.presentation.gamedetails

import com.example.game.domain.model.GameDetails

data class GameDetailsUiState(
    val isLoading: Boolean = false,
    val data: GameDetails? = null,
    val errorMessage: String? = null
)
