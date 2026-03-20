package com.alilopez.kt_demohilt.features.trips.domain.usecases

import com.alilopez.kt_demohilt.features.trips.domain.entities.Trip
import com.alilopez.kt_demohilt.features.trips.domain.repositories.TripsRepository
import javax.inject.Inject

class GetAvailableTripsUseCase @Inject constructor(
    private val repository: TripsRepository
) {
    suspend operator fun invoke(): Result<List<Trip>> {
        return try {
            val trips = repository.getAvailableTrips()
            if (trips.isEmpty()) {
                Result.failure(Exception("No hay viajes disponibles"))
            } else {
                Result.success(trips)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}