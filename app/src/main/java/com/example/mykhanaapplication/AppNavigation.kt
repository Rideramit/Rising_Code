package com.example.mykhanaapplication

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*

val ZomatoRed = Color(0xFFE23744)

sealed class BottomNavItem(val route: String, val label: String, val icon: ImageVector) {
    object Delivery : BottomNavItem("delivery", "Delivery", Icons.Default.DeliveryDining)
    object Dining : BottomNavItem("dining", "Dining", Icons.Default.Restaurant)
    object Profile : BottomNavItem("profile", "Profile", Icons.Default.Person)
}

@Composable
fun AppNavigation() {
    val rootNavController = rememberNavController()

    NavHost(navController = rootNavController, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(onGetStarted = { rootNavController.navigate("login") })
        }
        composable("login") {
            LoginScreen(onLoginSuccess = {
                rootNavController.navigate("main") {
                    popUpTo("welcome") { inclusive = true }
                }
            })
        }
        composable("main") {
            MainScaffold()
        }
    }
}

@Composable
fun MainScaffold(viewModel: FoodViewModel = viewModel()) {
    val tabNavController = rememberNavController()
    val items = listOf(BottomNavItem.Delivery, BottomNavItem.Dining, BottomNavItem.Profile)
    val currentRoute = tabNavController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            tabNavController.navigate(item.route) {
                                popUpTo(tabNavController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = ZomatoRed,
                            selectedTextColor = ZomatoRed,
                            indicatorColor = ZomatoRed.copy(alpha = 0.1f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = tabNavController,
            startDestination = BottomNavItem.Delivery.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Delivery.route) { DeliveryScreen(viewModel) }
            composable(BottomNavItem.Dining.route) { DiningScreen() }
            composable(BottomNavItem.Profile.route) { ProfileScreen() }
        }
    }
}
