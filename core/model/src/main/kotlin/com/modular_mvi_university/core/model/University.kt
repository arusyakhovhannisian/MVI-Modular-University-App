package com.modular_mvi_university.core.model

import java.io.Serializable

data class University(
    val name: String,
    val country: String,
    val stateProvince: String?,
    val alphaTwoCode: String,
    val website: String?,
) : Serializable
