package com.example.a216479_adlina_drnorizal_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a216479_adlina_drnorizal_project1.data.AuraHealthViewModel
import com.example.a216479_adlina_drnorizal_project1.navigation.Routes
import com.example.a216479_adlina_drnorizal_project1.screens.HomeScreen
import com.example.a216479_adlina_drnorizal_project1.screens.ProfileScreen
import com.example.a216479_adlina_drnorizal_project1.screens.TodayLogScreen
import com.example.a216479_adlina_drnorizal_project1.screens.WorkoutScreen
import com.example.a216479_adlina_drnorizal_project1.ui.theme.a216479_adlina_drnorizal_project1Theme
import com.example.a216479_adlina_drnorizal_project1.screens.BmiScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            a216479_adlina_drnorizal_project1Theme {
                AuraHealthApp()
            }
        }
    }
}

@Composable
fun AuraHealthApp() {
    val navController = rememberNavController()
    val vm: AuraHealthViewModel = viewModel()

    NavHost(
        navController    = navController,
        startDestination = Routes.MAIN
    ) {
        composable(Routes.MAIN) {
            HomeScreen(navController = navController, vm = vm)
        }
        composable(Routes.WORKOUT) {
            WorkoutScreen(navController = navController, vm = vm)
        }
        composable(Routes.TODAY_LOG) {
            TodayLogScreen(navController = navController, vm = vm)
        }
        composable(Routes.PROFILE) {
            ProfileScreen(navController = navController, vm = vm)

        }
        composable(Routes.BMI) {
            BmiScreen(navController = navController, vm = vm)
        }
    }
}
