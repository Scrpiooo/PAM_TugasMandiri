package com.example.pam_tugasmandiri

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.ui.KartuLaporan

@Composable
@Preview
fun App() {
    val laporan = Laporan(
        id = 1,
        judul = "Proyektor mati",
        lokasi = "GKU 1 R201",
        fotoUrl = null
    )

    MaterialTheme {
        Column(modifier = Modifier.padding(16.dp)) {

            // Cara 1: menggunakan nilai default
            KartuLaporan(laporan)

            // Cara 2: menggunakan ringkas = true
            KartuLaporan(
                laporan = laporan,
                ringkas = true
            )

            // Cara 3: menggunakan onKlik
            KartuLaporan(
                laporan = laporan,
                onKlik = {
                    println("Laporan ${laporan.id} diklik")
                }
            )
        }
    }
}
