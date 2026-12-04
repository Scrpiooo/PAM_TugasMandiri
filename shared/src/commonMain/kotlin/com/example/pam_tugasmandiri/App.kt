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
import com.example.pam_tugasmandiri.model.StatusLaporan
import com.example.pam_tugasmandiri.ui.laporanAktif

fun ulangi(jumlah: Int, aksi: (Int) -> Unit) {
    for (i in 1..jumlah) {
        aksi(i)
    }
}
@Composable
@Preview
fun App() {
    val daftarLaporan = listOf(
        Laporan(
            id = 1,
            judul = "Proyektor mati",
            lokasi = "GKU 1 R201",
            fotoUrl = null
        ),
        Laporan(
            id = 2,
            judul = "Lampu rusak",
            lokasi = "Gedung C",
            fotoUrl = null,
            status = StatusLaporan.Selesai("Sudah Diperbaiki")
        ),
        Laporan(
            id = 3,
            judul = "AC tidak dingin",
            lokasi = "Lab Komputer",
            fotoUrl = null,
            status = StatusLaporan.Diproses("Andi")
        )
    )

    val hasilFilter = laporanAktif(daftarLaporan)
    ulangi(5) { angka ->
        println("Pengulangan ke-$angka")
    }

    MaterialTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Daftar Laporan Aktif")

            hasilFilter.forEach { laporan ->
                KartuLaporan(laporan = laporan)
            }
        }
    }
}