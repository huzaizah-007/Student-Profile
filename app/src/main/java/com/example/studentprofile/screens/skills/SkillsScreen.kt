package com.example.studentprofile.screens.skills

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.Storage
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentprofile.ui.utils.AppSpacing
import com.example.studentprofile.ui.utils.isTablet

@Composable
fun SkillsScreen() {
    val tablet = isTablet()
    val horizontalPadding = if (tablet) {
        40.dp
    } else {
        AppSpacing.ExtraLarge
    }
    var visible by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(Unit) {
        visible = true
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = horizontalPadding)
    ) {
        Spacer(modifier = Modifier.height(AppSpacing.ExtraLarge))
        // Screen Title
        Text(
            text = "My Skills",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(AppSpacing.Small))
        Text(
            text = "Technologies and tools I work with",
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(25.dp))
        // 1. Kotlin
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(500)
            ) + slideInVertically(
                animationSpec = tween(500), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Code,
                title = "Kotlin",
                description = "Primary programming language for Android development"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 2. Jetpack Compose
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 100
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 100
                ), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Build,
                title = "Jetpack Compose",
                description = "Modern toolkit for building Android user interfaces"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 3. Android Studio
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 200
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 200
                ), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Code,
                title = "Android Studio",
                description = "IDE for Android application development"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 4. MVVM Architecture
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
            SkillCard(
                icon = Icons.Default.DataObject,
                title = "MVVM Architecture",
                description = "Architecture pattern for organizing Android applications"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 5. Room Database
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 400
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 400
                ), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Storage,
                title = "Room Database",
                description = "Local database solution for Android applications"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 6. Firebase Authentication
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 500
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 500
                ), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Cloud,
                title = "Firebase Authentication",
                description = "User authentication using Firebase"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 7. Cloud Firestore
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 600
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 600
                ), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Cloud,
                title = "Cloud Firestore",
                description = "Cloud database for storing and synchronizing application data"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 8. Firebase Realtime Database
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 700
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 700
                ), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Cloud,
                title = "Firebase Realtime Database",
                description = "Real-time cloud database for Android applications"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 9. REST APIs
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 700
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 700
                ), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Code,
                title = "REST APIs",
                description = "Working with remote APIs and server data"
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        // 10. Git & GitHub
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 700
                )
            ) + slideInVertically(
                animationSpec = tween(
                    durationMillis = 500, delayMillis = 700
                ), initialOffsetY = { it / 2 })
        ) {
            SkillCard(
                icon = Icons.Default.Code,
                title = "Git & GitHub",
                description = "Version control and source code management"
            )
        }
        Spacer(modifier = Modifier.height(AppSpacing.ExtraLarge))
    }
}

@Composable
fun SkillCard(
    icon: ImageVector, title: String, description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(AppSpacing.Large),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Card),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(35.dp)
            )
            Spacer(modifier = Modifier.width(AppSpacing.Large))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}