package com.example.searchmealjetpack20_05_2026.di


import com.example.searchmealjetpack20_05_2026.data.repositoryImpl.SearchMealRepositoryImpl
import com.example.searchmealjetpack20_05_2026.domain.repository.SearchMealRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindRepositoryModule(impl: SearchMealRepositoryImpl): SearchMealRepository
}