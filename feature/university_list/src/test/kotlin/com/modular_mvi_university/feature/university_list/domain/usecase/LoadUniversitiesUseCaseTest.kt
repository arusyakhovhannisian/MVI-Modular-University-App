package com.modular_mvi_university.feature.university_list.domain.usecase

import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_list.domain.repository.UniversityRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoadUniversitiesUseCaseTest {

    @Test
    fun `GIVEN remote fetch succeeds WHEN loading universities THEN success is returned`() = runTest {
        val universities = listOf(university(name = "Khalifa University"))
        val repository = FakeUniversityRepository(
            fetchResult = Result.success(universities),
        )

        val result = LoadUniversitiesUseCase(repository)("United Arab Emirates")

        assertEquals(LoadUniversitiesResult.Success(universities), result)
    }

    @Test
    fun `GIVEN remote fetch fails and cache exists WHEN loading universities THEN cached fallback is returned`() = runTest {
        val cachedUniversities = listOf(university(name = "Cached University"))
        val repository = FakeUniversityRepository(
            fetchResult = Result.failure(IllegalStateException("network")),
            cachedUniversities = cachedUniversities,
        )

        val result = LoadUniversitiesUseCase(repository)("United Arab Emirates")

        assertEquals(LoadUniversitiesResult.CachedFallback(cachedUniversities), result)
    }

    @Test
    fun `GIVEN remote fetch fails and cache is empty WHEN loading universities THEN error is returned`() = runTest {
        val repository = FakeUniversityRepository(
            fetchResult = Result.failure(IllegalStateException("network")),
            cachedUniversities = emptyList(),
        )

        val result = LoadUniversitiesUseCase(repository)("United Arab Emirates")

        assertEquals(LoadUniversitiesResult.Error, result)
    }

    private class FakeUniversityRepository(
        private val fetchResult: Result<List<University>>,
        private val cachedUniversities: List<University> = emptyList(),
    ) : UniversityRepository {

        override suspend fun getCachedUniversities(country: String): List<University> {
            return cachedUniversities
        }

        override suspend fun fetchAndSaveUniversities(country: String): List<University> {
            return fetchResult.getOrThrow()
        }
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
