package com.modular_mvi_university.feature.university_list.contract

import android.content.Context
import android.content.Intent

interface IUniversityListIntentFactory {
    fun create(context: Context): Intent
}
