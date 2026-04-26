package com.example.pokeindex

import android.app.Application

class PokeIndexApplication: Application() {
    val serviceLocator: ServiceLocator = ServiceLocator()
}
