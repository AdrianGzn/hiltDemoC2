package com.alilopez.kt_demohilt.features.trips.data.datasources.remote.mapper

import com.alilopez.kt_demohilt.features.trips.data.datasources.remote.models.TripDto
import com.alilopez.kt_demohilt.features.trips.domain.entities.Trip

fun TripDto.toDomain(): Trip {
    return Trip(
        id = this.id,
        pickupLocation = this.pickupLocation,
        pickupLatitude = this.pickupLatitude,
        pickupLongitude = this.pickupLongitude,
        dropoffLocation = this.dropoffLocation,
        dropoffLatitude = this.dropoffLatitude,
        dropoffLongitude = this.dropoffLongitude,
        status = this.status,
        fare = this.fare,
        distanceKm = this.distanceKm,
        durationMinutes = this.durationMinutes,
        notes = this.notes,
        requestedAt = this.requestedAt,
        passengerId = this.passengerId,
        driverId = this.driverId,
        vehicleId = this.vehicleId
    )
}