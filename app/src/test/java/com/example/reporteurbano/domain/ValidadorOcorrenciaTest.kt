package com.example.reporteurbano.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidadorOcorrenciaTest {

    @Test
    fun `descricao vazia gera erro`() {
        val erros = ValidadorOcorrencia.validar("", "Rua das Palmeiras, 120")
        assertEquals(ValidadorOcorrencia.MSG_DESCRICAO, erros.descricao)
        assertTrue(erros.temErro)
    }

    @Test
    fun `descricao com 9 caracteres gera erro`() {
        val erros = ValidadorOcorrencia.validar("123456789", "Rua A")
        assertEquals(ValidadorOcorrencia.MSG_DESCRICAO, erros.descricao)
    }

    @Test
    fun `descricao com 10 caracteres e valida`() {
        val erros = ValidadorOcorrencia.validar("1234567890", "Rua A")
        assertNull(erros.descricao)
    }

    @Test
    fun `espacos nas pontas nao contam como caracteres`() {
        val erros = ValidadorOcorrencia.validar("   buraco   ", "Rua A")
        assertEquals(ValidadorOcorrencia.MSG_DESCRICAO, erros.descricao)
    }

    @Test
    fun `endereco em branco gera erro`() {
        val erros = ValidadorOcorrencia.validar("Buraco grande na rua", "   ")
        assertEquals(ValidadorOcorrencia.MSG_ENDERECO, erros.endereco)
    }

    @Test
    fun `dados validos nao geram erro`() {
        val erros = ValidadorOcorrencia.validar("Buraco grande na rua", "Rua das Palmeiras, 120")
        assertFalse(erros.temErro)
    }
}
