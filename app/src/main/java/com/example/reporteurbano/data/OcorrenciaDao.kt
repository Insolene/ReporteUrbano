package com.example.reporteurbano.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OcorrenciaDao {
    @Query("SELECT * FROM ocorrencias ORDER BY criadaEm DESC")
    fun observarTodas(): Flow<List<Ocorrencia>>

    @Query("SELECT * FROM ocorrencias WHERE id = :id")
    fun observarPorId(id: Long): Flow<Ocorrencia?>

    @Insert
    suspend fun inserir(ocorrencia: Ocorrencia): Long

    @Query("UPDATE ocorrencias SET apoios = apoios + 1, apoiou = 1 WHERE id = :id AND apoiou = 0")
    suspend fun incrementarApoio(id: Long)

    @Query("UPDATE ocorrencias SET situacao = :situacao WHERE id = :id")
    suspend fun atualizarSituacao(id: Long, situacao: Situacao)
}
