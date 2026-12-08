package com.example.pam_tugasmandiri.data

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class LaporanApi(
    private val client: HttpClient
) {
    suspend fun semua(): List<LaporanDto> {
        return client.get("https://jsonplaceholder.typicode.com/posts").body()
    }

    suspend fun ambil(id: Int): LaporanDto {
        return client.get("https://jsonplaceholder.typicode.com/posts/$id").body()
    }

    suspend fun kirim(baru: LaporanBaruDto): LaporanDto {
        return client.post("https://jsonplaceholder.typicode.com/posts") {
            setBody(baru)
        }.body()
    }
}