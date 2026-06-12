package com.modular_mvi_university.feature.university_detail.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_detail.contract.IUniversityDetailIntentFactory.Companion.EXTRA_UNIVERSITY_DETAIL_DATA
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class UniversityDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val _state = MutableStateFlow(
        UniversityDetailViewState(
            university = requireNotNull(savedStateHandle.get<University>(EXTRA_UNIVERSITY_DETAIL_DATA)) {
                "University is required"
            },
        ),
    )
    val state: StateFlow<UniversityDetailViewState> = _state.asStateFlow()

    private val _events = MutableSharedFlow<UniversityDetailEvent>(extraBufferCapacity = 1)
    val events: SharedFlow<UniversityDetailEvent> = _events.asSharedFlow()

    fun handleIntent(intent: UniversityDetailIntent) {
        when (intent) {
            UniversityDetailIntent.Initialize -> Unit
            UniversityDetailIntent.RefreshClicked -> _events.tryEmit(UniversityDetailEvent.RequestRefresh)
        }
    }
}
