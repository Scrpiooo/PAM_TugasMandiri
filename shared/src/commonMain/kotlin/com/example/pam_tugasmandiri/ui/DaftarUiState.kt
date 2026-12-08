package com.example.pam_tugasmandiri.ui

import com.example.pam_tugasmandiri.model.Laporan
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}