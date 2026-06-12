package com.modular_mvi_university.feature.university_detail.presentation

sealed interface UniversityDetailIntent {
    data object Initialize : UniversityDetailIntent
    data object RefreshClicked : UniversityDetailIntent
}
