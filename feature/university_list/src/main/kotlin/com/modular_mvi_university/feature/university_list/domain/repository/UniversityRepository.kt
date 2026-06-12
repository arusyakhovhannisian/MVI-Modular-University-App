package com.modular_mvi_university.feature.university_list.domain.repository

import com.modular_mvi_university.core.model.University

interface UniversityRepository {
    suspend fun getCachedUniversities(country: String): List<University>

    suspend fun fetchAndSaveUniversities(country: String): List<University>
}
