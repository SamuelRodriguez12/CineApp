package com.example.cineapp.ui.interfaces

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cineapp.data.Pelicula
import com.example.cineapp.data.PeliculasRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class PantallaCarteleraViewModel(peliculasRepository: PeliculasRepository): ViewModel(){
    val carteleraUiState: StateFlow<CarteleraUiState> = peliculasRepository.getAllPeliculasStream().map { CarteleraUiState(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = CarteleraUiState()
        )
    companion object{
    private const val TIMEOUT_MILLIS = 5_000L
    }
}

data class CarteleraUiState(val paliculaList: List<Pelicula> = listOf())