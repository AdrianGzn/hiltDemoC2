package com.alilopez.kt_demohilt.features.trips.presentation.screens

import com.alilopez.kt_demohilt.features.trips.domain.entities.Trip

data class TripsUIState(
    val isLoading: Boolean = false,
    val trips: List<Trip> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)