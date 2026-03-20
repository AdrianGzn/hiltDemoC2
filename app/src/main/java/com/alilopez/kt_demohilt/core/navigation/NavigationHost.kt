package com.alilopez.kt_demohilt.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alilopez.demo.features.jsonplaceholder.presentation.screens.PostsScreen
import com.alilopez.demo.features.rickandmorty.presentation.screens.CharactersScreen
import com.alilopez.demo.features.rickandmorty.presentation.viewmodels.CharactersViewModel
import com.alilopez.kt_demohilt.features.trips.presentation.screens.TripsScreen

@Composable
fun NavigationHost(
    currentRoute: String,
    modifier: Modifier = Modifier,
    onNavigate: (String) -> Unit
) {
    when (currentRoute) {
        DrawerScreens.Posts.route -> {
            PostsScreen()
        }
        DrawerScreens.Characters.route -> {
            CharactersScreen(
                onBackClick = { onNavigate(DrawerScreens.Posts.route) }
            )
        }
        DrawerScreens.Trips.route -> {
            TripsScreen()
        }
        else -> {
            PostsScreen()
        }
    }
}