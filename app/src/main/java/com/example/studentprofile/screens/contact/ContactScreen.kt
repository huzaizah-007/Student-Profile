package com.example.studentprofile.screens.contact

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Public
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
fun ContactScreen(modifier: Modifier = Modifier) {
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
    fun openLink(url: String) {
        val intent = Intent(
            Intent.ACTION_VIEW, url.toUri()
        )
        context.startActivity(intent)
    }

    fun sendEmail(email: String) {
        val intent = Intent(
            Intent.ACTION_SENDTO, "mailto:$email".toUri()
        )
        context.startActivity(intent)
    }

    fun makeCall(phone: String) {
        val intent = Intent(
            Intent.ACTION_DIAL, "tel:$phone".toUri()
        )
        context.startActivity(intent)
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .verticalScroll(rememberScrollState())
            .padding(horizontal = horizontalPadding)
    ) {
        Spacer(modifier = Modifier.height(AppSpacing.ExtraLarge))
        Text(
            text = "Contact Me",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(AppSpacing.Small))
        Text(
            text = "Let's get in touch",
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(30.dp))
        AnimatedVisibility(
            visible = visible, enter = fadeIn(
                animationSpec = tween(500)
            ) + slideInVertically(
                animationSpec = tween(500), initialOffsetY = { it / 2 })
        ) {
            ContactCard(icon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(AppSpacing.Section)
                )
            }, title = "Email", value = "huzaizah.007@gmail.com", onClick = {
                sendEmail("huzaizah.007@gmail.com")
            })
        }
        Spacer(modifier = Modifier.height(15.dp))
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
            ContactCard(icon = {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Phone",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(AppSpacing.Section)
                )
            }, title = "Phone", value = "+92 305 6311876", onClick = {
                makeCall("+923056311876")
            })
        }
        Spacer(modifier = Modifier.height(15.dp))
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
            ContactCard(icon = {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(AppSpacing.Section)
                )
            }, title = "Location", value = "Burewala, Punjab, Pakistan", onClick = {})
        }
        Spacer(modifier = Modifier.height(15.dp))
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
            ContactCard(icon = {
                Icon(
                    imageVector = Icons.Default.Public,
                    contentDescription = "GitHub",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(AppSpacing.Section)
                )
            }, title = "GitHub", value = "github.com/huzaizah-007", onClick = {
                openLink(
                    "https://github.com/huzaizah-007"
                )
            })
        }
        Spacer(modifier = Modifier.height(15.dp))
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
            ContactCard(icon = {
                Icon(
                    imageVector = Icons.Default.Public,
                    contentDescription = "LinkedIn",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(AppSpacing.Section)
                )
            }, title = "LinkedIn", value = "linkedin.com/in/huzaizah-ahmad", onClick = {
                openLink(
                    "https://www.linkedin.com/in/huzaizah-ahmad/"
                )
            })
        }
        Spacer(modifier = Modifier.height(AppSpacing.ExtraLarge))
    }
}

@Composable
fun ContactCard(
    icon: @Composable () -> Unit, title: String, value: String, onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }, shape = RoundedCornerShape(AppSpacing.Large), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ), elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.Card),
            verticalAlignment = Alignment.CenterVertically
        ) {
            icon()
            Spacer(modifier = Modifier.width(AppSpacing.Large))
            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = title,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = value, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}