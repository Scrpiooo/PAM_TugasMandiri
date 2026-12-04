package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun TombolAksi() {
    Column {
        Button(onClick = {}) {
            Text("Kirim laporan")
        }

        Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))

        OutlinedButton(onClick = {}) {
            Text("Simpan draf")
        }

        Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))

        TextButton(onClick = {}) {
            Text("Batal")
        }
    }
}
