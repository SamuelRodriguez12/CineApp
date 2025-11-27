package com.example.cineapp.ui.items

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.cineapp.data.Pelicula
import com.example.cineapp.data.PeliculasRepository
import android.util.Log

class AgregarPeliculaViewModel(private val peliculasRepository: PeliculasRepository): ViewModel(){

    var peliculasUiState by mutableStateOf(PeliculaUiState())
        private set

    fun actualizarUiState(peliculaDetalles: PeliculaDetalle){
        peliculasUiState =
            PeliculaUiState(peliculaDetalles = peliculaDetalles, isEntryValid = validateInput(peliculaDetalles))
    }

    private fun validateInput(uiState: PeliculaDetalle = peliculasUiState.peliculaDetalles): Boolean{
        return with(uiState){
            nombre.isNotBlank() && resenia.isNotBlank() && calificacion.isNotBlank()
        }
    }

    suspend fun savePelicula(){
        Log.d("DEBUG_CINE", "Intentando guardar...")

        // 1. Verificamos qué datos tiene el UI State
        Log.d("DEBUG_CINE", "Datos: ${peliculasUiState.peliculaDetalles}")

        if (validateInput()) {
            Log.d("DEBUG_CINE", "Validación: CORRECTA. Insertando en repositorio...")
            try {
                peliculasRepository.insertarPelicula(peliculasUiState.peliculaDetalles.toPelicula())
                Log.d("DEBUG_CINE", "¡Éxito! Repositorio terminó.")
            } catch (e: Exception) {
                Log.e("DEBUG_CINE", "ERROR AL INSERTAR: ${e.message}")
            }
        } else {
            Log.d("DEBUG_CINE", "Validación: FALLIDA. Algún campo está vacío.")
        }
    }
}

data class PeliculaUiState(
    val peliculaDetalles: PeliculaDetalle = PeliculaDetalle(),
    val isEntryValid: Boolean = false
)

data class PeliculaDetalle(
    val id:Int = 0,
    val nombre: String = "",
    val resenia: String = "",
    val calificacion: String = "",
)

fun PeliculaDetalle.toPelicula(): Pelicula = Pelicula(
    id = id,
    nombre = nombre,
    resenia = resenia,
    calificacion = calificacion.toIntOrNull() ?: 0
)

fun Pelicula.toPeliculaUiState(isEntryValid: Boolean = false): PeliculaUiState = PeliculaUiState(
    peliculaDetalles = this.toPeliculaDetalle(),
    isEntryValid = isEntryValid
)

fun Pelicula.toPeliculaDetalle(): PeliculaDetalle = PeliculaDetalle(
    id = id,
    nombre = nombre,
    resenia = resenia,
    calificacion = calificacion.toString()
)