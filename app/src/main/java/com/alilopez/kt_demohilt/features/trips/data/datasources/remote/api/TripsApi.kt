package com.alilopez.kt_demohilt.features.trips.data.datasources.remote.api

import com.alilopez.kt_demohilt.features.trips.data.datasources.remote.models.TripDto
import retrofit2.http.GET
import retrofit2.http.Header

interface TripsApi {
    @GET("api/trips/available")
    suspend fun getAvailableTrips(
        @Header("Authorization") token: String
    ): List<TripDto>
}