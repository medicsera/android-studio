package com.example.firstapp.data.presentation.characters_list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapp.data.model.CharacterDto
import com.example.firstapp.data.repository.CharactersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersListViewModel @Inject constructor(
    private val repository: CharactersRepository
) : ViewModel() {

    var state by mutableStateOf(CharactersListState())
        private set

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        if (state.isLoading || state.isEndReached) return

        viewModelScope.launch {
            try {
                state = state.copy(isLoading = true, error = null)
                val nextPage = state.currentPage
                val response = repository.getCharactersPage(nextPage)
                val newList= state.items + response.results
                val totalPages = response.info.pages

                state = state.copy(
                    items = newList,
                    isLoading = false,
                    currentPage = nextPage + 1,
                    totalPages = totalPages,
                    isEndReached = nextPage >= totalPages
                )
            } catch (e: Exception) {
                state = state.copy(
                    isLoading = false,
                    error = e.message ?: "Неизвестная ошибка"
                )
            }
        }
    }
}