@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.example.reporteurbano.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.reporteurbano.data.Ocorrencia
import com.example.reporteurbano.data.Situacao
import com.example.reporteurbano.domain.TextoCompartilhamento

@Composable
fun DetalheScreen(
    ocorrencia: Ocorrencia?,
    onVoltar: () -> Unit,
    onApoiar: () -> Unit,
    onSituacao: (Situacao) -> Unit,
    onCompartilhar: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes da ocorrência") },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        if (ocorrencia == null) {
            Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Ocorrência não encontrada.")
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FotoOuPlaceholder(ocorrencia.fotoPath, Modifier.fillMaxWidth().height(200.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Etiqueta(ocorrencia.categoria.rotulo)
                    Text(formatarData(ocorrencia.criadaEm), style = MaterialTheme.typography.bodySmall)
                }
                Text(ocorrencia.descricao, style = MaterialTheme.typography.titleLarge)
                Text(ocorrencia.endereco, style = MaterialTheme.typography.bodyMedium)

                Text("Situação (toque para atualizar)", fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Situacao.entries.forEach { situacao ->
                        FilterChip(
                            selected = ocorrencia.situacao == situacao,
                            onClick = { onSituacao(situacao) },
                            label = { Text(situacao.rotulo) }
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedButton(onClick = onApoiar, enabled = !ocorrencia.apoiou) {
                        Text(if (ocorrencia.apoiou) "Você já viu" else "Eu também vi")
                    }
                    Spacer(Modifier.width(12.dp))
                    Icon(Icons.Default.Person, contentDescription = null)
                    Text("${ocorrencia.apoios} pessoas", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        onCompartilhar(
                            TextoCompartilhamento.gerar(ocorrencia, formatarData(ocorrencia.criadaEm))
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Share, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Compartilhar com o órgão responsável")
                }
            }
        }
    }
}
