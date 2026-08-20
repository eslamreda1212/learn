package com.example.game.presentation.core

sealed class UiText {
    data class Dynamic(val value: String) : UiText()

    fun asString(): String {
        return when (this) {
            is Dynamic -> value
        }
    }
}
