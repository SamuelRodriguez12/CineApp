package com.example.cineapp.ui.interfaces

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cineapp.R
import com.example.cineapp.data.Pelicula

//Pantalla de cartelera
@Composable
fun PantallaCartelera() {
    //Lista de películas (puedes reemplazar las imágenes con las tuyas en drawable)
    val peliculas = listOf<Pelicula>()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        //LazyColumn -> Lista vertical que solo renderiza los elementos visibles en pantalla
        //Ideal para mostrar listas largas sin afectar el rendimiento
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(peliculas) { pelicula ->
                //Cada fila representa una película con su imagen y título
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF3E5F5)) //Morado claro
                        .clickable {
                            //Al hacer clic se guarda la película seleccionada y se muestra el diálogo
                        }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = pelicula.nombre,
                        color = Color(0xFF4B0082),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}