package com.example.firstapp.data.presentation.characters_list

import com.example.firstapp.data.model.CharacterDto

data class CharactersListState(
    val items: List<CharacterDto> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentPage: Int = 1,
    val totalPages: Int = 1,
    val isEndReached: Boolean = false
)