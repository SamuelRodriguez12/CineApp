package com.example.cineapp.data

import kotlinx.coroutines.flow.Flow

interface PeliculasRepository {

    fun getAllPeliculasStream(): Flow<List<Pelicula>>

    suspend fun insertarPelicula(pelicula: Pelicula)
}
