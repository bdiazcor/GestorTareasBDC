package com.example.gestortareasbdc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

/**
 * Punto de entrada principal de la aplicación.
 *
 * Esta actividad hereda de [ComponentActivity] para servir como contenedor base
 * de la interfaz de usuario construida con Jetpack Compose.
 */

/**
 * Inicializa la actividad y configura la jerarquía de vistas de Compose.
 *
 * Configuraciones clave aplicadas en el arranque:
 * * **Edge-to-Edge:** Se invoca [enableEdgeToEdge] para permitir que la interfaz se dibuje
 * detrás de las barras del sistema (barra de estado y navegación), logrando una experiencia inmersiva.
 * * **Contenido:** Establece [NavigationHostController] como el composable raíz que gestionará
 * toda la navegación de la app.
 *
 * @param savedInstanceState Objeto Bundle que contiene el estado previamente guardado
 * de la actividad. Si es nulo, la actividad se está iniciando por primera vez.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationHostController()
        }
    }

}


