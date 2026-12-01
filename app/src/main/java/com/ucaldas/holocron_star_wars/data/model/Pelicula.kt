package com.ucaldas.holocron_star_wars.data.model

data class Pelicula(
    val id: Int,
    val episodio: Int,
    val titulo: String,
    val director: String,
    val fechaEstreno: String
)