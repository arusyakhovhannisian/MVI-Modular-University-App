package com.modular_mvi_university.feature.university_list.data.local

import androidx.room.Entity

@Entity(
    tableName = "universities",
    primaryKeys = ["name", "country"],
)
data class UniversityEntity(
    val name: String,
    val country: String,
    val stateProvince: String?,
    val alphaTwoCode: String,
    val website: String?,
)
