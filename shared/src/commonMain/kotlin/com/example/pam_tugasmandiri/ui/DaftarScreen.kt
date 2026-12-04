package com.example.pam_tugasmandiri.ui

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun DaftarScreen(
    onPilihDetail: (Int) -> Unit
) {
    Button(onClick = { onPilihDetail(7) }) {
        Text("Buka Detail 7")
    }
}