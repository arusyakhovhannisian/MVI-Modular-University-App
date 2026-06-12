package com.modular_mvi_university.feature.university_list.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UniversityDao {
    @Query("SELECT * FROM universities WHERE country = :country ORDER BY name ASC")
    suspend fun getByCountry(country: String): List<UniversityEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(universities: List<UniversityEntity>)

    @Query("DELETE FROM universities WHERE country = :country")
    suspend fun deleteByCountry(country: String)
}
