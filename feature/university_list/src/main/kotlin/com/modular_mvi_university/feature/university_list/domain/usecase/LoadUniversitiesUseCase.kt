package com.modular_mvi_university.feature.university_list.domain.usecase

import com.modular_mvi_university.feature.university_list.domain.repository.UniversityRepository
import javax.inject.Inject

class LoadUniversitiesUseCase @Inject constructor(
    private val repository: UniversityRepository,
) {
    suspend operator fun invoke(country: String): LoadUniversitiesResult {
        return runCatching {
            repository.fetchAndSaveUniversities(country)
        }.fold(
            onSuccess = { universities ->
                LoadUniversitiesResult.Success(universities)
            },
            onFailure = {
                val cachedUniversities = repository.getCachedUniversities(country)
                if (cachedUniversities.isNotEmpty()) {
                    LoadUniversitiesResult.CachedFallback(cachedUniversities)
                } else {
                    LoadUniversitiesResult.Error
                }
            },
        )
    }
}
