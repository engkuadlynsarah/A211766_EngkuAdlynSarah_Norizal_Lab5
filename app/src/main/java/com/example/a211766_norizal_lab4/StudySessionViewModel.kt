
package com.example.a211766_norizal_lab4

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudySessionViewModel(
    private val repository: StudyTaskRepository
) : ViewModel() {

    // Lab 4: Shared study session
    var studySession by mutableStateOf(StudySession())
        private set

    fun updateGoal(newGoal: String) {
        studySession = studySession.copy(
            goal = newGoal.ifBlank { "Stay focused!" }
        )
    }

    // Lab 5: Persistent study tasks from Room Database
    val studyTasks: StateFlow<List<StudyTaskEntity>> =
        repository.allTasks.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Save new task into Room
    fun addTask(newTask: String) {
        viewModelScope.launch {
            repository.insertTask(newTask)
        }
    }

    // Delete task from Room
    fun deleteTask(taskId: Int) {
        viewModelScope.launch {
            repository.deleteTask(taskId)
        }
    }
}

// Factory to provide Repository to ViewModel
class StudySessionViewModelFactory(
    private val repository: StudyTaskRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(
                StudySessionViewModel::class.java
            )
        ) {
            return StudySessionViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
