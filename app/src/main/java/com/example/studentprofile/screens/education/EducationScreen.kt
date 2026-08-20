package com.example.studentprofile.screens.education

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentprofile.ui.utils.AppSpacing
import com.example.studentprofile.ui.utils.isTablet

@Composable
fun EducationScreen(modifier: Modifier = Modifier) {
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
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = horizontalPadding)
    ) {
        Spacer(modifier = Modifier.height(AppSpacing.ExtraLarge))
        Text(
            text = "Education",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(AppSpacing.Small))
        Text(
            text = "My academic background",
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(AppSpacing.Section))
        // BS Computer Science
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(500)
            ) + slideInVertically(
                animationSpec = tween(500), initialOffsetY = { it / 2 })
        ) {
            EducationCard(
                degree = "BS Computer Science",
                institution = "Virtual University of Pakistan",
                startYear = "2026",
                expectedGraduation = "2030",
                currentSemester = "1st Semester",
                description = "Currently pursuing a Bachelor's degree in Computer Science."
            )
        }
        Spacer(modifier = Modifier.height(AppSpacing.Large))
        // FSc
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
            EducationCard(
                degree = "FSc Pre-Engineering",
                institution = "Government Graduate College, Burewala",
                startYear = "2023",
                expectedGraduation = "2025",
                currentSemester = "Completed",
                description = "Completed intermediate education with a focus on Mathematics, Physics and Chemistry."
            )
        }
        Spacer(modifier = Modifier.height(AppSpacing.Large))
        // Matric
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
            EducationCard(
                degree = "Matriculation",
                institution = "Government MC Model High School, Burewala",
                startYear = "2021",
                expectedGraduation = "2023",
                currentSemester = "Completed",
                description = "Completed secondary school education with Biology."
            )
        }
        Spacer(modifier = Modifier.height(AppSpacing.ExtraLarge))
    }
}

@Composable
fun EducationCard(
    degree: String,
    institution: String,
    startYear: String,
    expectedGraduation: String,
    currentSemester: String,
    description: String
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
                .padding(AppSpacing.Card), verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Default.School,
                contentDescription = "Education",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.width(AppSpacing.Large))
            Column(
                modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = degree, fontSize = 19.sp, color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = institution, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Start Year: $startYear",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(AppSpacing.Small))
                Text(
                    text = "Expected Graduation: $expectedGraduation",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(AppSpacing.Small))
                Text(
                    text = "Current Semester: $currentSemester",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(AppSpacing.Small))
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}