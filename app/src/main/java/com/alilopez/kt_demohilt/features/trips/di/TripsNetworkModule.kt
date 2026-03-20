package com.alilopez.kt_demohilt.features.trips.di

import com.alilopez.kt_demohilt.core.di.AdriWebRetrofit
import com.alilopez.kt_demohilt.features.trips.data.datasources.remote.api.TripsApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TripsNetworkModule {
    @Provides
    @Singleton
    fun provideTripsApi(@AdriWebRetrofit retrofit: Retrofit): TripsApi {
        return retrofit.create(TripsApi::class.java)
    }
}