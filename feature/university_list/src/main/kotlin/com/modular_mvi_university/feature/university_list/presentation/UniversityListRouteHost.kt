package com.modular_mvi_university.feature.university_list.presentation

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.modular_mvi_university.core.model.University

@Composable
fun UniversityListRouteHost(
    viewModel: UniversityListViewModel,
    onUniversitySelected: (University) -> Unit,
) {
    val state = viewModel.state.collectAsStateWithLifecycle().value

    UniversityListScreen(
        state = state,
        onIntent = viewModel::handleIntent,
        onUniversitySelected = onUniversitySelected,
    )
}
