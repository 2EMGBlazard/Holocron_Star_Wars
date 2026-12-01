package com.ucaldas.holocron_star_wars.ui.detalle

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ucaldas.holocron_star_wars.data.model.DetallePersonaje
import com.ucaldas.holocron_star_wars.ui.components.ErrorView
import com.ucaldas.holocron_star_wars.ui.components.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(
    id: Int,
    onVolver: () -> Unit,
    viewModel: DetalleViewModel = viewModel(factory = DetalleViewModel.Factory)
) {
    LaunchedEffect(id) {
        viewModel.cargar(id)
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expediente del Personaje") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        when (val estado = uiState) {
            is DetalleUiState.Loading -> LoadingView(Modifier.padding(innerPadding))

            is DetalleUiState.Error -> ErrorView(
                mensaje = estado.mensaje,
                onReintentar = { viewModel.reintentar() },
                modifier = Modifier.padding(innerPadding)
            )

            is DetalleUiState.Success -> DetalleContenido(
                detalle = estado.detalle,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
private fun DetalleContenido(
    detalle: DetallePersonaje,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = detalle.nombre,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DatoFila("Altura", detalle.alturaCm?.let { "$it cm" } ?: "Desconocido")
                DatoFila("Masa", detalle.masaKg?.let { "$it kg" } ?: "Desconocido")
                DatoFila("Año de nacimiento", detalle.anioNacimiento)
                DatoFila("Género", detalle.genero)
                DatoFila("Planeta natal", detalle.planetaNatal)
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Películas en las que aparece",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                HorizontalDivider()
                if (detalle.peliculas.isEmpty()) {
                    Text("Sin apariciones registradas.")
                } else {
                    detalle.peliculas.forEach { titulo ->
                        Text("• $titulo", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun DatoFila(etiqueta: String, valor: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = valor,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}