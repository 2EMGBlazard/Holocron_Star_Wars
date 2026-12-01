package com.ucaldas.holocron_star_wars.ui.detalle

import com.ucaldas.holocron_star_wars.data.model.DetallePersonaje

sealed interface DetalleUiState {
    data object Loading : DetalleUiState
    data class Success(val detalle: DetallePersonaje) : DetalleUiState
    data class Error(val mensaje: String) : DetalleUiState
}