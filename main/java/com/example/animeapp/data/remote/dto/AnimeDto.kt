package com.example.animeapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AnimeResponse(
    val data: List<AnimeDto>
)

@Serializable
data class AnimeSingleResponse(
    val data: AnimeDto
)

@Serializable
data class AnimeDto(
    @SerialName("mal_id") val malId: Int,
    val title: String,
    val images: AnimeImagesDto,
    val score: Double? = null,
    val synopsis: String? = null,
    val episodes: Int? = null
)

@Serializable
data class AnimeImagesDto(
    val jpg: AnimeImageDto
)

@Serializable
data class AnimeImageDto(
    @SerialName("image_url") val imageUrl: String,
    @SerialName("large_image_url") val largeImageUrl: String? = null
)
