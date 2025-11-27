package com.example.cineapp.data

import android.content.Context

interface AppContainer{
    val peliculasRepository: PeliculasRepository
}

class AppDataContainer(private val context: Context): AppContainer{

    override val peliculasRepository: PeliculasRepository by lazy {
        OfflinePeliculasRepository(CarteleraDataBase.getDataBase(context).peliculaDao())
    }
}