package com.modular_mvi_university.feature.university_list.contract

import android.content.Context
import android.content.Intent
import com.modular_mvi_university.feature.university_list.presentation.UniversityListActivity

class UniversityListIntentFactory : IUniversityListIntentFactory {
    override fun create(context: Context): Intent {
        return Intent(context, UniversityListActivity::class.java)
    }
}
