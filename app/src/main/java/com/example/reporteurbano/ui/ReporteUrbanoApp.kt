package com.example.reporteurbano.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.reporteurbano.data.OcorrenciaRepository

@Composable
fun ReporteUrbanoApp(repositorio: OcorrenciaRepository) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val viewModel: OcorrenciaViewModel = viewModel(
        factory = viewModelFactory { initializer { OcorrenciaViewModel(repositorio) } }
    )

    NavHost(navController = navController, startDestination = "lista") {

        composable("lista") {
            val ocorrencias by viewModel.ocorrencias.collectAsState()
            val categoria by viewModel.categoriaSelecionada.collectAsState()
            val situacao by viewModel.situacaoSelecionada.collectAsState()
            ListaScreen(
                ocorrencias = ocorrencias,
                categoriaSelecionada = categoria,
                situacaoSelecionada = situacao,
                onCategoria = viewModel::selecionarCategoria,
                onSituacao = viewModel::selecionarSituacao,
                onNova = { navController.navigate("nova") },
                onAbrir = { id -> navController.navigate("detalhe/$id") },
                onApoiar = viewModel::apoiar
            )
        }

        composable("nova") {
            NovaOcorrenciaScreen(
                onSalvar = viewModel::salvar,
                onVoltar = { navController.popBackStack() }
            )
        }

        composable(
            route = "detalhe/{id}",
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) { entrada ->
            val id = entrada.arguments?.getLong("id") ?: 0L
            val ocorrencia by remember(id) { viewModel.observar(id) }.collectAsState(initial = null)
            DetalheScreen(
                ocorrencia = ocorrencia,
                onVoltar = { navController.popBackStack() },
                onApoiar = { viewModel.apoiar(id) },
                onSituacao = { nova -> viewModel.atualizarSituacao(id, nova) },
                onCompartilhar = { texto -> compartilharTexto(context, texto) }
            )
        }
    }
}
