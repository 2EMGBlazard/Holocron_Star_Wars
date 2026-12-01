package com.ucaldas.holocron_star_wars

import android.app.Application
import com.ucaldas.holocron_star_wars.di.AppContainer

class HolocronApp : Application() {
    val container = AppContainer()
}