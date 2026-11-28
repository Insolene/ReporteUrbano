package com.example.reporteurbano.ui

import android.content.Context
import android.content.Intent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatarData(millis: Long): String =
    SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR")).format(Date(millis))

/** Abre o seletor de aplicativos (WhatsApp, e-mail etc.) com o texto pronto da ocorrência. */
fun compartilharTexto(context: Context, texto: String) {
    val envio = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, texto)
    }
    val seletor = Intent.createChooser(envio, "Compartilhar ocorrência")
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(seletor)
}
