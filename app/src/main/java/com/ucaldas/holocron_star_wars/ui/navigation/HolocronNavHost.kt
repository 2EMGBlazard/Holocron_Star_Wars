package com.ucaldas.holocron_star_wars.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ucaldas.holocron_star_wars.ui.detalle.DetalleScreen
import com.ucaldas.holocron_star_wars.ui.home.HomeScreen
import com.ucaldas.holocron_star_wars.ui.peliculas.PeliculasScreen
import com.ucaldas.holocron_star_wars.ui.personajes.PersonajesScreen

@Composable
fun HolocronNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                onIrAPersonajes = { navController.navigate("personajes") },
                onIrAPeliculas = { navController.navigate("peliculas") }
            )
        }

        composable("personajes") {
            PersonajesScreen(
                onPersonajeClick = { id -> navController.navigate("detalle/$id") },
                onVolver = { navController.popBackStack() }
            )
        }

        composable(
            route = "detalle/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            DetalleScreen(
                id = id,
                onVolver = { navController.popBackStack() }
            )
        }

        composable("peliculas") {
            PeliculasScreen(
                onVolver = { navController.popBackStack() }
            )
        }
    }
}