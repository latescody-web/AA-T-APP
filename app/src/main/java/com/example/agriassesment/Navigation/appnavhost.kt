package com.example.agriassesment.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.agriassesment.Screen
import com.example.agriassesment.ui.screens.*

@Composable
fun AppNavHost(
    navController: NavHostController,
    userViewModel: UserViewModel,
    animalViewModel: AnimalViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.REGISTER,
        modifier = modifier
    ) {
        composable(Routes.REGISTER) {
            RegisterScreen(
                viewModel = userViewModel,
                onRegisterSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.REGISTER) { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.navigate(Routes.LOGIN)
                }
            )
        }
        composable(Routes.LOGIN) {
            LoginScreen(
                viewModel = userViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.REGISTER) { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate(Routes.REGISTER) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onScanClick = { navController.navigate(Routes.SCAN) },
                onPreventionClick = { navController.navigate(Routes.PREVENTION) },
                onLogoutClick = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.SCAN) {
            ScanScreen(
                onBackClick = { navController.popBackStack() },
                onDiagnosisComplete = { caseId ->
                    navController.navigate("result/$caseId")
                }
            )
        }
        composable(Routes.RESULT) { backStackEntry ->
            val caseId = backStackEntry.arguments?.getString("caseId")
            DiagnosisResultScreen(
                caseId = caseId ?: "1",
                onBackClick = { navController.navigate(Routes.HOME) }
            )
        }
        composable(Routes.SHAMBA) { 
            MyShambaScreen(viewModel = animalViewModel) 
        }
        composable(Routes.VETS) { VetsScreen() }
        composable(Routes.PREVENTION) {
            PreventionScreen(onBackClick = { navController.popBackStack() })
        }
    }
}
