package com.modular_mvi_university.feature.university_list.data.repository

import androidx.room.withTransaction
import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_list.data.local.UniversityDatabase
import com.modular_mvi_university.feature.university_list.data.mapper.toDomain
import com.modular_mvi_university.feature.university_list.data.mapper.toEntity
import com.modular_mvi_university.feature.university_list.data.remote.UniversityApi
import com.modular_mvi_university.feature.university_list.domain.repository.UniversityRepository
import javax.inject.Inject

class UniversityRepositoryImpl @Inject constructor(
    private val api: UniversityApi,
    private val database: UniversityDatabase,
) : UniversityRepository {

    override suspend fun getCachedUniversities(country: String): List<University> {
        return database.universityDao()
            .getByCountry(country)
            .map { it.toDomain() }
    }

    override suspend fun fetchAndSaveUniversities(country: String): List<University> {
        val remoteUniversities = api.fetchUniversities(country).map { dto ->
            dto.toEntity(requestedCountry = country)
        }

        database.withTransaction {
            database.universityDao().deleteByCountry(country)
            database.universityDao().insertAll(remoteUniversities)
        }

        return remoteUniversities.map { it.toDomain() }
    }
}
