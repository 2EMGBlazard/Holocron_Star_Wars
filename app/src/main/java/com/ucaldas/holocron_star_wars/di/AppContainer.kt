package com.ucaldas.holocron_star_wars.di

import com.ucaldas.holocron_star_wars.data.remote.RetrofitClient
import com.ucaldas.holocron_star_wars.data.repository.StarWarsRepository

class AppContainer {
    val repository: StarWarsRepository by lazy {
        StarWarsRepository(RetrofitClient.api)
    }
}