package com.example.reporteurbano.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Categoria(val rotulo: String) {
    BURACO("Buraco"),
    ILUMINACAO("Iluminação"),
    CALCADA("Calçada"),
    ALAGAMENTO("Alagamento"),
    OUTRO("Outro")
}

enum class Situacao(val rotulo: String) {
    REGISTRADA("Registrada"),
    ENCAMINHADA("Encaminhada"),
    RESOLVIDA("Resolvida")
}

@Entity(tableName = "ocorrencias")
data class Ocorrencia(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val categoria: Categoria,
    val descricao: String,
    val endereco: String,
    val fotoPath: String? = null,
    val situacao: Situacao = Situacao.REGISTRADA,
    val apoios: Int = 0,
    val apoiou: Boolean = false,
    val criadaEm: Long = System.currentTimeMillis()
)
