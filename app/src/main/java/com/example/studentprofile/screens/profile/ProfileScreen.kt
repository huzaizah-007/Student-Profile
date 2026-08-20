package com.example.studentprofile.screens.profile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.School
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.studentprofile.R
import com.example.studentprofile.ui.utils.AppSpacing
import com.example.studentprofile.ui.utils.isTablet

@Composable
fun ProfileScreen() {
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
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(
            animationSpec = tween(600)
        ) + slideInVertically(
            animationSpec = tween(600),
            initialOffsetY = { it / 3 }
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = horizontalPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.size(AppSpacing.ExtraLarge))
            // Profile Image
            Image(
                painter = painterResource(R.drawable.profile_pic),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(130.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.size(AppSpacing.Large))
            // Name
            Text(
                text = "Huzaizah Ahmad",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.size(6.dp))
            // Academic title
            Text(
                text = "BS Computer Science Student",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.size(24.dp))
            // About
            ProfileSectionCard(
                title = "About Me"
            ) {
                Text(
                    text = "I am a Computer Science student interested in Android application development. I enjoy building modern and user-friendly mobile applications using Kotlin and Jetpack Compose.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Spacer(modifier = Modifier.size(AppSpacing.Large))
            // Academic Information
            ProfileSectionCard(
                title = "Academic Information"
            ) {
                ProfileInfoRow(
                    icon = Icons.Default.School,
                    title = "University",
                    value = "Virtual University of Pakistan"
                )
                ProfileInfoRow(
                    icon = Icons.Default.School,
                    title = "Degree Program",
                    value = "BS Computer Science"
                )
                ProfileInfoRow(
                    icon = Icons.Default.School,
                    title = "Semester",
                    value = "1st Semester"
                )
            }
            Spacer(modifier = Modifier.size(AppSpacing.Large))
            // Contact Information
            ProfileSectionCard(
                title = "Contact Information"
            ) {
                ProfileInfoRow(
                    icon = Icons.Default.Email,
                    title = "Email",
                    value = "huzaizah.007@gmail.com"
                )
                ProfileInfoRow(
                    icon = Icons.Default.LocationOn,
                    title = "Location",
                    value = "Burewala, Punjab, Pakistan"
                )
            }
            Spacer(modifier = Modifier.size(AppSpacing.ExtraLarge))
        }
    }
}

@Composable
private fun ProfileSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.Card)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.size(14.dp))
            content()
        }
    }
}

@Composable
private fun ProfileInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = AppSpacing.Small),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.Medium)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
        }
    }
}