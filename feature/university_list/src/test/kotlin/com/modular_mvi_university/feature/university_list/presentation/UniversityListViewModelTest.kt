package com.modular_mvi_university.feature.university_list.presentation

import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_list.domain.usecase.LoadUniversitiesResult
import com.modular_mvi_university.feature.university_list.domain.usecase.LoadUniversitiesUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UniversityListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `GIVEN successful load WHEN view model is initialized THEN universities are loaded into state`() = runTest {
        val universities = listOf(university(name = "Khalifa University"))
        val loadUniversities = mockk<LoadUniversitiesUseCase>()
        coEvery { loadUniversities(any()) } returns LoadUniversitiesResult.Success(universities)

        val viewModel = UniversityListViewModel(loadUniversities)
        advanceUntilIdle()

        assertEquals(
            UniversityListViewState(
                isLoading = false,
                universities = universities,
                country = "United Arab Emirates",
                errorMessage = null,
            ),
            viewModel.state.value,
        )
    }

    @Test
    fun `GIVEN error then cached fallback WHEN retry is handled THEN state is updated with fallback data`() = runTest {
        val universities = listOf(university(name = "Cached University"))
        val loadUniversities = mockk<LoadUniversitiesUseCase>()
        coEvery { loadUniversities(any()) } returnsMany listOf(
            LoadUniversitiesResult.Error,
            LoadUniversitiesResult.CachedFallback(universities),
        )

        val viewModel = UniversityListViewModel(loadUniversities)
        advanceUntilIdle()

        assertEquals(
            "Unable to fetch universities and no cached data is available.",
            viewModel.state.value.errorMessage,
        )

        viewModel.handleIntent(UniversityListIntent.Retry)
        advanceUntilIdle()

        assertEquals(universities, viewModel.state.value.universities)
        assertNull(viewModel.state.value.errorMessage)
        assertFalse(viewModel.state.value.isLoading)
    }

    @Test
    fun `GIVEN load is already in progress WHEN retry is handled THEN no second load is started`() = runTest {
        val pendingResult = CompletableDeferred<LoadUniversitiesResult>()
        val loadUniversities = mockk<LoadUniversitiesUseCase>()
        coEvery { loadUniversities(any()) } coAnswers { pendingResult.await() }

        val viewModel = UniversityListViewModel(loadUniversities)
        runCurrent()

        viewModel.handleIntent(UniversityListIntent.Retry)
        pendingResult.complete(LoadUniversitiesResult.Success(emptyList()))
        advanceUntilIdle()

        coVerify(exactly = 1) { loadUniversities("United Arab Emirates") }
    }

    private fun university(name: String): University {
        return University(
            name = name,
            country = "United Arab Emirates",
            stateProvince = "Abu Dhabi",
            alphaTwoCode = "AE",
            website = "https://example.edu",
        )
    }
}
