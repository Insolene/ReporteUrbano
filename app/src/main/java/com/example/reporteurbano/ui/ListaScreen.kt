@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.example.reporteurbano.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.reporteurbano.data.Categoria
import com.example.reporteurbano.data.Ocorrencia
import com.example.reporteurbano.data.Situacao

@Composable
fun ListaScreen(
    ocorrencias: List<Ocorrencia>,
    categoriaSelecionada: Categoria?,
    situacaoSelecionada: Situacao?,
    onCategoria: (Categoria?) -> Unit,
    onSituacao: (Situacao?) -> Unit,
    onNova: () -> Unit,
    onAbrir: (Long) -> Unit,
    onApoiar: (Long) -> Unit
) {
    var mostrarFiltros by remember { mutableStateOf(false) }
    val filtrosAtivos = listOfNotNull(categoriaSelecionada, situacaoSelecionada).size

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reporte Urbano") },
                actions = {
                    IconButton(onClick = { mostrarFiltros = true }) {
                        BadgedBox(
                            badge = { if (filtrosAtivos > 0) Badge { Text("$filtrosAtivos") } }
                        ) {
                            Icon(Icons.Default.FilterList, contentDescription = "Filtrar ocorrências")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onNova,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Nova ocorrência") }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            if (ocorrencias.isEmpty()) {
                Text(
                    text = if (filtrosAtivos > 0) {
                        "Nenhuma ocorrência encontrada com esses filtros."
                    } else {
                        "Nenhuma ocorrência por aqui. Toque em “Nova ocorrência” para registrar a primeira."
                    },
                    modifier = Modifier.padding(20.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(ocorrencias, key = { it.id }) { ocorrencia ->
                        CartaoOcorrencia(ocorrencia, onAbrir, onApoiar)
                    }
                }
            }
        }
    }

    if (mostrarFiltros) {
        ModalBottomSheet(onDismissRequest = { mostrarFiltros = false }) {
            Column(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Categoria", fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = categoriaSelecionada == null,
                        onClick = { onCategoria(null) },
                        label = { Text("Todas") }
                    )
                    Categoria.entries.forEach { categoria ->
                        FilterChip(
                            selected = categoriaSelecionada == categoria,
                            onClick = { onCategoria(categoria) },
                            label = { Text(categoria.rotulo) }
                        )
                    }
                }

                Text("Situação", fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = situacaoSelecionada == null,
                        onClick = { onSituacao(null) },
                        label = { Text("Qualquer") }
                    )
                    Situacao.entries.forEach { situacao ->
                        FilterChip(
                            selected = situacaoSelecionada == situacao,
                            onClick = { onSituacao(situacao) },
                            label = { Text(situacao.rotulo) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = {
                        onCategoria(null)
                        onSituacao(null)
                    }) { Text("Limpar filtros") }
                    Button(onClick = { mostrarFiltros = false }) { Text("Ver resultados") }
                }
            }
        }
    }
}

@Composable
private fun CartaoOcorrencia(
    ocorrencia: Ocorrencia,
    onAbrir: (Long) -> Unit,
    onApoiar: (Long) -> Unit
) {
    val (fundo, texto) = coresDaSituacao(ocorrencia.situacao)
    Card(
        onClick = { onAbrir(ocorrencia.id) },
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(Modifier.padding(12.dp)) {
            FotoOuPlaceholder(ocorrencia.fotoPath, Modifier.size(72.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Etiqueta(ocorrencia.categoria.rotulo)
                    Etiqueta(ocorrencia.situacao.rotulo, fundo, texto)
                }
                Text(
                    text = ocorrencia.descricao,
                    modifier = Modifier.padding(top = 6.dp),
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(ocorrencia.endereco, style = MaterialTheme.typography.bodySmall)
                Text(
                    formatarData(ocorrencia.criadaEm),
                    style = MaterialTheme.typography.bodySmall
                )
                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { onApoiar(ocorrencia.id) },
                        enabled = !ocorrencia.apoiou
                    ) {
                        Text(if (ocorrencia.apoiou) "Você já viu" else "Eu também vi")
                    }
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.Default.Person, contentDescription = "Pessoas que também viram")
                    Text("${ocorrencia.apoios}", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}