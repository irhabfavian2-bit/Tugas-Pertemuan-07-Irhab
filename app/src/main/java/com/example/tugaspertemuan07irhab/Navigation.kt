package com.example.tugaspertemuan07irhab

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tugaspertemuan07irhab.screen.HomeScreen
import com.example.tugaspertemuan07irhab.screen.KHSScreen
import com.example.tugaspertemuan07irhab.screen.KRSScreen
import com.example.tugaspertemuan07irhab.screen.ProfilScreen
import com.example.tugaspertemuan07irhab.screen.TranskripScreen

@Composable
fun Navigation() {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomMenu(navController)
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {

            composable("home") {
                HomeScreen()
            }

            composable("krs") {
                KRSScreen()
            }

            composable("khs") {
                KHSScreen()
            }

            composable("transkrip") {
                TranskripScreen()
            }

            composable("profil") {
                ProfilScreen()
            }
        }
    }
}