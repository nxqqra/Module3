package com.example.learning.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.learning.R

val BeauRivage = FontFamily(
    Font(R.font.beau_rivage_regular, FontWeight.Normal),
    Font(R.font.beau_rivage_regular, FontWeight.Bold)
)

val AppTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = BeauRivage,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp
    ),
    titleLarge = TextStyle(
        fontFamily = BeauRivage,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = BeauRivage,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    )
)