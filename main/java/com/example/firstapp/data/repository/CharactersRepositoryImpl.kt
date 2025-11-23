package com.example.firstapp.data.repository

import com.example.firstapp.data.model.CharacterDto
import com.example.firstapp.data.model.CharactersResponseDto
import com.example.firstapp.data.model.EpisodeDto
import com.example.firstapp.data.remote.RickAndMortyApi
import javax.inject.Inject

class CharactersRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi
) : CharactersRepository {

    override suspend fun getCharactersPage(page: Int): CharactersResponseDto =
        api.getCharacters(page)

    override suspend fun getCharacter(id: Int): CharacterDto =
        api.getCharacter(id)

    override suspend fun getEpisodesByUrls(urls: List<String>): List<EpisodeDto> {
        val ids = urls
            .mapNotNull { it.substringAfterLast("/").toIntOrNull() }
        return when {
            ids.isEmpty() -> emptyList()
            ids.size == 1 -> listOf(api.getEpisode(ids[0]))
            else -> api.getEpisodes(ids.joinToString(","))
        }
    }
}