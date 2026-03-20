package com.alilopez.kt_demohilt.features.trips.domain.entities

data class Trip(
    val id: Int,
    val pickupLocation: String,
    val pickupLatitude: Double,
    val pickupLongitude: Double,
    val dropoffLocation: String,
    val dropoffLatitude: Double,
    val dropoffLongitude: Double,
    val status: String,
    val fare: Double?,
    val distanceKm: Double?,
    val durationMinutes: Int?,
    val notes: String?,
    val requestedAt: String,
    val passengerId: Int,
    val driverId: Int?,
    val vehicleId: Int?
)