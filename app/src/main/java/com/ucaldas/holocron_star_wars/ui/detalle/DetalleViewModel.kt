package com.ucaldas.holocron_star_wars.ui.detalle

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ucaldas.holocron_star_wars.HolocronApp
import com.ucaldas.holocron_star_wars.data.repository.StarWarsRepository
import com.ucaldas.holocron_star_wars.ui.components.aMensajeUsuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetalleViewModel(private val repository: StarWarsRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<DetalleUiState>(DetalleUiState.Loading)
    val uiState: StateFlow<DetalleUiState> = _uiState.asStateFlow()

    private var idActual: Int? = null
    private var cargando = false

    fun cargar(id: Int) {
        if (idActual == id && (_uiState.value is DetalleUiState.Success || cargando)) return
        ejecutarCarga(id)
    }

    fun reintentar() {
        idActual?.let { ejecutarCarga(it) }
    }

    private fun ejecutarCarga(id: Int) {
        viewModelScope.launch {
            idActual = id
            cargando = true
            _uiState.value = DetalleUiState.Loading
            _uiState.value = repository.obtenerDetalle(id).fold(
                onSuccess = { DetalleUiState.Success(it) },
                onFailure = { DetalleUiState.Error(it.aMensajeUsuario()) }
            )
            cargando = false
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as HolocronApp
                DetalleViewModel(app.container.repository)
            }
        }
    }
}