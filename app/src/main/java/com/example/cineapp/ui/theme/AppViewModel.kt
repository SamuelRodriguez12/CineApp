package com.example.cineapp.ui.theme

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cineapp.CineAplication
import com.example.cineapp.ui.items.AgregarPeliculaViewModel
import com.example.cineapp.ui.interfaces.PantallaCarteleraViewModel

object AppViewModel {

    val Factory = viewModelFactory {

        // ViewModel para agregar películas
        initializer {
            AgregarPeliculaViewModel(
                cineAplication().container.peliculasRepository
            )
        }

        // ViewModel para mostrar las películas guardadas
        initializer {
            PantallaCarteleraViewModel(
                cineAplication().container.peliculasRepository
            )
        }
    }
}

fun CreationExtras.cineAplication(): CineAplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as CineAplication)
