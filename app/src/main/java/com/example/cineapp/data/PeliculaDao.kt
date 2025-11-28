package com.example.cineapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PeliculaDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertar(pelicula: Pelicula)

    @Query("SELECT * FROM peliculas ORDER BY nombre ASC")
    fun getAllPeliculas(): Flow<List<Pelicula>>
}
