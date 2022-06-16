package com.javan.ramzi.ui

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.javan.ramzi.R

val VazirmatnFamily =
    FontFamily(
        Font(R.font.vazirmatn_regular, FontWeight.Normal),
        Font(R.font.vazirmatn_medium, FontWeight.Medium),
        Font(R.font.vazirmatn_bold, FontWeight.Bold),
    )

val RamziTypography =
    Typography(
        displayLarge = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Bold),
        displayMedium = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Bold),
        displaySmall = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Bold),
        headlineLarge = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Bold),
        headlineMedium = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Bold),
        headlineSmall = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Bold),
        titleLarge = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Medium),
        titleMedium = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Medium),
        titleSmall = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Medium),
        bodyLarge = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Normal),
        bodyMedium = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Normal),
        bodySmall = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Normal),
        labelLarge = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Medium),
        labelMedium = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Normal),
        labelSmall = TextStyle(fontFamily = VazirmatnFamily, fontWeight = FontWeight.Normal),
    )
