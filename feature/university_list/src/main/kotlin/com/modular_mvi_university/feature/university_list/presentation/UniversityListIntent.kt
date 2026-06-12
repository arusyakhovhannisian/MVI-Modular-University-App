package com.modular_mvi_university.feature.university_list.presentation

sealed interface UniversityListIntent {
    data object Load : UniversityListIntent
    data object Retry : UniversityListIntent
}
