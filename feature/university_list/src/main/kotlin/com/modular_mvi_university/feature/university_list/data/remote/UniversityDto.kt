package com.modular_mvi_university.feature.university_list.data.remote

import com.google.gson.annotations.SerializedName

data class UniversityDto(
    @SerializedName("alpha_two_code")
    val alphaTwoCode: String,
    val country: String,
    val domains: List<String>,
    val name: String,
    @SerializedName("state-province")
    val stateProvince: String?,
    @SerializedName("web_pages")
    val webPages: List<String>,
)
