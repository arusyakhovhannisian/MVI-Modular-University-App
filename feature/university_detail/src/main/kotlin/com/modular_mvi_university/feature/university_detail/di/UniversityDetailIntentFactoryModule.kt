package com.modular_mvi_university.feature.university_detail.di

import com.modular_mvi_university.feature.university_detail.contract.UniversityDetailIntentFactory
import com.modular_mvi_university.feature.university_detail.contract.IUniversityDetailIntentFactory
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class UniversityDetailIntentFactoryModule {
    @Binds
    @Singleton
    abstract fun bindUniversityDetailIntentFactory(
        implementation: UniversityDetailIntentFactory,
    ): IUniversityDetailIntentFactory
}
