package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.example.pam_tugasmandiri.model.Laporan

@Composable
fun LayarDaftar(semua: List<Laporan>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "LaporKampus",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "${semua.size} laporan aktif",
            color = Color.Gray
        )

        semua.take(3).forEach {
            Text(it.judul)
        }
    }
}