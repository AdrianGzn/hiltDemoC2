package com.alilopez.kt_demohilt.features.trips.data.datasources.remote.models

import com.google.gson.annotations.SerializedName

data class TripDto(
    val id: Int,
    @SerializedName("pickup_location")
    val pickupLocation: String,
    @SerializedName("pickup_latitude")
    val pickupLatitude: Double,
    @SerializedName("pickup_longitude")
    val pickupLongitude: Double,
    @SerializedName("dropoff_location")
    val dropoffLocation: String,
    @SerializedName("dropoff_latitude")
    val dropoffLatitude: Double,
    @SerializedName("dropoff_longitude")
    val dropoffLongitude: Double,
    val status: String,
    val fare: Double?,
    @SerializedName("distance_km")
    val distanceKm: Double?,
    @SerializedName("duration_minutes")
    val durationMinutes: Int?,
    val notes: String?,
    @SerializedName("requested_at")
    val requestedAt: String,
    @SerializedName("passenger_id")
    val passengerId: Int,
    @SerializedName("driver_id")
    val driverId: Int?,
    @SerializedName("vehicle_id")
    val vehicleId: Int?
)