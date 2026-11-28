package com.example.reporteurbano.data

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

object ArmazenamentoFotos {
    /**
     * Copia a foto escolhida para o armazenamento interno do app e devolve o caminho do arquivo.
     * Assim a foto continua disponível mesmo depois que o app é fechado.
     */
    suspend fun copiar(context: Context, uri: Uri): String? = withContext(Dispatchers.IO) {
        try {
            val arquivo = File(context.filesDir, "foto_${System.currentTimeMillis()}.jpg")
            val entrada = context.contentResolver.openInputStream(uri) ?: return@withContext null
            entrada.use { origem ->
                arquivo.outputStream().use { destino -> origem.copyTo(destino) }
            }
            arquivo.absolutePath
        } catch (e: Exception) {
            null
        }
    }
}
