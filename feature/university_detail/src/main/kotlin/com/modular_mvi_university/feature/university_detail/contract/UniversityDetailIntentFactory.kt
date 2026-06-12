package com.modular_mvi_university.feature.university_detail.contract

import android.content.Context
import android.content.Intent
import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_detail.contract.IUniversityDetailIntentFactory.Companion.EXTRA_UNIVERSITY_DETAIL_DATA
import com.modular_mvi_university.feature.university_detail.presentation.UniversityDetailActivity
import javax.inject.Inject

class UniversityDetailIntentFactory @Inject constructor() : IUniversityDetailIntentFactory {

    override fun create(context: Context, university: University): Intent =
        Intent(context, UniversityDetailActivity::class.java).apply {
            putExtra(
                EXTRA_UNIVERSITY_DETAIL_DATA,
                university,
            )
        }
}
