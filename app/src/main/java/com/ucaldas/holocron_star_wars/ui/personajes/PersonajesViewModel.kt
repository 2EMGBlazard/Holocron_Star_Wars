package com.ucaldas.holocron_star_wars.ui.personajes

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

class PersonajesViewModel(private val repository: StarWarsRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<PersonajesUiState>(PersonajesUiState.Loading)
    val uiState: StateFlow<PersonajesUiState> = _uiState.asStateFlow()

    private var paginaActual = 1
    private var ultimaConsulta = ""

    init {
        cargarPrimeraPagina()
    }

    private fun cargarPrimeraPagina() {
        viewModelScope.launch {
            _uiState.value = PersonajesUiState.Loading
            paginaActual = 1
            ultimaConsulta = ""
            _uiState.value = repository.obtenerPersonajes(paginaActual).fold(
                onSuccess = { PersonajesUiState.Success(it.personajes, it.hayMas) },
                onFailure = { PersonajesUiState.Error(it.aMensajeUsuario()) }
            )
        }
    }

    fun cargarMas() {
        val estadoActual = _uiState.value as? PersonajesUiState.Success ?: return
        if (!estadoActual.hayMas || estadoActual.cargandoMas) return

        viewModelScope.launch {
            _uiState.value = estadoActual.copy(cargandoMas = true, errorPaginacion = null)
            val siguientePagina = paginaActual + 1

            repository.obtenerPersonajes(siguientePagina).fold(
                onSuccess = { nuevaPagina ->
                    paginaActual = siguientePagina
                    _uiState.value = PersonajesUiState.Success(
                        personajes = estadoActual.personajes + nuevaPagina.personajes,
                        hayMas = nuevaPagina.hayMas
                    )
                },
                onFailure = { error ->
                    _uiState.value = estadoActual.copy(
                        cargandoMas = false,
                        errorPaginacion = error.aMensajeUsuario()
                    )
                }
            )
        }
    }

    fun buscar(texto: String) {
        val consultaLimpia = texto.trim()
        if (consultaLimpia.isBlank()) {
            cargarPrimeraPagina()
            return
        }

        viewModelScope.launch {
            ultimaConsulta = consultaLimpia
            _uiState.value = PersonajesUiState.Loading
            _uiState.value = repository.buscarPersonajes(consultaLimpia).fold(
                onSuccess = { lista ->
                    if (lista.isEmpty()) {
                        PersonajesUiState.Empty(consultaLimpia)
                    } else {
                        PersonajesUiState.Success(personajes = lista, hayMas = false)
                    }
                },
                onFailure = { PersonajesUiState.Error(it.aMensajeUsuario()) }
            )
        }
    }

    fun reintentar() {
        if (ultimaConsulta.isBlank()) {
            cargarPrimeraPagina()
        } else {
            buscar(ultimaConsulta)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as HolocronApp
                PersonajesViewModel(app.container.repository)
            }
        }
    }
}