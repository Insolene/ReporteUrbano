package com.example.reporteurbano.domain

import com.example.reporteurbano.data.Categoria
import com.example.reporteurbano.data.Ocorrencia
import org.junit.Assert.assertTrue
import org.junit.Test

class TextoCompartilhamentoTest {

    private val ocorrencia = Ocorrencia(
        id = 1,
        categoria = Categoria.ILUMINACAO,
        descricao = "Poste apagado há duas semanas",
        endereco = "Av. Central, esquina com a Rua 7",
        apoios = 8
    )

    @Test
    fun `texto contem categoria, local, descricao, data e apoios`() {
        val texto = TextoCompartilhamento.gerar(ocorrencia, "24/10/2026")
        assertTrue(texto.contains("Ocorrência: Iluminação"))
        assertTrue(texto.contains("Local: Av. Central, esquina com a Rua 7"))
        assertTrue(texto.contains("Descrição: Poste apagado há duas semanas"))
        assertTrue(texto.contains("Registrada em: 24/10/2026"))
        assertTrue(texto.contains("Pessoas que também viram: 8"))
    }

    @Test
    fun `texto identifica o aplicativo de origem`() {
        val texto = TextoCompartilhamento.gerar(ocorrencia, "24/10/2026")
        assertTrue(texto.endsWith("Enviado pelo aplicativo Reporte Urbano."))
    }
}
