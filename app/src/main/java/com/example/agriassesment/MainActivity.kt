package com.example.agriassesment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Villa
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.agriassesment.ui.screens.*
import com.example.agriassesment.ui.theme.AGRIASSESMENTTheme

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Home : Screen("home", "Nyumbani", Icons.Default.Home)
    object Scan : Screen("scan", "Pima", Icons.Default.QrCodeScanner)
    object MyShamba : Screen("shamba", "Mifugo", Icons.Default.Villa)
    object Vets : Screen("vets", "Daktari", Icons.Default.MedicalServices)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AGRIASSESMENTTheme {
                val app = LocalContext.current.applicationContext as ShambaDocApplication
                
                val userViewModel: UserViewModel = viewModel(
                    factory = UserViewModelFactory(app.repository)
                )
                
                val animalViewModel: AnimalViewModel = viewModel(
                    factory = AnimalViewModelFactory(app.animalRepository)
                )

                MainLayout(userViewModel, animalViewModel)
            }
        }
    }
}

@Composable
fun MainLayout(userViewModel: UserViewModel, animalViewModel: AnimalViewModel) {
    val navController = rememberNavController()
    val items = listOf(
        Screen.Home,
        Screen.Scan,
        Screen.MyShamba,
        Screen.Vets
    )

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            
            // Show bottom bar on main screens and related sub-screens
            val currentRoute = currentDestination?.route ?: ""
            val showBottomBar = items.any { it.route == currentRoute } || 
                                currentRoute.startsWith("result") ||
                                currentRoute == "prevention"
            
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    items.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = null) },
                            label = { Text(screen.label) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController,
            startDestination = "register",
            Modifier.padding(innerPadding)
        ) {
            composable("register") {
                RegisterScreen(
                    viewModel = userViewModel,
                    onRegisterSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo("register") { inclusive = true }
                        }
                    },
                    onLoginClick = {
                        navController.navigate("login")
                    }
                )
            }
            composable("login") {
                LoginScreen(
                    viewModel = userViewModel,
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo("register") { inclusive = true }
                        }
                    },
                    onRegisterClick = {
                        navController.navigate("register") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    onScanClick = { navController.navigate(Screen.Scan.route) },
                    onPreventionClick = { navController.navigate("prevention") },
                    onLogoutClick = {
                        navController.navigate("login") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Scan.route) { 
                ScanScreen(
                    onBackClick = { navController.popBackStack() },
                    onDiagnosisComplete = { caseId ->
                        navController.navigate("result/$caseId")
                    }
                ) 
            }
            composable("result/{caseId}") { backStackEntry ->
                val caseId = backStackEntry.arguments?.getString("caseId")
                DiagnosisResultScreen(
                    caseId = caseId ?: "1",
                    onBackClick = { navController.navigate(Screen.Home.route) }
                )
            }
            composable(Screen.MyShamba.route) { 
                MyShambaScreen(viewModel = animalViewModel) 
            }
            composable(Screen.Vets.route) { VetsScreen() }
            composable("prevention") { 
                PreventionScreen(onBackClick = { navController.popBackStack() }) 
            }
        }
    }
}
