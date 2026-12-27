
package com.example.a211766_norizal_lab4

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.a211766_norizal_lab3.ui.theme.AppTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun StudySproutNavigation() {

    val navController = rememberNavController()
    val context = LocalContext.current

    // Connect Room Database → DAO → Repository
    val database = StudySproutDatabase.getDatabase(context)
    val repository = StudyTaskRepository(database.studyTaskDao())

    // Create shared ViewModel using Repository
    val studyViewModel: StudySessionViewModel = viewModel(
        factory = StudySessionViewModelFactory(repository)
    )

    // Observe tasks stored in Room
    val savedTasks by studyViewModel.studyTasks.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "focus"
    ) {

        // SCREEN 1: Focus
        composable("focus") {
            StudySproutHome(
                onStartFocus = {
                    navController.navigate("details")
                },
                onStatisticsClick = {
                    navController.navigate("statistics")
                },
                onAddTaskClick = {
                    navController.navigate("addTask")
                },
                studyViewModel = studyViewModel
            )
        }

        // SCREEN 2: Session Details
        composable("details") {
            SessionDetailsScreen(
                studyViewModel = studyViewModel,
                onStatisticsClick = {
                    navController.navigate("statistics")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // SCREEN 3: Statistics
        composable("statistics") {
            StatisticsScreen(
                studyViewModel = studyViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // SCREEN 4: Add Study Task
        composable("addTask") {
            AddStudyTaskScreen(
                onAddTask = { task ->
                    studyViewModel.addTask(task)
                },
                onViewTasks = {
                    navController.navigate("taskList")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // SCREEN 5: My Study Tasks
        composable("taskList") {
            StudyTaskListScreen(
                tasks = savedTasks.map { it.taskName },
                onAddMore = {
                    navController.navigate("addTask")
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudySproutNavigationPreview() {
    AppTheme {
        StudySproutNavigation()
    }
}
