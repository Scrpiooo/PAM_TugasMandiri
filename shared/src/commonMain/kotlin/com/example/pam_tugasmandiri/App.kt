package com.example.pam_tugasmandiri

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.pam_tugasmandiri.ui.SapaanPelapor
import com.example.pam_tugasmandiri.ui.TombolAksi
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.ui.FotoLaporan

@Composable
@Preview
fun App() {
    MaterialTheme {
        FotoLaporan(
            laporan = Laporan(
                id = 1,
                judul = "Proyektor mati",
                lokasi = "GKU 1 R201",
                fotoUrl = null
            )
        )
    }
}

