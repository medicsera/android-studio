package com.example.firstapp.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.firstapp.ui.components.DateNavigation
import com.example.firstapp.ui.components.TaskItem
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksScreen(
    navController: NavController,
    viewModel: TasksViewModel = hiltViewModel()
) {
    val tasks by viewModel.tasks.collectAsState()
    val selectedDate by viewModel.selectedDate.collectAsState(initial = System.currentTimeMillis())
    val uiState by viewModel.uiState.collectAsState()

    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tasks") },
                actions = {
                    IconButton(onClick = { viewModel.toggleSorting() }) {
                        Icon(
                            imageVector = Icons.Default.Sort,
                            contentDescription = "Сортировка"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("add_task/$selectedDate")
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Добавить задачу")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {

            DateNavigation(
                selectedDate = selectedDate,
                onDateChange = { date ->
                    coroutineScope.launch {
                        viewModel.setSelectedDate(date)
                    }
                }
            )

            Text(
                text = uiState,
                modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
            )

            LazyColumn {
                items(
                    items = tasks,
                    key = { task -> task.id }
                ) { task ->
                    TaskItem(
                        task = task,
                        onEdit = {
                            navController.navigate("edit_task/${task.id}")
                        },
                        onDelete = {
                            coroutineScope.launch {
                                viewModel.deleteTask(task)
                            }
                        },
                        onToggleComplete = {
                            coroutineScope.launch {
                                viewModel.toggleTaskComplete(task)
                            }
                        }
                    )
                }
            }
        }
    }
}
