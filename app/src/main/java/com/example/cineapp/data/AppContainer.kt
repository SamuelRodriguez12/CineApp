package com.example.cineapp.data

import android.content.Context
import androidx.room.Room

interface AppContainer {
    val peliculasRepository: PeliculasRepository
}

class AppDataContainer(private val context: Context) : AppContainer {

    private val database: CarteleraDataBase = Room.databaseBuilder(
        context,
        CarteleraDataBase::class.java,
        "peliculas_db"
    ).build()

    override val peliculasRepository: PeliculasRepository by lazy {
        OfflinePeliculasRepository(database.peliculaDao())
    }
}
