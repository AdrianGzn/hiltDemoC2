package com.alilopez.kt_demohilt.core.navigation

sealed class DrawerScreens(
    val route: String,
    val title: String
) {
    object Posts : DrawerScreens("posts", "JSONPlaceholder")
    object Characters : DrawerScreens("characters", "Rick & Morty")
    object Trips : DrawerScreens("trips", "Viajes Disponibles")
}