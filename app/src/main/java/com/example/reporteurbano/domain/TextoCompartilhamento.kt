package com.example.reporteurbano.domain

import com.example.reporteurbano.data.Ocorrencia

object TextoCompartilhamento {
    fun gerar(ocorrencia: Ocorrencia, dataFormatada: String): String = buildString {
        appendLine("Ocorrência: ${ocorrencia.categoria.rotulo}")
        appendLine("Local: ${ocorrencia.endereco}")
        appendLine("Descrição: ${ocorrencia.descricao}")
        appendLine("Registrada em: $dataFormatada")
        appendLine("Pessoas que também viram: ${ocorrencia.apoios}")
        appendLine()
        append("Enviado pelo aplicativo Reporte Urbano.")
    }
}
