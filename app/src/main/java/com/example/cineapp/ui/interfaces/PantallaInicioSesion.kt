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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.cineapp.ui.navegador.Pantalla

//Pantalla de inicio de sesión
@Composable
fun PantallaInicio(navController: NavHostController) {
    var usuario by remember { mutableStateOf(TextFieldValue("")) }
    var contrasena by remember { mutableStateOf(TextFieldValue("")) }
    var mensaje by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "Inicio de Sesión",
                color = Color(0xFF4B0082),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            //OutlinedTextField -> Campo de texto con borde para ingresar información
            OutlinedTextField(
                value = usuario,
                onValueChange = { usuario = it },
                label = { Text("Usuario") },
                singleLine = true
            )

            //OutlinedTextField con PasswordVisualTransformation oculta el texto como contraseña
            OutlinedTextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true
            )

            //Botón que valida los datos y navega a la pantalla de Cartelera
            Button(
                onClick = {
                    if (usuario.text.isNotEmpty() && contrasena.text.isNotEmpty()) {
                        mensaje = "Inicio de sesión exitoso"
                        navController.navigate(Pantalla.Cartelera.ruta)
                    } else {
                        mensaje = "Por favor completa los campos"
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B0082))
            ) {
                Text("Ingresar", color = Color.White)
            }

            //Mensaje que informa al usuario del resultado
            if (mensaje.isNotEmpty()) {
                Text(mensaje, color = Color(0xFF4B0082))
            }
        }
    }
}

