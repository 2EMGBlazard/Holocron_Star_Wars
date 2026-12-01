package com.ucaldas.holocron_star_wars.ui.peliculas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ucaldas.holocron_star_wars.data.model.Pelicula
import com.ucaldas.holocron_star_wars.ui.components.ErrorView
import com.ucaldas.holocron_star_wars.ui.components.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeliculasScreen(
    onVolver: () -> Unit,
    viewModel: PeliculasViewModel = viewModel(factory = PeliculasViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Películas de la Saga") },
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
            is PeliculasUiState.Loading -> LoadingView(Modifier.padding(innerPadding))

            is PeliculasUiState.Error -> ErrorView(
                mensaje = estado.mensaje,
                onReintentar = { viewModel.cargar() },
                modifier = Modifier.padding(innerPadding)
            )

            is PeliculasUiState.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = estado.peliculas,
                        key = { it.id }
                    ) { pelicula ->
                        PeliculaCard(pelicula)
                    }
                }
            }
        }
    }
}

@Composable
private fun PeliculaCard(pelicula: Pelicula) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Episodio ${pelicula.episodio}: ${pelicula.titulo}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Director: ${pelicula.director}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Estreno: ${pelicula.fechaEstreno}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}