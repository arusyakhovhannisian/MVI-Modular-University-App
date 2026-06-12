package com.modular_mvi_university.feature.university_list.data.repository

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_list.data.local.UniversityDatabase
import com.modular_mvi_university.feature.university_list.data.local.UniversityEntity
import com.modular_mvi_university.feature.university_list.data.remote.UniversityApi
import com.modular_mvi_university.feature.university_list.data.remote.UniversityDto
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class UniversityRepositoryImplTest {

    private lateinit var database: UniversityDatabase
    private lateinit var api: FakeUniversityApi
    private lateinit var repository: UniversityRepositoryImpl

    @Before
    fun setUp() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            UniversityDatabase::class.java,
        ).allowMainThreadQueries().build()
        api = FakeUniversityApi()
        repository = UniversityRepositoryImpl(
            api = api,
            database = database,
        )
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun `GIVEN cached universities WHEN getting cached universities THEN mapped values are returned`() = runTest {
        database.universityDao().insertAll(
            listOf(
                UniversityEntity(
                    name = "Abu Dhabi University",
                    country = "United Arab Emirates",
                    stateProvince = "Abu Dhabi",
                    alphaTwoCode = "AE",
                    website = "https://www.adu.ac.ae",
                ),
            ),
        )

        val result = repository.getCachedUniversities("United Arab Emirates")

        assertEquals(
            listOf(
                University(
                    name = "Abu Dhabi University",
                    country = "United Arab Emirates",
                    stateProvince = "Abu Dhabi",
                    alphaTwoCode = "AE",
                    website = "https://www.adu.ac.ae",
                ),
            ),
            result,
        )
    }

    @Test
    fun `GIVEN remote universities WHEN fetching and saving THEN same-country cache is replaced and mapped data is returned`() = runTest {
        database.universityDao().insertAll(
            listOf(
                UniversityEntity(
                    name = "Stale University",
                    country = "United Arab Emirates",
                    stateProvince = null,
                    alphaTwoCode = "AE",
                    website = "https://stale.example",
                ),
                UniversityEntity(
                    name = "Yerevan State University",
                    country = "Armenia",
                    stateProvince = "Yerevan",
                    alphaTwoCode = "AM",
                    website = "https://ysu.am",
                ),
            ),
        )
        api.result = Result.success(
            listOf(
                UniversityDto(
                    alphaTwoCode = "AE",
                    country = "United Arab Emirates",
                    domains = listOf("uaeu.ac.ae"),
                    name = "United Arab Emirates University",
                    stateProvince = "Abu Dhabi",
                    webPages = listOf("https://www.uaeu.ac.ae"),
                ),
            ),
        )

        val result = repository.fetchAndSaveUniversities("United Arab Emirates")

        assertEquals(
            listOf(
                University(
                    name = "United Arab Emirates University",
                    country = "United Arab Emirates",
                    stateProvince = "Abu Dhabi",
                    alphaTwoCode = "AE",
                    website = "https://www.uaeu.ac.ae",
                ),
            ),
            result,
        )
        assertEquals(
            listOf(
                UniversityEntity(
                    name = "United Arab Emirates University",
                    country = "United Arab Emirates",
                    stateProvince = "Abu Dhabi",
                    alphaTwoCode = "AE",
                    website = "https://www.uaeu.ac.ae",
                ),
            ),
            database.universityDao().getByCountry("United Arab Emirates"),
        )
        assertEquals(
            listOf(
                UniversityEntity(
                    name = "Yerevan State University",
                    country = "Armenia",
                    stateProvince = "Yerevan",
                    alphaTwoCode = "AM",
                    website = "https://ysu.am",
                ),
            ),
            database.universityDao().getByCountry("Armenia"),
        )
    }

    private class FakeUniversityApi : UniversityApi {
        var result: Result<List<UniversityDto>> = Result.success(emptyList())

        override suspend fun fetchUniversities(country: String): List<UniversityDto> {
            return result.getOrThrow()
        }
    }
}
