package com.example.pam_tugasmandiri.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tugasmandiri.data.PenyimpananLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(id: Int) : ViewModel() {

    val uiState: StateFlow<DetailUiState> = PenyimpananLaporan.daftar
        .map { semua ->
            val laporan = semua.find { it.id == id }

            if (laporan == null) {
                DetailUiState.TidakDitemukan
            } else {
                DetailUiState.Ada(laporan)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = DetailUiState.Memuat
        )
}