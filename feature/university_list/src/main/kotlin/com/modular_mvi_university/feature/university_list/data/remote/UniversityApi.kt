package com.modular_mvi_university.feature.university_list.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface UniversityApi {
    @GET("search")
    suspend fun fetchUniversities(
        @Query("country") country: String,
    ): List<UniversityDto>
}
