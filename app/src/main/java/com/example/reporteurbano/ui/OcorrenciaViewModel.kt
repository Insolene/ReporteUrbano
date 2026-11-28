package com.example.reporteurbano.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reporteurbano.data.Categoria
import com.example.reporteurbano.data.Ocorrencia
import com.example.reporteurbano.data.OcorrenciaRepository
import com.example.reporteurbano.data.Situacao
import com.example.reporteurbano.domain.ErrosFormulario
import com.example.reporteurbano.domain.ValidadorOcorrencia
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OcorrenciaViewModel(private val repositorio: OcorrenciaRepository) : ViewModel() {

    private val _categoria = MutableStateFlow<Categoria?>(null)
    private val _situacao = MutableStateFlow<Situacao?>(null)

    val categoriaSelecionada: StateFlow<Categoria?> = _categoria.asStateFlow()
    val situacaoSelecionada: StateFlow<Situacao?> = _situacao.asStateFlow()

    /** Lista já filtrada por categoria e por situação. */
    val ocorrencias: StateFlow<List<Ocorrencia>> =
        combine(repositorio.observarTodas(), _categoria, _situacao) { lista, categoria, situacao ->
            lista.filter {
                (categoria == null || it.categoria == categoria) &&
                    (situacao == null || it.situacao == situacao)
            }
        }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun selecionarCategoria(categoria: Categoria?) { _categoria.value = categoria }

    fun selecionarSituacao(situacao: Situacao?) { _situacao.value = situacao }

    fun observar(id: Long): Flow<Ocorrencia?> = repositorio.observarPorId(id)

    fun salvar(
        categoria: Categoria,
        descricao: String,
        endereco: String,
        fotoPath: String?
    ): ErrosFormulario {
        val erros = ValidadorOcorrencia.validar(descricao, endereco)
        if (!erros.temErro) {
            viewModelScope.launch {
                repositorio.salvar(
                    Ocorrencia(
                        categoria = categoria,
                        descricao = descricao.trim(),
                        endereco = endereco.trim(),
                        fotoPath = fotoPath
                    )
                )
            }
        }
        return erros
    }

    fun apoiar(id: Long) {
        viewModelScope.launch { repositorio.apoiar(id) }
    }

    fun atualizarSituacao(id: Long, situacao: Situacao) {
        viewModelScope.launch { repositorio.atualizarSituacao(id, situacao) }
    }
}
