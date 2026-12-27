
package com.example.a211766_norizal_lab4

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [StudyTaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class StudySproutDatabase : RoomDatabase() {

    abstract fun studyTaskDao(): StudyTaskDao

    companion object {

        @Volatile
        private var INSTANCE: StudySproutDatabase? = null

        fun getDatabase(context: Context): StudySproutDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    StudySproutDatabase::class.java,
                    "studysprout_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
