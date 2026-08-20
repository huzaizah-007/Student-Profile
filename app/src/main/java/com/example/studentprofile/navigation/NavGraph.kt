package com.example.studentprofile.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studentprofile.screens.contact.ContactScreen
import com.example.studentprofile.screens.education.EducationScreen
import com.example.studentprofile.screens.main.MainScreen
import com.example.studentprofile.screens.splash.SplashScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentProfileNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController, startDestination = Screen.Splash
    ) {
        composable<Screen.Splash> {
            SplashScreen(
                onNavigateToMain = {
                    navController.navigate(Screen.Main) {
                        popUpTo<Screen.Splash> {
                            inclusive = true
                        }
                    }
                })
        }
        composable<Screen.Main> {
            MainScreen(
                navController = navController
            )
        }
        composable<Screen.Education> {
            Scaffold(
                topBar = {
                    TopAppBar(title = { Text(text = "Student Profile") }, navigationIcon = {
                        IconButton(
                            onClick = {
                                navController.popBackStack()
                            }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    })
                }) { paddingValues ->
                EducationScreen(
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
        composable<Screen.Contact> {
            Scaffold(
                topBar = {
                    TopAppBar(title = { Text(text = "Student Profile") }, navigationIcon = {
                        IconButton(
                            onClick = {
                                navController.popBackStack()
                            }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    })
                }) { paddingValues ->
                ContactScreen(
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}