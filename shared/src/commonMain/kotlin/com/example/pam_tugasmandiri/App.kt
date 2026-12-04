
package com.example.pam_tugasmandiri

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.toRoute
import com.example.pam_tugasmandiri.ui.PetaScreen
import com.example.pam_tugasmandiri.ui.AlamatScreen
import com.example.pam_tugasmandiri.ui.PengemudiScreen
import com.example.pam_tugasmandiri.ui.DaftarScreen
import com.example.pam_tugasmandiri.ui.DetailScreen

@Composable
fun App() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDestination?.route?.contains("Peta") == true,
                        onClick = {
                            navController.navigate(Peta) {
                                popUpTo<Peta> {
                                    inclusive = false
                                }
                                launchSingleTop = true
                            }
                        },
                        icon = { Text("🗺️") },
                        label = { Text("Peta") }
                    )

                    NavigationBarItem(
                        selected = currentDestination?.route?.contains("Alamat") == true,
                        onClick = {
                            navController.navigate(Peta) {
                                popUpTo<Peta> {
                                    inclusive = false
                                }
                                launchSingleTop = true
                            }
                        },
                        icon = { Text("📍") },
                        label = { Text("Alamat") }
                    )

                    NavigationBarItem(
                        selected = currentDestination?.route?.contains("Pengemudi") == true,
                        onClick = {
                            navController.navigate(Peta) {
                                popUpTo<Peta> {
                                    inclusive = false
                                }
                                launchSingleTop = true
                            }
                        },
                        icon = { Text("🚗") },
                        label = { Text("Pengemudi") }
                    )
                }
            }
        ) { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = Peta,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable<Peta> {
                    PetaScreen()
                }

                composable<Alamat> {
                    AlamatScreen()
                }

                composable<Pengemudi> {
                    PengemudiScreen()
                }

                composable<Daftar> {
                    DaftarScreen(
                        onPilihDetail = { id ->
                            navController.navigate(Detail(id))
                        }
                    )
                }

                composable<Detail> { backStackEntry ->
                    val detail = backStackEntry.toRoute<Detail>()
                    DetailScreen(id = detail.id)
                }
            }
        }
    }
}
