package com.modular_mvi_university.feature.university_list.presentation

import android.app.Activity
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_detail.contract.IUniversityDetailIntentFactory
import com.modular_mvi_university.feature.university_detail.contract.IUniversityDetailIntentFactory.Companion.EXTRA_UNIVERSITY_LIST_REFRESH_REQUESTED
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class UniversityListActivity : ComponentActivity() {
    @Inject
    lateinit var detailIntentFactory: IUniversityDetailIntentFactory

    private val viewModel: UniversityListViewModel by viewModels()

    private val detailLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) { result ->
        if (
            result.resultCode == Activity.RESULT_OK &&
            result.data?.getBooleanExtra(EXTRA_UNIVERSITY_LIST_REFRESH_REQUESTED, false) == true
        ) {
            viewModel.handleIntent(UniversityListIntent.Retry)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    UniversityListRouteHost(
                        viewModel = viewModel,
                        onUniversitySelected = ::openUniversityDetail,
                    )
                }
            }
        }
    }

    private fun openUniversityDetail(university: University) {
        detailLauncher.launch(
            detailIntentFactory.create(
                context = this,
                university = university,
            ),
        )
    }
}
