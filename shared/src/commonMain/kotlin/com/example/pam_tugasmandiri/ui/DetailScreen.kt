package com.example.pam_tugasmandiri.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam_tugasmandiri.viewmodel.DetailUiState
import com.example.pam_tugasmandiri.viewmodel.DetailViewModel

@Composable
fun DetailScreen(
    id: Int,
    vm: DetailViewModel = viewModel { DetailViewModel(id) }
) {
    val state by vm.uiState.collectAsState()

    when (val hasil = state) {
        is DetailUiState.Memuat -> {
            Text("Memuat laporan...")
        }

        is DetailUiState.Ada -> {
            Text("Detail Laporan")
            Text("ID: ${hasil.laporan.id}")
            Text("Judul: ${hasil.laporan.judul}")
            Text("Lokasi: ${hasil.laporan.lokasi}")
        }

        is DetailUiState.TidakDitemukan -> {
            Text("Laporan tidak ditemukan")
        }
    }
}