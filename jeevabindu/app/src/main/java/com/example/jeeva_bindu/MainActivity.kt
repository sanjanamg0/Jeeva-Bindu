package com.example.jeeva_bindu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import com.example.jeeva_bindu.ui.theme.JeevabinduTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.jeeva_bindu.ui.screens.DashboardScreen
import com.example.jeeva_bindu.ui.screens.ProfileScreen
import com.example.jeeva_bindu.ui.screens.RegistryScreen
import com.example.jeeva_bindu.ui.screens.AlertListScreen
import com.example.jeeva_bindu.ui.screens.PostAlertScreen
import com.example.jeeva_bindu.ui.screens.MapScreen
import com.example.jeeva_bindu.ui.theme.BackgroundDark
import com.example.jeeva_bindu.ui.viewmodel.AlertViewModel
import com.example.jeeva_bindu.ui.viewmodel.DonorViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JeevabinduTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val donorViewModel: DonorViewModel = viewModel()
    val alertViewModel: AlertViewModel = viewModel()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundDark
    ) {
        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            composable("home") {
                DashboardScreen(
                    onRegisterClick = { navController.navigate("register") },
                    onMapClick = { navController.navigate("map") },
                    onAlertsClick = { navController.navigate("alerts") },
                    onPostAlertClick = { navController.navigate("post_alert") }
                )
            }
            composable("register") {
                RegistryScreen(
                    viewModel = donorViewModel,
                    onRegistrationComplete = { navController.popBackStack() }
                )
            }
            composable("alerts") {
                AlertListScreen(
                    viewModel = alertViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
            composable("post_alert") {
                PostAlertScreen(
                    viewModel = alertViewModel,
                    onPostComplete = { navController.popBackStack() }
                )
            }
            composable("map") {
                MapScreen(
                    donorViewModel = donorViewModel,
                    alertViewModel = alertViewModel
                )
            }
        }
    }
}