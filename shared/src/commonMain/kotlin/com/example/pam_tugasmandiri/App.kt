package com.example.pam_tugasmandiri

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pam_tugasmandiri.ui.PetaScreen
import com.example.pam_tugasmandiri.ui.AlamatScreen
import com.example.pam_tugasmandiri.ui.PengemudiScreen
import androidx.navigation.toRoute
import com.example.pam_tugasmandiri.ui.DaftarScreen
import com.example.pam_tugasmandiri.ui.DetailScreen

@Composable
fun App() {
    val navController = rememberNavController()

    MaterialTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            Button(onClick = { navController.navigate(Peta) }) {
                Text("Peta")
            }

            Button(onClick = { navController.navigate(Alamat) }) {
                Text("Alamat")
            }

            Button(onClick = { navController.navigate(Pengemudi) }) {
                Text("Pengemudi")
            }

            NavHost(
                navController = navController,
                startDestination = Daftar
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