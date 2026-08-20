package com.example.studentprofile.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.studentprofile.R

private val Poppins = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_semibold, FontWeight.SemiBold),
    Font(R.font.poppins_bold, FontWeight.Bold)
)

// Set of Material typography styles to start with
val Typography = Typography(

    // Large screen headings
    headlineLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Bold
    ),

    // Section headings
    headlineMedium = androidx.compose.ui.text.TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.SemiBold
    ),

    // Smaller headings
    titleLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.SemiBold
    ),

    // Normal body text
    bodyLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal
    ),

    bodyMedium = androidx.compose.ui.text.TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal
    ),

    // Small supporting text
    bodySmall = androidx.compose.ui.text.TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal
    ),

    // Buttons / labels
    labelLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Medium
    )
)