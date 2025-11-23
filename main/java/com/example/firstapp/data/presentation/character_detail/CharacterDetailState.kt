package com.example.firstapp.data.presentation.character_detail

import com.example.firstapp.data.model.CharacterDto
import com.example.firstapp.data.model.EpisodeDto

data class CharacterDetailState(
    val character: CharacterDto? = null,
    val episodes: List<EpisodeDto> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)