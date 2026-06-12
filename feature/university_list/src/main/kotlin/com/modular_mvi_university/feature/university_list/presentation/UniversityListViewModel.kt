package com.modular_mvi_university.feature.university_list.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.modular_mvi_university.feature.university_list.domain.usecase.LoadUniversitiesResult
import com.modular_mvi_university.feature.university_list.domain.usecase.LoadUniversitiesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class UniversityListViewModel @Inject constructor(
    private val loadUniversities: LoadUniversitiesUseCase,
) : ViewModel() {

    private val country = "United Arab Emirates"

    private val _state = MutableStateFlow(
        UniversityListViewState(
            country = country,
        ),
    )
    val state: StateFlow<UniversityListViewState> = _state.asStateFlow()

    init {
        handleIntent(UniversityListIntent.Load)
    }

    fun handleIntent(intent: UniversityListIntent) {
        when (intent) {
            UniversityListIntent.Load -> getUniversities()
            UniversityListIntent.Retry -> getUniversities()
        }
    }

    private fun getUniversities() {
        if (_state.value.isLoading) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            when (val result = loadUniversities(country)) {
                is LoadUniversitiesResult.Success -> {
                    _state.update {
                        it.copy(
                            universities = result.universities,
                            errorMessage = null,
                        )
                    }
                }

                is LoadUniversitiesResult.CachedFallback -> {
                    _state.update {
                        it.copy(
                            universities = result.universities,
                            errorMessage = null,
                        )
                    }
                }

                LoadUniversitiesResult.Error -> {
                    _state.update {
                        it.copy(
                            universities = emptyList(),
                            errorMessage = "Unable to fetch universities and no cached data is available.",
                        )
                    }
                }
            }
            _state.update { it.copy(isLoading = false) }
        }
    }
}
