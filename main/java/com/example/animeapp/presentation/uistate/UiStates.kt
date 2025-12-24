package com.example.animeapp.presentation.uistate

import com.example.animeapp.domain.model.Anime
import java.util.Collections.emptyList

data class AnimeListUiState(
    val animes: List<Anime> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentPage: Int = 1,
    val hasMore: Boolean = true,
    val searchQuery: String = ""
)

sealed class AnimeListEvent {
    object LoadAnimes : AnimeListEvent()
    data class Search(val query: String) : AnimeListEvent()
    object LoadMore : AnimeListEvent()
    object Retry : AnimeListEvent()
}

data class AnimeDetailUiState(
    val anime: Anime? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSaved: Boolean = false,
    val status: String = "watching"
)

sealed class AnimeDetailEvent {
    data class LoadAnime(val id: Int) : AnimeDetailEvent()
    data class AddToList(val status: String) : AnimeDetailEvent()
    object RemoveFromList : AnimeDetailEvent()
    object CheckSaveStatus : AnimeDetailEvent()
}

data class MyListUiState(
    val watching: List<Anime> = emptyList(),
    val completed: List<Anime> = emptyList(),
    val planToWatch: List<Anime> = emptyList(),
    val dropped: List<Anime> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedTab: String = "watching"
)

sealed class MyListEvent {
    data class LoadList(val status: String) : MyListEvent()
    data class RemoveFromList(val animeId: Int) : MyListEvent()
    object Retry : MyListEvent()
}