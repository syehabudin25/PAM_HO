package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

// Hands-on 3: Offline-First — Tampilkan & Hapus Catatan
// Gunakan CatatanRepository dari Handson2Repository.kt (yang sudah kamu
// lengkapi) untuk menampilkan daftar catatan dalam LazyColumn, form untuk
// menambah catatan baru, dan tombol hapus per item.
//
// CATATAN: layar ini SENGAJA belum menampilkan apa pun (hanya placeholder
// di bawah) sampai semua TODO dilengkapi.

@Composable
fun Handson3Screen(database: AppDatabase) {
    val repository = remember { CatatanRepository(database) }
    val catatanList by remember { repository.getAll() }.collectAsState(initial = emptyList())
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }
    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(judul, { judul = it }, label = { Text("Judul") })
        OutlinedTextField(isi, { isi = it }, label = { Text("Isi") })
        Button(onClick = { repository.tambah(judul, isi); judul = ""; isi = "" }) { Text("Tambah") }
        LazyColumn {
            items(catatanList) { c ->
                Text(c.judul); Text(c.isi)
                Button(onClick = { repository.hapus(c.id) }) { Text("Hapus") }
            }
        }
    }
}