package com.example.gestortareasbdc

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.TweenSpec
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gestortareasbdc.screens.DetailScreen
import com.example.gestortareasbdc.screens.HomeScreen

/**
 * Contenedor principal de la navegación de la aplicación (Navigation Graph).
 *
 * Esta función inicializa el [rememberNavController] y configura el [NavHost] con
 * transiciones de animación personalizadas para la entrada y salida de pantallas.
 *
 * **Comportamiento de las Animaciones:**
 * Las transiciones utilizan una especificación [TweenSpec] de **700ms**:
 * * **Entrada:** Deslizamiento lateral hacia la izquierda (`SlideDirection.Left`).
 * * **Regreso (Pop):** Deslizamiento lateral hacia la derecha (`SlideDirection.Right`),
 * simulando el efecto natural de "volver atrás".
 *
 * **Rutas definidas:**
 * * [NavigationRoutes.HomeScreen]: Destino inicial.
 * * [NavigationRoutes.DetailScreen]: Pantalla de detalle.
 *
 * @see NavHost
 * @see NavigationRoutes
 */
@Composable
fun NavigationHostController() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.HomeScreen.name,
        enterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = TweenSpec(700))
        },
        exitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = TweenSpec(700))
        },
        popEnterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = TweenSpec(700))
        },
        popExitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = TweenSpec(700))
        }


    ) {
        composable(NavigationRoutes.HomeScreen.name) { HomeScreen(navController) }
        composable (NavigationRoutes.DetailScreen.name) { DetailScreen(navController) }

    }

}