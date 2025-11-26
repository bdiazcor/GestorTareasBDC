package com.example.gestortareasbdc.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.gestortareasbdc.R

/**
 * Pantalla de detalle destinada a mostrar la información extendida de una tarea.
 *
 * Utiliza un [Scaffold] para definir la estructura base:
 *
 * * **Barra Superior (TopAppBar):** Personalizada con fondo amarillo ([Color.Yellow]).
 * * **Navegación:** Incluye un icono de flecha ("Back") a la izquierda. Al pulsarlo,
 * invoca [navController.popBackStack] para cerrar esta pantalla y regresar a la anterior
 * en la pila de navegación.
 *
 * **Contenido:**
 * Actualmente define un contenedor [Box] con doble padding (el del Scaffold y uno interno de 25.dp),
 * preparado para alojar el contenido detallado.
 *
 * @param navController Controlador de navegación necesario para ejecutar la acción de retroceso.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navController: NavHostController) {
    Scaffold (
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(Color.Yellow),
                title = { Text("Detalle de tarea")},
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(painter = painterResource(R.drawable.outline_keyboard_arrow_left_24),
                            contentDescription = "Icon Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            Box(modifier = Modifier.padding(25.dp))
        }
    }
}