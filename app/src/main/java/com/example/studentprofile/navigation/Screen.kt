package com.example.studentprofile.navigation

import kotlinx.serialization.Serializable

sealed interface Screen {
    @Serializable
    data object Splash : Screen

    @Serializable
    data object Main : Screen

    @Serializable
    data object Home : Screen

    @Serializable
    data object Profile : Screen

    @Serializable
    data object Skills : Screen

    @Serializable
    data object Education : Screen

    @Serializable
    data object Projects : Screen

    @Serializable
    data object Contact : Screen
}