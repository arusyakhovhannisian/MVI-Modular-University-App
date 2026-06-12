package com.modular_mvi_university.feature.university_list.presentation

import com.modular_mvi_university.core.model.University

data class UniversityListViewState(
    val isLoading: Boolean = false,
    val universities: List<University> = emptyList(),
    val country: String,
    val errorMessage: String? = null,
)
