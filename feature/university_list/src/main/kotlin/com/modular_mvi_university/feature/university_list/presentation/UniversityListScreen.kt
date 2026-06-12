package com.modular_mvi_university.feature.university_list.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.modular_mvi_university.core.model.University
import com.modular_mvi_university.feature.university_list.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UniversityListScreen(
    state: UniversityListViewState,
    onIntent: (UniversityListIntent) -> Unit,
    onUniversitySelected: (University) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.university_list_screen_title)) },
            )
        },
    ) { paddingValues ->
        when {
            state.isLoading && state.universities.isEmpty() -> {
                LoadingState(paddingValues = paddingValues)
            }

            state.errorMessage != null && state.universities.isEmpty() -> {
                ErrorState(
                    paddingValues = paddingValues,
                    country = state.country,
                    message = state.errorMessage,
                    onRetry = { onIntent(UniversityListIntent.Retry) },
                )
            }

            state.universities.isEmpty() -> {
                EmptyState(
                    paddingValues = paddingValues,
                    country = state.country,
                )
            }

            else -> {
                UniversityContent(
                    paddingValues = paddingValues,
                    country = state.country,
                    universities = state.universities,
                    onUniversitySelected = onUniversitySelected,
                )
            }
        }
    }
}

@Composable
private fun LoadingState(
    paddingValues: PaddingValues,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun EmptyState(
    paddingValues: PaddingValues,
    country: String,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AssistChip(
                onClick = {},
                label = { Text(text = country) },
            )
            Text(
                text = stringResource(R.string.university_list_empty_title),
                style = MaterialTheme.typography.headlineSmall,
            )
            Text(
                text = stringResource(R.string.university_list_empty_body),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ErrorState(
    paddingValues: PaddingValues,
    country: String,
    message: String,
    onRetry: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AssistChip(
                onClick = {},
                label = { Text(text = country) },
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
            )
            Button(onClick = onRetry) {
                Text(text = stringResource(R.string.university_list_retry))
            }
        }
    }
}

@Composable
private fun UniversityContent(
    paddingValues: PaddingValues,
    country: String,
    universities: List<University>,
    onUniversitySelected: (University) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 20.dp,
            top = paddingValues.calculateTopPadding() + 16.dp,
            end = 20.dp,
            bottom = paddingValues.calculateBottomPadding() + 24.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Text(
                text = stringResource(R.string.university_list_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold,
            )
        }

        item {
            AssistChip(
                onClick = {},
                label = { Text(text = country) },
            )
        }

        items(
            items = universities,
            key = { university -> "${university.name}-${university.country}" },
        ) { university ->
            UniversityCard(
                university = university,
                onClick = { onUniversitySelected(university) },
            )
        }
    }
}

@Composable
private fun UniversityCard(
    university: University,
    onClick: () -> Unit,
) {
    Card {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = university.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = university.stateProvince
                    ?: stringResource(R.string.university_list_unknown_state),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            university.website?.let { website ->
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.university_list_website_label),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = website,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}
