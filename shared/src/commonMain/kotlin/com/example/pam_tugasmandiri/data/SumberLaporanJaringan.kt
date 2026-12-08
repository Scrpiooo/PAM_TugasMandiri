package com.example.pam_tugasmandiri.data

import kotlinx.coroutines.flow.flow
import com.example.pam_tugasmandiri.model.Laporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanBaruDto(
    val judul: String,
    val lokasi: String
)

class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {
    override suspend fun semua() = api.semua().map { it.keLaporan() }
    override suspend fun ambil(id: Int) = api.ambil(id).keLaporan()
    override fun pantau(id: Int) = flow { emit(ambil(id)) }
    override suspend fun kirim(baru: Laporan) =
        api.kirim(LaporanBaruDto(baru.judul, baru.lokasi)).keLaporan()
}