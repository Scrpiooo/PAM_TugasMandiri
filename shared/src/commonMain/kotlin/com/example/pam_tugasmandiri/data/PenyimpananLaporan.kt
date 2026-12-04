package com.example.pam_tugasmandiri.data

import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow<List<Laporan>>(emptyList())

    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) {
        _daftar.update { lama ->
            lama + Laporan(lama.size + 1, judul, lokasi, null)
        }
    }

    fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.update { daftar ->
            daftar.map { laporan ->
                if (laporan.id == id) {
                    laporan.copy(status = status)
                } else {
                    laporan
                }
            }
        }
    }
}