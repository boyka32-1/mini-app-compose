package com.example.mini_app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mini_app.screens.TaskDetailScreen
import com.example.mini_app.screens.TaskListScreen
import com.example.mini_app.viewmodel.TaskViewModel

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val taskViewModel: TaskViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "task_list"
    ) {
        composable("task_list") {
            TaskListScreen(
                navController = navController,
                viewModel = taskViewModel
            )
        }

        composable(
            route = "detail/{taskId}",
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: 0

            TaskDetailScreen(
                navController = navController,
                viewModel = taskViewModel,
                taskId = taskId
            )
        }
    }
}