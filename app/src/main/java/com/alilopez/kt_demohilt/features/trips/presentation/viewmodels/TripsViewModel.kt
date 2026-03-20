package com.alilopez.kt_demohilt.features.trips.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alilopez.kt_demohilt.features.trips.domain.usecases.GetAvailableTripsUseCase
import com.alilopez.kt_demohilt.features.trips.presentation.screens.TripsUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TripsViewModel @Inject constructor(
    private val getAvailableTripsUseCase: GetAvailableTripsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TripsUIState())
    val uiState = _uiState.asStateFlow()

    init {
        loadAvailableTrips()
    }

    fun loadAvailableTrips() {
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val result = getAvailableTripsUseCase()
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { trips ->
                        currentState.copy(
                            isLoading = false,
                            trips = trips,
                            error = null
                        )
                    },
                    onFailure = { error ->
                        currentState.copy(
                            isLoading = false,
                            error = "Error al cargar viajes: ${error.message}",
                            trips = emptyList()
                        )
                    }
                )
            }
        }
    }
}