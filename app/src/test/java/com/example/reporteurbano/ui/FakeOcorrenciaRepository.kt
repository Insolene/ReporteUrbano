package com.example.reporteurbano.ui

import com.example.reporteurbano.data.Ocorrencia
import com.example.reporteurbano.data.OcorrenciaRepository
import com.example.reporteurbano.data.Situacao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map


class FakeOcorrenciaRepository : OcorrenciaRepository {
    private val dados = MutableStateFlow<List<Ocorrencia>>(emptyList())
    private var proximoId = 1L

    override fun observarTodas(): Flow<List<Ocorrencia>> = dados

    override fun observarPorId(id: Long): Flow<Ocorrencia?> =
        dados.map { lista -> lista.firstOrNull { it.id == id } }

    override suspend fun salvar(ocorrencia: Ocorrencia): Long {
        val id = proximoId++
        dados.value = dados.value + ocorrencia.copy(id = id)
        return id
    }

    override suspend fun apoiar(id: Long) {
        dados.value = dados.value.map { if (it.id == id && !it.apoiou) it.copy(apoios = it.apoios + 1, apoiou = true) else it }
    }

    override suspend fun atualizarSituacao(id: Long, situacao: Situacao) {
        dados.value = dados.value.map { if (it.id == id) it.copy(situacao = situacao) else it }
    }
}
