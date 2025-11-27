package com.example.cineapp.ui.interfaces

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//Pantalla de perfil del usuario
@Composable
fun PantallaPerfil() {
    var nombre by remember { mutableStateOf(TextFieldValue("Juan Pérez")) }
    var correo by remember { mutableStateOf(TextFieldValue("juan@example.com")) }
    var telefono by remember { mutableStateOf(TextFieldValue("555-123-4567")) }
    var mensaje by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.padding(24.dp)
        ) {
            Text("Perfil de usuario", color = Color(0xFF4B0082), fontSize = 22.sp, fontWeight = FontWeight.Bold)

            //OutlinedTextField -> permite editar la información del usuario
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
            OutlinedTextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo") })
            OutlinedTextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono") })

            //Botón para guardar cambios
            Button(
                onClick = { mensaje = "Datos actualizados correctamente" },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B0082))
            ) {
                Text("Guardar cambios", color = Color.White)
            }

            //Mensaje que confirma que se guardaron los datos
            if (mensaje.isNotEmpty()) {
                Text(mensaje, color = Color(0xFF4B0082))
            }
        }
    }
}