package com.modular_mvi_university.feature.university_detail.presentation

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.ViewModelProvider
import com.modular_mvi_university.feature.university_detail.R
import com.modular_mvi_university.feature.university_detail.contract.IUniversityDetailIntentFactory.Companion.EXTRA_UNIVERSITY_LIST_REFRESH_REQUESTED
import com.modular_mvi_university.feature.university_detail.databinding.ActivityUniversityDetailBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class UniversityDetailActivity : AppCompatActivity() {
    private val viewModel: UniversityDetailViewModel by lazy {
        ViewModelProvider(this)[UniversityDetailViewModel::class.java]
    }

    private lateinit var binding: ActivityUniversityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUniversityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        applyInsets()

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        binding.refreshButton.setOnClickListener {
            viewModel.handleIntent(UniversityDetailIntent.RefreshClicked)
        }

        observeState()
        observeEvents()
        viewModel.handleIntent(UniversityDetailIntent.Initialize)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            true
        } else {
            super.onOptionsItemSelected(item)
        }
    }

    private fun observeState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect(::render)
            }
        }
    }

    private fun observeEvents() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { event ->
                    when (event) {
                        UniversityDetailEvent.RequestRefresh -> {
                            setResult(
                                Activity.RESULT_OK,
                                Intent().putExtra(EXTRA_UNIVERSITY_LIST_REFRESH_REQUESTED, true),
                            )
                            finish()
                        }
                    }
                }
            }
        }
    }

    private fun render(state: UniversityDetailViewState) = with(binding) {
        val university = state.university
        toolbar.title = getString(R.string.university_detail_title)
        nameValueTextView.text = university.name
        countryValueTextView.text = university.country
        stateProvinceValueTextView.text =
            university.stateProvince ?: getString(R.string.university_detail_unknown_state)
        alphaCodeValueTextView.text = university.alphaTwoCode
        websiteValueTextView.text =
            university.website ?: getString(R.string.university_detail_no_website)
    }

    private fun applyInsets() = with(binding) {
        val toolbarTopPadding = toolbar.paddingTop
        val scrollBottomPadding = detailScrollView.paddingBottom
        val refreshBottomMargin =
            (refreshButton.layoutParams as? android.view.ViewGroup.MarginLayoutParams)?.bottomMargin ?: 0

        ViewCompat.setOnApplyWindowInsetsListener(rootLayout) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            toolbar.updatePadding(top = toolbarTopPadding + systemBars.top)
            detailScrollView.updatePadding(bottom = scrollBottomPadding + systemBars.bottom)
            (refreshButton.layoutParams as? android.view.ViewGroup.MarginLayoutParams)?.let { params ->
                params.bottomMargin = refreshBottomMargin + systemBars.bottom
                refreshButton.layoutParams = params
            }
            insets
        }
    }
}
