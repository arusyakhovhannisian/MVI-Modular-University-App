package com.modular_mvi_university.feature.university_list.data.mapper

import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_list.data.local.UniversityEntity
import com.modular_mvi_university.feature.university_list.data.remote.UniversityDto
import org.junit.Assert.assertEquals
import org.junit.Test

class UniversityMapperTest {

    @Test
    fun `GIVEN blank dto country WHEN mapping to entity THEN requested country is used`() {
        val dto = UniversityDto(
            alphaTwoCode = "AE",
            country = "",
            domains = listOf("example.edu"),
            name = "University of Sharjah",
            stateProvince = "Sharjah",
            webPages = listOf("https://www.sharjah.ac.ae"),
        )

        val result = dto.toEntity(requestedCountry = "United Arab Emirates")

        assertEquals(
            UniversityEntity(
                name = "University of Sharjah",
                country = "United Arab Emirates",
                stateProvince = "Sharjah",
                alphaTwoCode = "AE",
                website = "https://www.sharjah.ac.ae",
            ),
            result,
        )
    }

    @Test
    fun `WHEN mapping entity to domain THEN all fields are copied directly`() {
        val entity = UniversityEntity(
            name = "United Arab Emirates University",
            country = "United Arab Emirates",
            stateProvince = "Abu Dhabi",
            alphaTwoCode = "AE",
            website = "https://www.uaeu.ac.ae",
        )

        val result = entity.toDomain()

        assertEquals(
            University(
                name = "United Arab Emirates University",
                country = "United Arab Emirates",
                stateProvince = "Abu Dhabi",
                alphaTwoCode = "AE",
                website = "https://www.uaeu.ac.ae",
            ),
            result,
        )
    }
}
