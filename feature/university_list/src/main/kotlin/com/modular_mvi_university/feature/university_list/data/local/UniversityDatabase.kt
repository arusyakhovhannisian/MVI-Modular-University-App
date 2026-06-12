package com.modular_mvi_university.feature.university_list.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [UniversityEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class UniversityDatabase : RoomDatabase() {
    abstract fun universityDao(): UniversityDao
}
