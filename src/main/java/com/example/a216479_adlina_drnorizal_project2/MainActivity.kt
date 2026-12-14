package com.example.a216479_adlina_drnorizal_project2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a216479_adlina_drnorizal_project2.data.AuraHealthViewModel
import com.example.a216479_adlina_drnorizal_project2.navigation.Routes
import com.example.a216479_adlina_drnorizal_project2.screens.*
import com.example.a216479_adlina_drnorizal_project2.ui.theme.A216479_DrNorizal_lab5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A216479_DrNorizal_lab5Theme {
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
        navController = navController,
        startDestination = Routes.MAIN
    ) {
        composable(Routes.MAIN) {
            HomeScreen(navController = navController, vm = vm)
        }
        composable(Routes.WORKOUT) {
            WorkoutScreen(navController = navController, vm = vm)
        }
        composable(Routes.PROFILE) {
            ProfileScreen(navController = navController, vm = vm)
        }
        composable(Routes.TODAY_LOG) {
            TodayLogScreen(navController = navController, vm = vm)
        }
        composable(Routes.BMI) {
            BmiScreen(navController = navController, vm = vm)
        }
        composable(Routes.BARCODE_SCAN) {
            BarcodeScanScreen(navController = navController, vm = vm)
        }
        composable(Routes.FOOD_LOG) {
            FoodLogScreen(navController = navController, vm = vm)
        }
        composable(Routes.COMMUNITY) {
            CommunityScreen(navController = navController, vm = vm)
        }
    }
}