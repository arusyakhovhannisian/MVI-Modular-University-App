package com.modular_mvi_university.feature.university_detail.presentation

import androidx.lifecycle.SavedStateHandle
import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_detail.contract.IUniversityDetailIntentFactory.Companion.EXTRA_UNIVERSITY_DETAIL_DATA
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UniversityDetailViewModelTest {

    @Test
    fun `GIVEN university in saved state handle WHEN view model is created THEN initial state contains that university`() {
        val university = university()
        val viewModel = UniversityDetailViewModel(
            savedStateHandle = SavedStateHandle(
                mapOf(EXTRA_UNIVERSITY_DETAIL_DATA to university),
            ),
        )

        assertEquals(university, viewModel.state.value.university)
    }

    @Test
    fun `WHEN refresh click is handled THEN request refresh event is emitted`() = runTest {
        val viewModel = UniversityDetailViewModel(
            savedStateHandle = SavedStateHandle(
                mapOf(EXTRA_UNIVERSITY_DETAIL_DATA to university()),
            ),
        )
        val events = mutableListOf<UniversityDetailEvent>()
        val collectionJob = backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.events.collect(events::add)
        }

        viewModel.handleIntent(UniversityDetailIntent.RefreshClicked)

        assertEquals(listOf(UniversityDetailEvent.RequestRefresh), events)
        collectionJob.cancel()
    }

    private fun university(): University {
        return University(
            name = "United Arab Emirates University",
            country = "United Arab Emirates",
            stateProvince = "Abu Dhabi",
            alphaTwoCode = "AE",
            website = "https://www.uaeu.ac.ae",
        )
    }
}
