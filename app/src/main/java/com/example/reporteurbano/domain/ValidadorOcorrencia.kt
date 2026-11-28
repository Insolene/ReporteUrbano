package com.example.reporteurbano.domain

data class ErrosFormulario(
    val descricao: String? = null,
    val endereco: String? = null
) {
    val temErro: Boolean get() = descricao != null || endereco != null
}

object ValidadorOcorrencia {
    const val MIN_DESCRICAO = 10
    const val MSG_DESCRICAO = "Descreva o problema com pelo menos 10 caracteres."
    const val MSG_ENDERECO = "Informe o endereço ou um ponto de referência."

    fun validar(descricao: String, endereco: String): ErrosFormulario = ErrosFormulario(
        descricao = if (descricao.trim().length < MIN_DESCRICAO) MSG_DESCRICAO else null,
        endereco = if (endereco.isBlank()) MSG_ENDERECO else null
    )
}
