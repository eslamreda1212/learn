package com.example.game.presentation.gamedetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.game.BuildConfig
import com.example.game.domain.usecase.GetGameDetailsUseCase
import com.example.game.presentation.common.UserMessages
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class GameDetailsViewModel @Inject constructor(
    private val getGameDetails: GetGameDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(GameDetailsUiState(isLoading = true))
    val state: StateFlow<GameDetailsUiState> = _state

    private val id: Int = checkNotNull(savedStateHandle["id"])

    init {
        load()
    }

    fun retry() {
        load()
    }

    private fun load() {
        if (BuildConfig.RAWG_API_KEY.isBlank()) {
            _state.update {
                it.copy(
                    isLoading = false,
                    errorMessage = UserMessages.missingRawgApiKey()
                )
            }
            return
        }

        _state.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            runCatching { getGameDetails(id) }
                .onSuccess { details ->
                    _state.update { it.copy(isLoading = false, data = details) }
                }
                .onFailure { t ->
                    _state.update {
                        it.copy(isLoading = false, errorMessage = toUserMessage(t))
                    }
                }
        }
    }

    private fun toUserMessage(t: Throwable): String {
        return when {
            t is HttpException && t.code() == 401 -> UserMessages.invalidRawgApiKey()
            else -> t.message ?: UserMessages.genericError()
        }
    }
}
