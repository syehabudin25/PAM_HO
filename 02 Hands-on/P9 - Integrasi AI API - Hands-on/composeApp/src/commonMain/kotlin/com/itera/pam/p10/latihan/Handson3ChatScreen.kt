package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Hands-on 3: AI-Powered Chat UI
// Tugas: buat UI chat sederhana: TextField input, tombol "Kirim", daftar
// bubble pesan (isUser: Boolean, text: String) yang bisa di-scroll, dan
// indikator loading saat menunggu jawaban dari AiRepository.ask()
// (pakai MockAiRepository() secara default).
//
// CATATAN: layar ini sengaja hanya menampilkan placeholder di bawah sampai
// semua TODO dilengkapi — itu bagian dari latihan.

data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3Screen() {
    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { MockAiRepository() }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        LazyColumn(Modifier.weight(1f)) {
            items(messages) { m ->
                Text(
                    m.text,
                    Modifier.fillMaxWidth(),
                    textAlign = if (m.isUser) TextAlign.End else TextAlign.Start
                )
            }
        }
        if (isLoading) {CircularProgressIndicator()}
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                input,
                { input = it },
                Modifier.weight(1f)
            )
            Button(
                enabled = !isLoading,
                onClick = {
                    val pertanyaan = input

                    messages = messages + ChatMessage(
                        isUser = true,
                        text = pertanyaan
                    )

                    input = ""
                    isLoading = true
                    scope.launch {
                        val hasil = repository.ask(pertanyaan)
                            .getOrElse { "Gagal: ${it.message}" }
                        messages = messages + ChatMessage(
                            isUser = false,
                            text = hasil
                        )
                        isLoading = false
                    }
                }
            ) {
                Text("Kirim")
            }
        }
    }
}