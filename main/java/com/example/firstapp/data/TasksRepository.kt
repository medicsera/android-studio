package com.example.firstapp.data

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TasksRepository @Inject constructor(
    private val taskDao: TaskDao,
    private val settingsDataStore: SettingsDataStore
) {

    // поток настроек
    val sortingOrder = settingsDataStore.sortingOrder
    val selectedDate = settingsDataStore.selectedDate

    fun getTasksForDate(date: Long): Flow<List<Task>> {
        return taskDao.getTasksForDate(date)
    }

    suspend fun insertTask(task: Task) {
        taskDao.insert(task)
    }

    suspend fun updateTask(task: Task) {
        taskDao.update(task)
    }

    suspend fun deleteTask(task: Task) {
        taskDao.delete(task)
    }

    suspend fun getTaskById(id: Long): Task? {
        return taskDao.getTaskById(id)
    }

    suspend fun saveSortingOrder(order: String) {
        settingsDataStore.saveSortingOrder(order)
    }

    suspend fun saveSelectedDate(date: Long) {
        settingsDataStore.saveSelectedDate(date)
    }
}
