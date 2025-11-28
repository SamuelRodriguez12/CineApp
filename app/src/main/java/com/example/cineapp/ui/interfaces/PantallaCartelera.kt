package com.example.cineapp.ui.interfaces

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cineapp.data.Pelicula
import com.example.cineapp.ui.theme.AppViewModel

@Composable
fun PantallaCartelera() {

    // ViewModel desde AppViewModel.Factory
    val viewModel: PantallaCarteleraViewModel =
        viewModel(factory = AppViewModel.Factory)

    val uiState by viewModel.carteleraUiState.collectAsState()

    val peliculas = uiState.peliculaList

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(peliculas) { pelicula ->
                TarjetaPelicula(pelicula)
            }
        }
    }
}

@Composable
fun TarjetaPelicula(pelicula: Pelicula) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF3E5F5) // morado claro
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            // Nombre
            Text(
                text = pelicula.nombre,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4B0082)
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Reseña
            Text(
                text = "Reseña: ${pelicula.resenia}",
                fontSize = 15.sp,
                color = Color.DarkGray,
                modifier = Modifier.padding(top = 4.dp)
            )

            // Calificación
            Text(
                text = "Calificación: ${pelicula.calificacion}/5",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF4B0082),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
