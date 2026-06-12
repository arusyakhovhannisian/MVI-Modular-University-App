package com.modular_mvi_university.feature.university_detail.contract

import android.content.Context
import android.content.Intent
import com.modular_mvi_university.core.model.University

interface IUniversityDetailIntentFactory {
    fun create(context: Context, university: University): Intent

    companion object {

        const val EXTRA_UNIVERSITY_DETAIL_DATA: String = "EXTRA_UNIVERSITY_DETAIL_DATA"
        const val EXTRA_UNIVERSITY_LIST_REFRESH_REQUESTED: String = "EXTRA_UNIVERSITY_LIST_REFRESH_REQUESTED"
    }
}
