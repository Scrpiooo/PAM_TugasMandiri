package com.example.pam_tugasmandiri.data

import com.example.pam_tugasmandiri.model.StatusLaporan
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.data.Sumber
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String,
    val petugas: String? = null,
    val catatan: String? = null
)

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty()) // dugaan, baris ini terpotong
        else -> StatusLaporan.Menunggu // dugaan, sesuai catatan "else = aman dari status baru"
    }
)


