package com.modular_mvi_university.feature.university_list.domain.usecase

import com.modular_mvi_university.core.model.University

sealed interface LoadUniversitiesResult {
    data class Success(
        val universities: List<University>,
    ) : LoadUniversitiesResult

    data class CachedFallback(
        val universities: List<University>,
    ) : LoadUniversitiesResult

    data object Error : LoadUniversitiesResult
}
