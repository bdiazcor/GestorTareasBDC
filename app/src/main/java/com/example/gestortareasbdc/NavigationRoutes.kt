package com.example.gestortareasbdc

/**
 * Define la jerarquía de rutas de navegación disponibles en la aplicación.
 *
 * Esta [sealed class] actúa como un contrato centralizado para las rutas, permitiendo
 * una navegación tipada (Type-Safe). Su objetivo es evitar el uso de cadenas de texto
 * dispersas ("magic strings") en el código, reduciendo errores tipográficos.
 *
 * **Rutas definidas:**
 * * [HomeScreen]: Representa la pantalla de inicio (ruta: "home").
 * * [DetailScreen]: Representa la pantalla de detalle (ruta: "detail").
 *
 * @property name El identificador único (String) que utiliza el `NavHost` para reconocer la ruta.
 */
sealed class NavigationRoutes (val name: String) {
    object HomeScreen: NavigationRoutes("home")
    object DetailScreen: NavigationRoutes("detail")
}