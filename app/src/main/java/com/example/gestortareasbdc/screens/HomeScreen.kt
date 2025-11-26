package com.example.gestortareasbdc.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

/**
 * Pantalla de inicio de la aplicación que muestra el listado de tareas.
 *
 * Utiliza un [Scaffold] para proporcionar la estructura visual básica de Material Design:
 *
 * * **TopAppBar:** Configurada con fondo azul (`Color.Blue`) y el título "Lista de tareas"
 * en color blanco, alineado al centro mediante un [Box].
 * * **Contenido:** Muestra una lista vertical ([Column]) de componentes [Tareas],
 * respetando el `paddingValues` proporcionado por el Scaffold para evitar superposiciones.
 *
 * **Nota:** Esta función utiliza APIs experimentales de Material 3 ([ExperimentalMaterial3Api]).
 *
 * @param navController Controlador de navegación utilizado por los items de la lista
 * para navegar a la pantalla de detalle.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(Color.Blue),
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Lista de tareas",
                            color = Color.White
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            Tareas("Tarea 1", "Alta", navController)
            Tareas("Tarea 2", "Media", navController)
            Tareas("Tarea 3", "Baja", navController)
        }
    }
}