package com.example.game.presentation.common

object UserMessages {
    fun missingRawgApiKey(): String {
        return "RAWG API key is not set yet. Add RAWG_API_KEY to local.properties (or gradle.properties), then Sync the project and run again."
    }

    fun invalidRawgApiKey(): String {
        return "Your RAWG API key looks invalid (HTTP 401). Please double-check the RAWG_API_KEY value and try again."
    }

    fun genericError(): String {
        return "Something went wrong. Please try again."
    }
}
