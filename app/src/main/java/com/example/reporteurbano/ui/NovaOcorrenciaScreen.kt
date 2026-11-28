@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.example.reporteurbano.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.reporteurbano.data.ArmazenamentoFotos
import com.example.reporteurbano.data.Categoria
import com.example.reporteurbano.domain.ErrosFormulario
import kotlinx.coroutines.launch

@Composable
fun NovaOcorrenciaScreen(
    onSalvar: (Categoria, String, String, String?) -> ErrosFormulario,
    onVoltar: () -> Unit
) {
    val context = LocalContext.current
    val escopo = rememberCoroutineScope()

    var categoria by rememberSaveable { mutableStateOf(Categoria.BURACO) }
    var descricao by rememberSaveable { mutableStateOf("") }
    var endereco by rememberSaveable { mutableStateOf("") }
    var fotoPath by rememberSaveable { mutableStateOf<String?>(null) }
    var erros by remember { mutableStateOf(ErrosFormulario()) }

    val seletorDeFoto = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            escopo.launch { fotoPath = ArmazenamentoFotos.copiar(context, uri) }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nova ocorrência") },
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
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text("Foto do problema (opcional)", fontWeight = FontWeight.Bold)
            FotoOuPlaceholder(fotoPath, Modifier.fillMaxWidth().height(160.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = {
                    seletorDeFoto.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                }) { Text("Escolher da galeria") }
                if (fotoPath != null) {
                    TextButton(onClick = { fotoPath = null }) { Text("Remover foto") }
                }
            }

            Text("Categoria", fontWeight = FontWeight.Bold)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Categoria.entries.forEach { opcao ->
                    FilterChip(
                        selected = categoria == opcao,
                        onClick = { categoria = opcao },
                        label = { Text(opcao.rotulo) }
                    )
                }
            }

            OutlinedTextField(
                value = descricao,
                onValueChange = { descricao = it },
                label = { Text("Descrição") },
                isError = erros.descricao != null,
                supportingText = { erros.descricao?.let { Text(it) } },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = endereco,
                onValueChange = { endereco = it },
                label = { Text("Endereço ou ponto de referência") },
                isError = erros.endereco != null,
                supportingText = { erros.endereco?.let { Text(it) } },
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                "A data e a hora são registradas automaticamente.",
                style = MaterialTheme.typography.bodySmall
            )

            Button(
                onClick = {
                    val resultado = onSalvar(categoria, descricao, endereco, fotoPath)
                    erros = resultado
                    if (!resultado.temErro) onVoltar()
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Salvar ocorrência") }
        }
    }
}
