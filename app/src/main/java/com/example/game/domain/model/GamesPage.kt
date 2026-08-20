package com.example.game.domain.model

data class GamesPage(
    val items: List<Game>,
    val endReached: Boolean
)
