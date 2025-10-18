// kotlin
package com.nathan.exercise6.ui.route
//punya nathan, ini buat soal 1
//lihat hasil di mainactivity, utk nomor 2 bisa lgsg di preview

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.nathan.exercise6.ui.view.Soal1.FoodDeliveryActivityView
import com.nathan.exercise6.ui.view.Soal1.HomePageView
import com.nathan.exercise6.ui.view.Soal1.PandaMartActivityView
import com.nathan.exercise6.ui.viewmodel.HomeViewModel

enum class Screen(val route: String) {
    Home("home"),
    FoodDelivery("foodDelivery"),
    PandaMart("pandaMart")
}

@Composable
fun AppRoute() {
    val navController: NavHostController = rememberNavController()
    val homeViewModel: HomeViewModel = viewModel()

    Scaffold { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Home.route) {
                HomePageView(navController, homeViewModel)
            }
            composable(Screen.FoodDelivery.route) {
                FoodDeliveryActivityView()
            }
            composable(Screen.PandaMart.route) {
                PandaMartActivityView()
            }
        }
    }
}
