package com.example.game.presentation.gameslist

import com.example.game.domain.model.Game
import com.example.game.domain.model.Genre

data class GamesListUiState(
    val genres: List<Genre> = DefaultGenres,
    val isGenresLoading: Boolean = false,
    val genresErrorMessage: String? = null,
    val selectedGenre: Genre = DefaultGenres.first(),
    val query: String = "",
    val allGames: List<Game> = emptyList(),
    val visibleGames: List<Game> = emptyList(),
    val isLoading: Boolean = false,
    val isPaging: Boolean = false,
    val errorMessage: String? = null,
    val pagingErrorMessage: String? = null,
    val endReached: Boolean = false
)
