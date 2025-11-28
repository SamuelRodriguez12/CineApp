package com.example.cineapp.ui.interfaces

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cineapp.data.Pelicula
import com.example.cineapp.data.PeliculasRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class PantallaCarteleraViewModel(
    peliculasRepository: PeliculasRepository
) : ViewModel() {

    val carteleraUiState: StateFlow<CarteleraUiState> =
        peliculasRepository.getAllPeliculasStream()
            .map { CarteleraUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = CarteleraUiState()
            )
}

data class CarteleraUiState(
    val peliculaList: List<Pelicula> = emptyList()
)
