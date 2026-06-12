package com.modular_mvi_university.feature.university_list.di

import android.content.Context
import androidx.room.Room
import com.modular_mvi_university.feature.university_list.data.local.UniversityDao
import com.modular_mvi_university.feature.university_list.data.local.UniversityDatabase
import com.modular_mvi_university.feature.university_list.data.remote.UniversityApi
import com.modular_mvi_university.feature.university_list.data.repository.UniversityRepositoryImpl
import com.modular_mvi_university.feature.university_list.domain.repository.UniversityRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
abstract class UniversityListRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindUniversityRepository(
        implementation: UniversityRepositoryImpl,
    ): UniversityRepository
}

@Module
@InstallIn(SingletonComponent::class)
object UniversityListDataModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://universities.hipolabs.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideUniversityApi(retrofit: Retrofit): UniversityApi {
        return retrofit.create(UniversityApi::class.java)
    }

    @Provides
    @Singleton
    fun provideUniversityDatabase(
        @ApplicationContext context: Context,
    ): UniversityDatabase {
        return Room.databaseBuilder(
            context,
            UniversityDatabase::class.java,
            "university_database",
        ).build()
    }

    @Provides
    fun provideUniversityDao(database: UniversityDatabase): UniversityDao {
        return database.universityDao()
    }
}
