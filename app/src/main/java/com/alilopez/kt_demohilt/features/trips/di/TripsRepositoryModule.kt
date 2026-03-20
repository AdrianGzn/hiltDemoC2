package com.alilopez.kt_demohilt.features.trips.di

import com.alilopez.kt_demohilt.features.trips.data.repositories.TripsRepositoryImpl
import com.alilopez.kt_demohilt.features.trips.domain.repositories.TripsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class TripsRepositoryModule {
    @Binds
    abstract fun bindTripsRepository(
        tripsRepositoryImpl: TripsRepositoryImpl
    ): TripsRepository
}