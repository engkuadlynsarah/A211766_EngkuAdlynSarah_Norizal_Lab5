
package com.example.a211766_norizal_lab4

import kotlinx.coroutines.flow.Flow

class StudyTaskRepository(
    private val studyTaskDao: StudyTaskDao
) {

    val allTasks: Flow<List<StudyTaskEntity>> =
        studyTaskDao.getAll()

    suspend fun insertTask(taskName: String) {
        val name = taskName.trim()

        if (name.isNotBlank()) {
            studyTaskDao.insert(
                StudyTaskEntity(taskName = name)
            )
        }
    }

    suspend fun deleteTask(taskId: Int) {
        studyTaskDao.delete(taskId)
    }
}
