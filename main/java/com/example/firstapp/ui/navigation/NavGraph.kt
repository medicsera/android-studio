package com.example.firstapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.firstapp.ui.main.AddEditTaskScreen
import com.example.firstapp.ui.main.TasksScreen

@Composable
fun TasksNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "tasks"
    ) {
        composable(route = "tasks") {
            TasksScreen(navController = navController)
        }

        composable(
            route = "add_task/{date}",
            arguments = listOf(
                navArgument("date") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val date = backStackEntry.arguments?.getLong("date") ?: 0L
            AddEditTaskScreen(
                navController = navController,
                taskId = null,
                date = date
            )
        }

        composable(
            route = "edit_task/{taskId}",
            arguments = listOf(
                navArgument("taskId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getLong("taskId") ?: 0L
            AddEditTaskScreen(
                navController = navController,
                taskId = taskId,
                date = null
            )
        }
    }
}
