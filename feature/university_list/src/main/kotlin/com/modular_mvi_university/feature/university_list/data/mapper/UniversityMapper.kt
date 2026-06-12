package com.modular_mvi_university.feature.university_list.data.mapper

import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_list.data.local.UniversityEntity
import com.modular_mvi_university.feature.university_list.data.remote.UniversityDto

fun UniversityDto.toEntity(requestedCountry: String): UniversityEntity {
    return UniversityEntity(
        name = name,
        country = country.ifBlank { requestedCountry },
        stateProvince = stateProvince,
        alphaTwoCode = alphaTwoCode,
        website = webPages.firstOrNull(),
    )
}

fun UniversityEntity.toDomain(): University {
    return University(
        name = name,
        country = country,
        stateProvince = stateProvince,
        alphaTwoCode = alphaTwoCode,
        website = website,
    )
}
