package com.example.tugaspertemuan07irhab

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

@Composable
fun BottomMenu(navController: NavHostController) {

    NavigationBar {

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("home")
            },
            icon = {
                Icon(Icons.Default.Home, contentDescription = "Home")
            },
            label = {
                Text("Home")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("krs")
            },
            icon = {
                Icon(Icons.Default.Book, contentDescription = "KRS")
            },
            label = {
                Text("KRS")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("khs")
            },
            icon = {
                Icon(Icons.Default.Star, contentDescription = "KHS")
            },
            label = {
                Text("KHS")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("transkrip")
            },
            icon = {
                Icon(Icons.Default.List, contentDescription = "Transkrip")
            },
            label = {
                Text("Transkrip")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("profil")
            },
            icon = {
                Icon(Icons.Default.Person, contentDescription = "Profil")
            },
            label = {
                Text("Profil")
            }
        )
    }
}