package com.example.gestortareasbdc.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.gestortareasbdc.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.rounded.Add
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import com.example.gestortareasbdc.NavigationRoutes

/**
 * Representa un elemento individual (fila) dentro de la lista de tareas.
 *
 * Este composable organiza la información horizontalmente en una [Row] dividida en tres
 * secciones mediante el uso de `weight`:
 *
 * 1. **Nombre de la tarea (40% del ancho):** Texto en negrita alineado a la izquierda.
 * 2. **Prioridad (40% del ancho):** Muestra "Prioridad: [prioridad]" en color azul.
 * Este texto es **clicable** y navega a la pantalla de detalle.
 * 3. **Icono de acción (20% del ancho):** Muestra un icono de "Añadir" ([Icons.Rounded.Add])
 * en color azul. También es **clicable** y navega a la pantalla de detalle.
 *
 * @param tarea El texto descriptivo o título de la tarea.
 * @param prioridad El nivel de urgencia (ej. "Alta", "Media") que se mostrará junto a la etiqueta.
 * @param navController El controlador necesario para realizar la navegación hacia [NavigationRoutes.DetailScreen].
 */
@Composable
fun Tareas(tarea: String, prioridad: String, navController: NavHostController) {
    Row(
        modifier = Modifier
            .padding(25.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .weight(2f)
                .fillMaxWidth()
                .padding(start = 30.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                tarea,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

        }
        Box(
            modifier = Modifier
                .weight(2f)
                .fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                "Prioridad: $prioridad",
                fontSize = 18.sp,
                color = Color.Blue,
                modifier = Modifier.clickable{
                                navController.navigate("detail")
                            }
            )
        }
        Box(
            modifier = Modifier.weight(1f)
                .padding(end = 25.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
        //Iconos como recurso de R.drawable
        /*    Icon(
                painter = painterResource(R.drawable.outline_add_24),
                contentDescription = "Icono back",
                tint = Color.Blue,
               modifier = Modifier.clickable{
                    navController.navigate("detail")
                }
            )*/
            Icon(imageVector = Icons.Rounded.Add,
                contentDescription = "detail",
                tint = Color.Blue,
                modifier = Modifier.size(20.dp)
                    .clickable{
                        navController.navigate(NavigationRoutes.DetailScreen.name)
                    }
            )
        }

    }
}


