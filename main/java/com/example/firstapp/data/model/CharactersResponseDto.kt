package com.example.firstapp.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CharactersResponseDto(
    val info: InfoDto,
    val results: List<CharacterDto>
)