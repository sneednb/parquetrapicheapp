package com.example.parqueeltrapiche

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.parqueeltrapiche.ui.Routes
import com.example.parqueeltrapiche.ui.screens.AvistamientoDeAve
import com.example.parqueeltrapiche.ui.screens.Bienvenida
import com.example.parqueeltrapiche.ui.screens.FeriaArtesanal
import com.example.parqueeltrapiche.ui.screens.Menu
import com.example.parqueeltrapiche.ui.screens.PatioFoodtruck
import com.example.parqueeltrapiche.ui.screens.PizzeriaScreen
import com.example.parqueeltrapiche.ui.screens.Trekking


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = Routes.Bienvenida) {

                composable(Routes.Bienvenida) {
                    Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        Bienvenida(paddingValues = innerPadding, navController = navController)

                    }
                }
                composable(Routes.Menu) {
                    Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        Menu(paddingValues = innerPadding, navController = navController)
                    }
                }
                composable(Routes.PatioFoodtruck) {
                    Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        PatioFoodtruck(paddingValues = innerPadding, navController = navController)
                    }
                }
                composable(Routes.AvistamientoDeAve) {
                    Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        AvistamientoDeAve(paddingValues = innerPadding, navController = navController)
                    }
                }
                composable(Routes.Trekking) {
                    Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        Trekking(paddingValues = innerPadding, navController = navController)
                    }
                }
                composable(Routes.FeriaArtesanal) {
                    Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        FeriaArtesanal(paddingValues = innerPadding, navController = navController)
                    }
                }
                composable(Routes.PizzeriaScreen) {
                    Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        PizzeriaScreen(paddingValues = innerPadding, navController = navController)
                    }
                }
            }
        }
    }
}
