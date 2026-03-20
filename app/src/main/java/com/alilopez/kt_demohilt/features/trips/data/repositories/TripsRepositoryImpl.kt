package com.alilopez.kt_demohilt.features.trips.data.repositories

import android.util.Log
import com.alilopez.kt_demohilt.core.constants.AuthConstants
import com.alilopez.kt_demohilt.features.trips.data.datasources.remote.api.TripsApi
import com.alilopez.kt_demohilt.features.trips.data.datasources.remote.mapper.toDomain
import com.alilopez.kt_demohilt.features.trips.domain.entities.Trip
import com.alilopez.kt_demohilt.features.trips.domain.repositories.TripsRepository
import javax.inject.Inject

class TripsRepositoryImpl @Inject constructor(
    private val api: TripsApi
) : TripsRepository {

    override suspend fun getAvailableTrips(): List<Trip> {
        val response = api.getAvailableTrips(AuthConstants.BEARER_TOKEN)
        Log.d("TripsApi", response.toString())
        return response.map { it.toDomain() }
    }
}