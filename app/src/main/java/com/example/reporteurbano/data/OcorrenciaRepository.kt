package com.example.reporteurbano.data

import kotlinx.coroutines.flow.Flow

interface OcorrenciaRepository {
    fun observarTodas(): Flow<List<Ocorrencia>>
    fun observarPorId(id: Long): Flow<Ocorrencia?>
    suspend fun salvar(ocorrencia: Ocorrencia): Long
    suspend fun apoiar(id: Long)
    suspend fun atualizarSituacao(id: Long, situacao: Situacao)
}

class RoomOcorrenciaRepository(private val dao: OcorrenciaDao) : OcorrenciaRepository {
    override fun observarTodas() = dao.observarTodas()
    override fun observarPorId(id: Long) = dao.observarPorId(id)
    override suspend fun salvar(ocorrencia: Ocorrencia) = dao.inserir(ocorrencia)
    override suspend fun apoiar(id: Long) = dao.incrementarApoio(id)
    override suspend fun atualizarSituacao(id: Long, situacao: Situacao) =
        dao.atualizarSituacao(id, situacao)
}
