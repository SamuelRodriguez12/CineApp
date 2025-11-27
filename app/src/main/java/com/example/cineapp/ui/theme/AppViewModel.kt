package com.example.cineapp.ui.theme

import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cineapp.CineAplication
import com.example.cineapp.ui.items.AgregarPeliculaViewModel

object AppViewModel {
    val Factory = viewModelFactory {
        initializer {
            AgregarPeliculaViewModel(cineAplication().container.peliculasRepository)
        }
    }
}

fun CreationExtras.cineAplication(): CineAplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as CineAplication)