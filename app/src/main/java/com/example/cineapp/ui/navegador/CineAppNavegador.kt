package com.example.cineapp.ui.navegador

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cineapp.ui.interfaces.PantallaCartelera
import com.example.cineapp.ui.interfaces.PantallaInicio
import com.example.cineapp.ui.interfaces.PantallaPerfil
import com.example.cineapp.ui.items.PantallaAgregar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppCine() {
    //Controlador de navegación para manejar el cambio de pantallas
    val navController = rememberNavController()

    Scaffold(
        //Barra superior con el título de la aplicación
        topBar = {
            TopAppBar(
                title = { Text("CineApp", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4B0082), //Morado principal
                    titleContentColor = Color.White
                )
            )
        },
        //Menu inferior de navegacion
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        //Espacio para el contenido central (cambia según la pantalla seleccionada)
        Box(modifier = Modifier.padding(innerPadding)) {
            NavegacionCine(navController)
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val items = listOf(
        Pantalla.Inicio,
        Pantalla.Cartelera,
        Pantalla.Perfil,
        Pantalla.Agregar
    )

    NavigationBar(containerColor = Color(0xFF4B0082)) { //Morado oscuro
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        //Se crea un ítem por cada pantalla (Inicio, Cartelera, Perfil)
        items.forEach { pantalla ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(id = pantalla.icono),
                        contentDescription = pantalla.titulo
                    )
                },
                label = { Text(pantalla.titulo) },
                selected = currentRoute == pantalla.ruta,
                onClick = {
                    navController.navigate(pantalla.ruta) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    unselectedIconColor = Color.LightGray,
                    selectedTextColor = Color.White,
                    unselectedTextColor = Color.LightGray
                )
            )
        }
    }
}

//Clase sellada que define las rutas de cada pantalla
sealed class Pantalla(val ruta: String, val titulo: String, val icono: Int) {
    object Inicio : Pantalla("inicio", "Inicio", android.R.drawable.ic_menu_view)
    object Cartelera : Pantalla("cartelera", "Cartelera", android.R.drawable.ic_menu_slideshow)
    object Perfil : Pantalla("perfil", "Perfil", android.R.drawable.ic_menu_myplaces)
    object Agregar : Pantalla("agregar","Agregar", android.R.drawable.ic_menu_add)
}

//Controlador principal de navegación entre pantallas
@Composable
fun NavegacionCine(navController: NavHostController) {
    NavHost(navController, startDestination = Pantalla.Inicio.ruta) {
        composable(Pantalla.Inicio.ruta) { PantallaInicio(navController) }
        composable(Pantalla.Cartelera.ruta) { PantallaCartelera() }
        composable(Pantalla.Perfil.ruta) { PantallaPerfil() }
        composable(Pantalla.Agregar.ruta) { PantallaAgregar(
            navigateBack = {navController.navigate(Pantalla.Cartelera.ruta) }
        ) }
    }
}