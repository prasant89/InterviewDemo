package com.prasant.interviewdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.prasant.interviewdemo.core.designsystem.theme.BankTheme
import com.prasant.interviewdemo.feature.auth.AuthScreen
import com.prasant.interviewdemo.feature.home.HomeScreen
import com.prasant.interviewdemo.feature.transfer.TransferScreen
import com.prasant.interviewdemo.feature.transactions.TransactionsScreen
import com.prasant.interviewdemo.feature.profile.ProfileScreen
import com.prasant.interviewdemo.product.presentation.ProductListScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BankTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "auth") {
                    composable("auth") {
                        AuthScreen(onLoginSuccess = {
                            navController.navigate("home") {
                                popUpTo("auth") { inclusive = true }
                            }
                        })
                    }
                    composable("home") {
                        HomeScreen(
                            onNavigateTransfer = { navController.navigate("transfer") },
                            onNavigateTransactions = { navController.navigate("transactions") },
                            onNavigateProfile = { navController.navigate("profile") },
                            onNavigateProducts = { navController.navigate("products") }
                        )
                    }
                    composable("transfer") {
                        TransferScreen(onBack = { navController.popBackStack() })
                    }
                    composable("transactions") {
                        TransactionsScreen(onBack = { navController.popBackStack() })
                    }
                    composable("profile") {
                        ProfileScreen(
                            onLogout = {
                                navController.navigate("auth") {
                                    popUpTo("home") { inclusive = true }
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("products") {
                        ProductListScreen(onBack = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}
