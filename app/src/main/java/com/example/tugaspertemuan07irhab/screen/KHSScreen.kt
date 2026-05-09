package com.example.tugaspertemuan07irhab.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun KHSScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF9C4)),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "HALAMAN KHS",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
    }
}