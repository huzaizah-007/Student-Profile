package com.example.studentprofile.screens.projects

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Code
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.studentprofile.ui.utils.AppSpacing
import com.example.studentprofile.ui.utils.isTablet

@Composable
fun ProjectsScreen() {
    val tablet = isTablet()
    val horizontalPadding = if (tablet) {
        40.dp
    } else {
        AppSpacing.ExtraLarge
    }
    val context = LocalContext.current
    var visible by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(Unit) {
        visible = true
    }
    fun openGithub(url: String) {
        val intent = Intent(
            Intent.ACTION_VIEW, url.toUri()
        )
        context.startActivity(intent)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .verticalScroll(
                rememberScrollState()
            )
            .padding(horizontal = horizontalPadding)
    ) {
        Spacer(modifier = Modifier.height(AppSpacing.ExtraLarge))
        Text(
            text = "My Projects",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(AppSpacing.Small))
        Text(
            text = "Some of the Android projects I have built",
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(AppSpacing.Section))
        // Movie Explorer Android App
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(500)
            ) + slideInVertically(
                animationSpec = tween(500), initialOffsetY = { it / 2 })
        ) {
            ProjectCard(
                title = "Movie-Explorer",
                description = "A movie discovery Android application that fetches movie data from the TMDB REST API and displays movies in a modern Jetpack Compose interface.",
                technologies = listOf(
                    "Kotlin", "Jetpack Compose", "MVVM", "Retrofit", "REST APIs", "Coroutines"
                ),
                onGithubClick = {
                    openGithub(
                        "https://github.com/huzaizah-007/Movie-Explorer"
                    )
                })
        }
        Spacer(modifier = Modifier.height(AppSpacing.Card))
        // Lizzink Android App
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 150
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 150
                ), initialOffsetY = { it / 2 })
        ) {
            ProjectCard(
                title = "Lizzink",
                description = "A Firebase-based Android application with user authentication, automatic login, logout and cloud data management.",
                technologies = listOf(
                    "Kotlin",
                    "Jetpack Compose",
                    "Firebase Authentication",
                    "Cloud Firestore",
                    "MVVM"
                ),
                onGithubClick = {
                    openGithub(
                        "https://github.com/huzaizah-007/Lizzink"
                    )
                })
        }
        Spacer(modifier = Modifier.height(AppSpacing.Card))
        // To-Do List Android App
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 300
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 300
                ), initialOffsetY = { it / 2 })
        ) {
            ProjectCard(
                title = "To-Do List",
                description = "A simple and efficient task management application that allows users to create, update and delete tasks using local database storage.",
                technologies = listOf(
                    "Kotlin", "Jetpack Compose", "Room Database", "MVVM", "Coroutines"
                ),
                onGithubClick = {
                    openGithub(
                        "https://github.com/huzaizah-007/ToDoList"
                    )
                })
        }
        Spacer(modifier = Modifier.height(AppSpacing.Card))
        // Student Profile Android App
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 450
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 450
                ), initialOffsetY = { it / 2 })
        ) {
            ProjectCard(
                title = "Student-Profile",
                description = "A modern student portfolio Android application that presents personal information, academic background, technical skills, projects and contact details with a responsive and animated user interface.",
                technologies = listOf(
                    "Kotlin", "Jetpack Compose", "MVVM", "Type-Safe Navigation", "Responsive UI"
                ),
                onGithubClick = {
                    openGithub(
                        "https://github.com/huzaizah-007/Student-Profile"
                    )
                })
        }
        Spacer(modifier = Modifier.height(AppSpacing.ExtraLarge))
    }
}

@Composable
fun ProjectCard(
    title: String, description: String, technologies: List<String>, onGithubClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppSpacing.Card),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Card)
        ) {
            // Project title
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Code,
                    contentDescription = "Project",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(30.dp)
                )
                Spacer(modifier = Modifier.width(AppSpacing.Medium))
                Text(
                    text = title, fontSize = 21.sp, color = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(modifier = Modifier.height(AppSpacing.Medium))
            // Description
            Text(
                text = description,
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(AppSpacing.Large))
            // Technologies
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.Small),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.Small)
            ) {
                technologies.forEach { technology ->
                    TechnologyChip(
                        text = technology
                    )
                }
            }
            Spacer(modifier = Modifier.height(AppSpacing.Card))
            // GitHub Button
            Button(
                onClick = onGithubClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(AppSpacing.Medium),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                    contentDescription = "Open GitHub",
                    modifier = Modifier.size(AppSpacing.ExtraLarge)
                )
                Spacer(modifier = Modifier.width(AppSpacing.Small))
                Text(text = "View on GitHub")
            }
        }
    }
}

@Composable
fun TechnologyChip(
    text: String
) {
    Card(
        shape = RoundedCornerShape(50.dp), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Text(
            text = text, modifier = Modifier.padding(
                horizontal = AppSpacing.Medium, vertical = 7.dp
            ), fontSize = 12.sp, color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}