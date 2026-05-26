package com.example.searchmealjetpack20_05_2026.di

import com.example.searchmealjetpack20_05_2026.data.datasource.SearchMealDataSource
import com.example.searchmealjetpack20_05_2026.data.datasourceImpl.SearchMealDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {

    @Binds
    abstract fun bindDataSourceModule(impl: SearchMealDataSourceImpl): SearchMealDataSource
}