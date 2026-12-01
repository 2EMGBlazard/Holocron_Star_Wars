package com.ucaldas.holocron_star_wars.data.mapper

import com.ucaldas.holocron_star_wars.data.model.DetallePersonaje
import com.ucaldas.holocron_star_wars.data.model.PaginaPersonajes
import com.ucaldas.holocron_star_wars.data.model.Pelicula
import com.ucaldas.holocron_star_wars.data.model.Personaje
import com.ucaldas.holocron_star_wars.data.remote.dto.PageDto
import com.ucaldas.holocron_star_wars.data.remote.dto.PeliculaDto
import com.ucaldas.holocron_star_wars.data.remote.dto.PersonajeDto

fun String.idDesdeUrl(): Int = trimEnd('/').substringAfterLast('/').toInt()

fun String.aDoubleONull(): Double? = replace(",", "").toDoubleOrNull()

fun String.aIntONull(): Int? = replace(",", "").toIntOrNull()

private fun String.limpiarTexto(): String =
    if (equals("unknown", ignoreCase = true) || equals("n/a", ignoreCase = true)) {
        "Desconocido"
    } else {
        this
    }

fun PersonajeDto.toPersonaje(): Personaje = Personaje(
    id = url.idDesdeUrl(),
    nombre = name,
    genero = gender.limpiarTexto()
)

fun PageDto<PersonajeDto>.toPaginaPersonajes(): PaginaPersonajes = PaginaPersonajes(
    personajes = results.map { it.toPersonaje() },
    hayMas = next != null
)

fun PersonajeDto.toDetalle(planeta: String, peliculas: List<String>): DetallePersonaje =
    DetallePersonaje(
        id = url.idDesdeUrl(),
        nombre = name,
        alturaCm = height.aIntONull(),
        masaKg = mass.aDoubleONull(),
        anioNacimiento = birthYear.limpiarTexto(),
        genero = gender.limpiarTexto(),
        planetaNatal = planeta.limpiarTexto(),
        peliculas = peliculas
    )

fun PeliculaDto.toPelicula(): Pelicula = Pelicula(
    id = url.idDesdeUrl(),
    episodio = episodeId,
    titulo = title,
    director = director,
    fechaEstreno = releaseDate
)