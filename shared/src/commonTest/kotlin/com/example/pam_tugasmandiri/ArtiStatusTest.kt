package com.example.pam_tugasmandiri

import kotlin.test.Test
import kotlin.test.assertEquals

class ArtiStatusTest {

    @Test
    fun status301AdalahPengalihan() {
        assertEquals("pengalihan", artiStatus(301))
    }
}