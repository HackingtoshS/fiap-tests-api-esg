// MainActivity.kt

package com.cristiano.aplicacaosolidaria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarRoutes = setOf("home", "centers", "donations", "profile", "transport")

    Scaffold(
        bottomBar = {
            if (currentRoute in bottomBarRoutes) {
                BottomNavigationBar(navController = navController, currentRoute = currentRoute)
            }
        },
        floatingActionButton = {
            if (currentRoute == "donations") {
                FloatingActionButton(onClick = { /* Ação do FAB */ }) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar Doação")
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = "home", modifier = Modifier.padding(innerPadding)) {
            composable("home") {
                HomeScreen(
                    onNavigateToCenters = { navController.navigate("centers") },
                    onNavigateToDonation = { navController.navigate("donation") },
                    onNavigateToTransport = { navController.navigate("transport") }
                )
            }
            composable("centers") {
                CentersScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToDetail = { centerId -> navController.navigate("detail/$centerId") }
                )
            }
            composable("donation") {
                DonationScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToDetail = { centerId -> navController.navigate("detail/$centerId") }
                )
            }
            composable("transport") {
                TransportScreen(onNavigateBack = { navController.popBackStack() })
            }
            composable(
                route = "detail/{centerId}",
                arguments = listOf(navArgument("centerId") { type = NavType.StringType })
            ) { backStackEntry ->
                val centerId = backStackEntry.arguments?.getString("centerId") ?: ""
                CenterDetailScreen(centerId = centerId, onNavigateBack = { navController.popBackStack() })
            }
            composable("donations") {
                MyDonationsScreen()
            }
            composable("profile") {
                ProfileScreen()
            }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavController, currentRoute: String?) {
    val items = listOf(
        BottomNavItem("Início", "home", Icons.Filled.Home),
        BottomNavItem("Centros", "centers", Icons.Filled.Place),
        BottomNavItem("Doações", "donations", Icons.Filled.Favorite),
        BottomNavItem("Perfil", "profile", Icons.Filled.Person)
    )

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                selected = currentRoute == item.route,
                // <<< A LÓGICA DE NAVEGAÇÃO FOI SIMPLIFICADA AQUI >>>
                onClick = {
                    navController.navigate(item.route) {
                        // Volta para a tela inicial na pilha de navegação.
                        popUpTo(navController.graph.findStartDestination().id)
                        // Evita criar uma nova tela se ela já estiver no topo.
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}

data class BottomNavItem(val title: String, val route: String, val icon: ImageVector)