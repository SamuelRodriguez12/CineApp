package com.example.cineapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "peliculas")
data class Pelicula(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val resenia: String,
    val calificacion: Int
)