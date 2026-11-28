package com.example.reporteurbano.ui

import com.example.reporteurbano.data.Categoria
import com.example.reporteurbano.data.Situacao
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class OcorrenciaViewModelTest {

    @get:Rule
    val mainRule = MainDispatcherRule()

    private lateinit var repositorio: FakeOcorrenciaRepository
    private lateinit var viewModel: OcorrenciaViewModel

    @Before
    fun preparar() {
        repositorio = FakeOcorrenciaRepository()
        viewModel = OcorrenciaViewModel(repositorio)
    }

    @Test
    fun `salvar com dados validos adiciona ocorrencia registrada e sem apoios`() {
        val erros = viewModel.salvar(Categoria.BURACO, "Buraco grande na rua", "Rua das Palmeiras, 120", null)

        assertTrue(!erros.temErro)
        val lista = viewModel.ocorrencias.value
        assertEquals(1, lista.size)
        assertEquals(Situacao.REGISTRADA, lista[0].situacao)
        assertEquals(0, lista[0].apoios)
    }

    @Test
    fun `salvar com descricao curta devolve erro e nao adiciona`() {
        val erros = viewModel.salvar(Categoria.BURACO, "curta", "Rua A", null)

        assertTrue(erros.temErro)
        assertTrue(viewModel.ocorrencias.value.isEmpty())
    }

    @Test
    fun `apoiar incrementa o contador de pessoas e marca como apoiada`() {
        viewModel.salvar(Categoria.ILUMINACAO, "Poste apagado há dias", "Av. Central", null)
        val id = viewModel.ocorrencias.value.first().id

        viewModel.apoiar(id)

        val ocorrencia = viewModel.ocorrencias.value.first()
        assertEquals(1, ocorrencia.apoios)
        assertTrue(ocorrencia.apoiou)
    }

    @Test
    fun `apoiar duas vezes a mesma ocorrencia conta apenas uma vez`() {
        viewModel.salvar(Categoria.ILUMINACAO, "Poste apagado há dias", "Av. Central", null)
        val id = viewModel.ocorrencias.value.first().id

        viewModel.apoiar(id)
        viewModel.apoiar(id)

        assertEquals(1, viewModel.ocorrencias.value.first().apoios)
    }

    @Test
    fun `atualizar situacao altera a ocorrencia`() {
        viewModel.salvar(Categoria.CALCADA, "Calçada quebrada na escola", "Rua do Comércio, 45", null)
        val id = viewModel.ocorrencias.value.first().id

        viewModel.atualizarSituacao(id, Situacao.ENCAMINHADA)

        assertEquals(Situacao.ENCAMINHADA, viewModel.ocorrencias.value.first().situacao)
    }

    @Test
    fun `filtro por categoria mostra apenas a categoria escolhida`() {
        viewModel.salvar(Categoria.BURACO, "Buraco grande na rua", "Rua A", null)
        viewModel.salvar(Categoria.ILUMINACAO, "Poste apagado há dias", "Rua B", null)

        viewModel.selecionarCategoria(Categoria.BURACO)

        val lista = viewModel.ocorrencias.value
        assertEquals(1, lista.size)
        assertEquals(Categoria.BURACO, lista[0].categoria)
    }

    @Test
    fun `filtro por situacao mostra apenas a situacao escolhida`() {
        viewModel.salvar(Categoria.BURACO, "Buraco grande na rua", "Rua A", null)
        viewModel.salvar(Categoria.BURACO, "Outro buraco na avenida", "Rua B", null)
        val id = viewModel.ocorrencias.value.first().id
        viewModel.atualizarSituacao(id, Situacao.RESOLVIDA)

        viewModel.selecionarSituacao(Situacao.RESOLVIDA)

        assertEquals(1, viewModel.ocorrencias.value.size)
    }
}
