
package com.example.a211766_norizal_lab4

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyTaskDao {

    @Insert
    suspend fun insert(task: StudyTaskEntity)

    @Query("SELECT * FROM study_tasks ORDER BY id DESC")
    fun getAll(): Flow<List<StudyTaskEntity>>

    @Query("DELETE FROM study_tasks WHERE id = :taskId")
    suspend fun delete(taskId: Int)
}
