package com.example.studentprofile.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.studentprofile.navigation.Screen

@Composable
fun AppDrawer(
    navController: NavHostController,
    onCloseDrawer: () -> Unit,
    onEducationClick: () -> Unit,
    onContactClick: () -> Unit
) {
    ModalDrawerSheet {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Student Profile",
                style = androidx.compose.material3.MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Huzaizah Ahmad",
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))
            drawerItems.forEach { item ->
                NavigationDrawerItem(
                    label = {
                        Text(item.title)
                    }, selected = false, onClick = {
                        when (item.screen) {
                            Screen.Education -> {
                                onEducationClick()
                            }

                            Screen.Contact -> {
                                onContactClick()
                            }

                            else -> {
                                navController.navigate(item.screen) {
                                    launchSingleTop = true
                                }
                                onCloseDrawer()
                            }
                        }
                    }, icon = {
                        Icon(
                            imageVector = item.icon, contentDescription = item.title
                        )
                    }, modifier = Modifier.padding(
                        vertical = 4.dp
                    )
                )
            }
        }
    }
}

data class DrawerItem(
    val title: String, val icon: ImageVector, val screen: Screen
)

private val drawerItems = listOf(
    DrawerItem(
        title = "Home", icon = Icons.Default.Home, screen = Screen.Home
    ), DrawerItem(
        title = "Profile", icon = Icons.Default.Person, screen = Screen.Profile
    ), DrawerItem(
        title = "Skills", icon = Icons.Default.Code, screen = Screen.Skills
    ), DrawerItem(
        title = "Education", icon = Icons.Default.School, screen = Screen.Education
    ), DrawerItem(
        title = "Projects", icon = Icons.Default.Work, screen = Screen.Projects
    ), DrawerItem(
        title = "Contact", icon = Icons.Default.Email, screen = Screen.Contact
    )
)