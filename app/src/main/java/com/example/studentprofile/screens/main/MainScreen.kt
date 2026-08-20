package com.example.studentprofile.screens.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studentprofile.components.AppDrawer
import com.example.studentprofile.components.BottomNavigationBar
import com.example.studentprofile.navigation.Screen
import com.example.studentprofile.screens.home.HomeScreen
import com.example.studentprofile.screens.profile.ProfileScreen
import com.example.studentprofile.screens.projects.ProjectsScreen
import com.example.studentprofile.screens.skills.SkillsScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavHostController
) {
    // Separate NavController for MainScreen's internal navigation
    val innerNavController = rememberNavController()
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState, drawerContent = {
            AppDrawer(
                navController = innerNavController, onCloseDrawer = {
                    scope.launch {
                        drawerState.close()
                    }
                },
                // Separate navigation for Education & Contact
                onEducationClick = {
                    scope.launch {
                        drawerState.close()
                    }
                    navController.navigate(Screen.Education)
                }, onContactClick = {
                    scope.launch {
                        drawerState.close()
                    }
                    navController.navigate(Screen.Contact)
                })
        }) {
        Scaffold(topBar = {
            TopAppBar(title = {
                Text(text = "Student Profile")
            }, navigationIcon = {
                IconButton(
                    onClick = {
                        scope.launch {
                            drawerState.open()
                        }
                    }) {
                    Icon(
                        imageVector = Icons.Default.Menu, contentDescription = "Menu"
                    )
                }
            })
        }, bottomBar = {
            BottomNavigationBar(
                navController = innerNavController
            )
        }) { innerPadding ->
            NavHost(
                navController = innerNavController,
                startDestination = Screen.Home,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable<Screen.Home> {
                    HomeScreen(onProfileClick = {
                        innerNavController.navigate(Screen.Profile) {
                            popUpTo(Screen.Home) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }, onSkillsClick = {
                        innerNavController.navigate(Screen.Skills) {
                            popUpTo(Screen.Home) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }, onEducationClick = {
                        navController.navigate(Screen.Education)
                    }, onProjectsClick = {
                        innerNavController.navigate(Screen.Projects) {
                            popUpTo(Screen.Home) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    })
                }
                composable<Screen.Skills> {
                    SkillsScreen()
                }
                composable<Screen.Projects> {
                    ProjectsScreen()
                }
                composable<Screen.Profile> {
                    ProfileScreen()
                }
            }
        }
    }
}