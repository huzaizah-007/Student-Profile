package com.example.studentprofile.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.studentprofile.navigation.Screen

@Composable
fun BottomNavigationBar(
    navController: NavHostController
) {
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry.value?.destination
    NavigationBar {
        bottomNavItems.forEach { item ->
            val isSelected = when (item.screen) {
                Screen.Home -> currentDestination?.hasRoute<Screen.Home>() == true
                Screen.Skills -> currentDestination?.hasRoute<Screen.Skills>() == true
                Screen.Projects -> currentDestination?.hasRoute<Screen.Projects>() == true
                Screen.Profile -> currentDestination?.hasRoute<Screen.Profile>() == true
                else -> false
            }
            NavigationBarItem(selected = isSelected, onClick = {
                navController.navigate(item.screen) {
                    popUpTo(navController.graph.startDestinationId) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }, icon = {
                Icon(
                    imageVector = item.icon, contentDescription = item.title
                )
            }, label = {
                Text(text = item.title)
            })
        }
    }
}

data class BottomNavItem(
    val title: String, val icon: ImageVector, val screen: Screen
)

val bottomNavItems = listOf(
    BottomNavItem(
        title = "Home", icon = Icons.Default.Home, screen = Screen.Home
    ), BottomNavItem(
        title = "Skills", icon = Icons.Default.Code, screen = Screen.Skills
    ), BottomNavItem(
        title = "Projects", icon = Icons.Default.Work, screen = Screen.Projects
    ), BottomNavItem(
        title = "Profile", icon = Icons.Default.Person, screen = Screen.Profile
    )
)