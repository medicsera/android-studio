package com.example.animeapp.data.repository

import com.example.animeapp.data.local.AnimeDao
import com.example.animeapp.data.local.AnimeEntity
import com.example.animeapp.data.remote.AnimeApi
import com.example.animeapp.data.remote.dto.AnimeDto
import com.example.animeapp.domain.model.Anime
import com.example.animeapp.domain.model.Result
import com.example.animeapp.domain.repository.AnimeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class AnimeRepositoryImpl(
    private val api: AnimeApi,
    private val dao: AnimeDao
) : AnimeRepository {

    override fun getTopAnime(forceRefresh: Boolean): Flow<Result<List<Anime>>> = flow {
        emit(Result.Loading)

        // 1. Сначала показываем кэш
        val cachedData = dao.getAllAnime().map { it.toDomain() }
        if (cachedData.isNotEmpty()) {
            emit(Result.Success(cachedData))
        }

        val shouldLoadFromNetwork = forceRefresh || cachedData.isEmpty()

        if (shouldLoadFromNetwork) {
            try {
                val response = api.getTopAnime()
                val entities = response.data.map { it.toEntity() }

                // Обновляем кэш
                dao.clearAll()
                dao.insertAll(entities)

                // Эмитим новые данные
                emit(Result.Success(entities.map { it.toDomain() }))
            } catch (e: IOException) {
                if (cachedData.isEmpty()) emit(Result.Error("Нет соединения с сетью", e))
            } catch (e: HttpException) {
                if (cachedData.isEmpty()) emit(Result.Error("Ошибка сервера", e))
            }
        }
    }

    override fun getAnimeById(id: Int): Flow<Result<Anime>> = flow {
        emit(Result.Loading)

        val cached = dao.getAnimeById(id)?.toDomain()
        if (cached != null) {
            emit(Result.Success(cached))
        }

        try {
            val response = api.getAnimeById(id)
            val entity = response.data.toEntity()
            dao.insert(entity)
            emit(Result.Success(entity.toDomain()))
        } catch (e: Exception) {
            if (cached == null) emit(Result.Error("Ошибка загрузки деталей", e))
        }
    }

    // Mappers
    private fun AnimeEntity.toDomain() = Anime(id, title, imageUrl, score, synopsis, episodes)
    private fun AnimeDto.toEntity() = AnimeEntity(
        id = malId,
        title = title,
        imageUrl = (images.jpg.largeImageUrl ?: images.jpg.imageUrl).replace("https://", "http://"),
        score = score,
        synopsis = synopsis,
        episodes = episodes
    )

}
