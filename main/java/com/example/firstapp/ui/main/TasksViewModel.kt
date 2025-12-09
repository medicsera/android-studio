package com.example.firstapp.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapp.data.Task
import com.example.firstapp.data.TasksRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasksViewModel @Inject constructor(
    private val repository: TasksRepository
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    val selectedDate: StateFlow<Long> =
        repository.selectedDate.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = System.currentTimeMillis()
        )

    val uiState: StateFlow<String> =
        repository.sortingOrder
            .map { sorting ->
                when (sorting) {
                    "date_desc" -> "По дате (убывание)"
                    "date_asc" -> "По дате (возрастание)"
                    "alpha_asc" -> "По алфавиту (А-Я)"
                    "alpha_desc" -> "По алфавиту (Я-А)"
                    else -> "По дате (возрастание)"
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = "По дате (возрастание)"
            )

    init {
        viewModelScope.launch {
            val date = repository.selectedDate.first()
            loadTasks(date)
        }
    }

    private fun loadTasks(date: Long) {
        viewModelScope.launch {
            repository.getTasksForDate(date).collect { list ->
                _tasks.value = list
            }
        }
    }

    fun toggleSorting() {
        viewModelScope.launch {
            val current = repository.sortingOrder.first()
            val next = when (current) {
                "date_asc" -> "date_desc"
                "date_desc" -> "alpha_asc"
                "alpha_asc" -> "alpha_desc"
                else -> "date_asc"
            }
            repository.saveSortingOrder(next)
            loadTasks(selectedDate.value)
        }
    }

    fun setSelectedDate(date: Long) {
        viewModelScope.launch {
            repository.saveSelectedDate(date)
            loadTasks(date)
        }
    }

    fun addTask(task: Task) {
        viewModelScope.launch {
            repository.insertTask(task)
            loadTasks(selectedDate.value)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
            loadTasks(selectedDate.value)
        }
    }

    fun toggleTaskComplete(task: Task) {
        viewModelScope.launch {
            val updated = task.copy(isCompleted = !task.isCompleted)
            repository.updateTask(updated)
            loadTasks(selectedDate.value)
        }
    }
}
