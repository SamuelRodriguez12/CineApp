package com.example.cineapp.ui.items

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cineapp.R
import com.example.cineapp.ui.theme.AppViewModel
import kotlinx.coroutines.launch


@Composable
fun PantallaAgregar(
    navigateBack: () -> Unit,
    viewModel: AgregarPeliculaViewModel = viewModel(factory = AppViewModel.Factory)
){
    val coroutineScope = rememberCoroutineScope()
    Box {
        PeliculaCuerpo(
            peliculaUiState = viewModel.peliculasUiState,
            onPeliculaValueChange = viewModel::actualizarUiState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.savePelicula()
                    navigateBack()
                }
            },
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
        )
    }
}

@Composable
fun PeliculaCuerpo(
    peliculaUiState: PeliculaUiState,
    onPeliculaValueChange: (PeliculaDetalle) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Column(
        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_large)),
        modifier = modifier.padding(dimensionResource(id = R.dimen.padding_medium))
    ) {
        PeliculaCamposTexto(
            peliculaDetalle = peliculaUiState.peliculaDetalles,
            onValueChange = onPeliculaValueChange,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = onSaveClick,
            enabled = peliculaUiState.isEntryValid,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Guardar")
        }
    }
}

@Composable
fun PeliculaCamposTexto(
    peliculaDetalle: PeliculaDetalle,
    modifier: Modifier = Modifier,
    onValueChange : (PeliculaDetalle) -> Unit = {},
    enabled: Boolean = true
){
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_medium))
    ) {
        OutlinedTextField(
            value = peliculaDetalle.nombre,
            onValueChange = { onValueChange(peliculaDetalle.copy(nombre = it))},
            label = { Text("Nombre de la Pelicula:")},
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true
        )
        OutlinedTextField(
            value = peliculaDetalle.resenia,
            onValueChange = {onValueChange(peliculaDetalle.copy(resenia = it))},
            label = {Text("Reseña de la Pelicula:")},
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true
        )
        OutlinedTextField(
            value = peliculaDetalle.calificacion,
            onValueChange = {onValueChange(peliculaDetalle.copy(calificacion = it))},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            label = {Text("Calificacion de la Pelicula (1-5):")},
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true
        )
        if(enabled){
            Text(
                text = "Llene todo los campos",
                modifier = Modifier.padding(start = dimensionResource(id = R.dimen.padding_medium))
            )
        }
    }
}