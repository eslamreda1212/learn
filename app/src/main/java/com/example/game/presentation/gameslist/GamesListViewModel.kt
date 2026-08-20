package com.example.game.presentation.gameslist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.game.BuildConfig
import com.example.game.domain.model.Game
import com.example.game.domain.model.Genre
import com.example.game.domain.usecase.GetGamesByGenreUseCase
import com.example.game.domain.usecase.GetGenresUseCase
import com.example.game.presentation.common.UserMessages
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class GamesListViewModel @Inject constructor(
    private val getGamesByGenre: GetGamesByGenreUseCase,
    private val getGenres: GetGenresUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GamesListUiState())
    val state: StateFlow<GamesListUiState> = _state

    private var currentPage = 1
    private val pageSize = 20
    private val genresPageSize = 40

    init {
        loadGenres()
    }

    fun retryGenres() {
        loadGenres()
    }

    private fun loadGenres() {
        if (BuildConfig.RAWG_API_KEY.isBlank()) {
            _state.update {
                it.copy(
                    isGenresLoading = false,
                    genresErrorMessage = UserMessages.missingRawgApiKey(),
                    errorMessage = UserMessages.missingRawgApiKey()
                )
            }
            return
        }

        _state.update { it.copy(isGenresLoading = true, genresErrorMessage = null) }

        viewModelScope.launch {
            runCatching { getGenres(page = 1, pageSize = genresPageSize) }
                .onSuccess { genres ->
                    val list = if (genres.isNotEmpty()) genres else DefaultGenres
                    val selected = list.firstOrNull() ?: DefaultGenres.first()

                    _state.update { old ->
                        old.copy(
                            genres = list,
                            selectedGenre = selected,
                            isGenresLoading = false,
                            genresErrorMessage = null,
                            query = "",
                            allGames = emptyList(),
                            visibleGames = emptyList(),
                            errorMessage = null,
                            pagingErrorMessage = null,
                            endReached = false
                        )
                    }
                    currentPage = 1
                    loadInitial()
                }
                .onFailure { t ->
                    _state.update { old ->
                        old.copy(
                            isGenresLoading = false,
                            genresErrorMessage = toUserMessage(t),
                            genres = DefaultGenres,
                            selectedGenre = DefaultGenres.first()
                        )
                    }
                    currentPage = 1
                    loadInitial()
                }
        }
    }

    fun onQueryChange(value: String) {
        _state.update { old ->
            val newVisible = filterGames(old.allGames, value)
            old.copy(
                query = value,
                visibleGames = newVisible,
                errorMessage = null,
                pagingErrorMessage = null
            )
        }
    }

    fun onGenreSelected(genre: Genre) {
        if (genre.slug == _state.value.selectedGenre.slug) return
        _state.update {
            it.copy(
                selectedGenre = genre,
                query = "",
                allGames = emptyList(),
                visibleGames = emptyList(),
                isLoading = true,
                isPaging = false,
                errorMessage = null,
                pagingErrorMessage = null,
                endReached = false
            )
        }
        currentPage = 1
        loadInitial()
    }

    fun retryInitial() {
        currentPage = 1
        _state.update {
            it.copy(
                isLoading = true,
                errorMessage = null,
                pagingErrorMessage = null,
                endReached = false,
                allGames = emptyList(),
                visibleGames = emptyList()
            )
        }
        loadInitial()
    }

    fun loadNextPage() {
        val s = _state.value
        if (s.isLoading || s.isPaging || s.endReached) return
        if (s.errorMessage != null) return

        if (BuildConfig.RAWG_API_KEY.isBlank()) {
            _state.update {
                it.copy(pagingErrorMessage = UserMessages.missingRawgApiKey())
            }
            return
        }

        _state.update { it.copy(isPaging = true, pagingErrorMessage = null) }

        viewModelScope.launch {
            runCatching {
                getGamesByGenre(
                    genreSlug = _state.value.selectedGenre.slug,
                    page = currentPage + 1,
                    pageSize = pageSize
                )
            }.onSuccess { page ->
                val newItems: List<Game> = page.items
                currentPage += 1

                _state.update { old ->
                    val merged = old.allGames + newItems
                    val visible = filterGames(merged, old.query)
                    old.copy(
                        allGames = merged,
                        visibleGames = visible,
                        isPaging = false,
                        endReached = page.endReached
                    )
                }
            }.onFailure { t ->
                _state.update { old ->
                    old.copy(
                        isPaging = false,
                        pagingErrorMessage = toUserMessage(t)
                    )
                }
            }
        }
    }

    fun retryPaging() {
        loadNextPage()
    }

    private fun loadInitial() {
        if (BuildConfig.RAWG_API_KEY.isBlank()) {
            _state.update {
                it.copy(
                    isLoading = false,
                    errorMessage = UserMessages.missingRawgApiKey()
                )
            }
            return
        }

        _state.update { it.copy(isLoading = true, errorMessage = null, pagingErrorMessage = null) }

        viewModelScope.launch {
            runCatching {
                getGamesByGenre(
                    genreSlug = _state.value.selectedGenre.slug,
                    page = 1,
                    pageSize = pageSize
                )
            }.onSuccess { page ->
                currentPage = 1
                _state.update { old ->
                    val visible = filterGames(page.items, old.query)
                    old.copy(
                        allGames = page.items,
                        visibleGames = visible,
                        isLoading = false,
                        endReached = page.endReached
                    )
                }
            }.onFailure { t ->
                _state.update { old ->
                    old.copy(
                        isLoading = false,
                        errorMessage = toUserMessage(t)
                    )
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

    private fun filterGames(games: List<Game>, query: String): List<Game> {
        val q = query.trim()
        if (q.isEmpty()) return games
        return games.filter { it.name.contains(q, ignoreCase = true) }
    }
}
