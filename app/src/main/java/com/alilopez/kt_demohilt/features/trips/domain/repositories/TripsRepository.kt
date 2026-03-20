package com.alilopez.kt_demohilt.features.trips.domain.repositories

import com.alilopez.kt_demohilt.features.trips.domain.entities.Trip

interface TripsRepository {
    suspend fun getAvailableTrips(): List<Trip>
}