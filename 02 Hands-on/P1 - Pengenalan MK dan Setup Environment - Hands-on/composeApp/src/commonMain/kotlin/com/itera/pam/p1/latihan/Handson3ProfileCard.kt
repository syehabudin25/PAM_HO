package com.itera.pam.p1.latihan

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Hands-on 3: Layout Dasar — Profile Card
// Tugas: Susun sebuah "kartu profil" sederhana berisi nama, NIM, dan platform
// yang sedang berjalan, menggunakan Card, Column, Row, dan Modifier.
//
// CATATAN: fungsi ini belum menampilkan apa-apa selain placeholder di bawah —
// lengkapi semua TODO supaya kartu profil muncul dengan benar.

@Composable
fun Handson3Screen() {
    Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Guto")
            Text("NIM: 12345678")
            Row {
                Text("Platform: ")
                Text(getPlatformName())
            }
        }
    }
}
