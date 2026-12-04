package com.example.pam_tugasmandiri.ui

import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.model.StatusLaporan

fun laporanAktif(daftar: List<Laporan>): List<Laporan> {
    return daftar
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }
}