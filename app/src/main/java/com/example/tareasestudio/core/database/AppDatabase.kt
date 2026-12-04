package com.example.tareasestudio.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.tareasestudio.feature.task.data.local.TareaDao
import com.example.tareasestudio.feature.task.data.local.TareaEntity

@Database(entities = [TareaEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tareaDao(): TareaDao
}