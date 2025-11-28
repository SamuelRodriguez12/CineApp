package com.example.cineapp.data

import kotlinx.coroutines.flow.Flow

class OfflinePeliculasRepository(
    private val peliculaDao: PeliculaDao
) : PeliculasRepository {

    override fun getAllPeliculasStream(): Flow<List<Pelicula>> =
        peliculaDao.getAllPeliculas()

    override suspend fun insertarPelicula(pelicula: Pelicula) =
        peliculaDao.insertar(pelicula)
}
