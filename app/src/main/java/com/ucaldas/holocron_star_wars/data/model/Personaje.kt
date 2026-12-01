package com.ucaldas.holocron_star_wars.data.model

data class Personaje(
    val id: Int,
    val nombre: String,
    val genero: String
)

data class PaginaPersonajes(
    val personajes: List<Personaje>,
    val hayMas: Boolean
)