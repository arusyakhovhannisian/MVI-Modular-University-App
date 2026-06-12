package com.modular_mvi_university.core.android

import android.content.Intent
import android.os.Build
import java.io.Serializable

inline fun <reified S : Serializable> Intent.getSerializableExtraOrNull(key: String): S? {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        getSerializableExtra(key, S::class.java)
    } else {
        @Suppress("DEPRECATION")
        getSerializableExtra(key) as? S
    }
}
