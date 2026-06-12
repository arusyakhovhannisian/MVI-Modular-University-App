package com.modular_mvi_university.feature.university_detail.presentation

sealed interface UniversityDetailEvent {
    data object RequestRefresh : UniversityDetailEvent
}
