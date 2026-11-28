package com.example.reporteurbano.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.reporteurbano.data.Situacao
import java.io.File

@Composable
fun FotoOuPlaceholder(fotoPath: String?, modifier: Modifier = Modifier) {
    if (fotoPath != null) {
        AsyncImage(
            model = File(fotoPath),
            contentDescription = "Foto da ocorrência",
            contentScale = ContentScale.Crop,
            modifier = modifier.clip(RoundedCornerShape(10.dp))
        )
    } else {
        Box(
            modifier = modifier
                .clip(RoundedCornerShape(10.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Text("Sem foto", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun Etiqueta(
    texto: String,
    fundo: Color = Color(0xFFECEAE3),
    conteudo: Color = Color(0xFF1B2430)
) {
    Surface(shape = RoundedCornerShape(12.dp), color = fundo, contentColor = conteudo) {
        Text(
            text = texto,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelMedium
        )
    }
}


fun coresDaSituacao(situacao: Situacao): Pair<Color, Color> = when (situacao) {
    Situacao.REGISTRADA -> Color(0xFFFFF1D0) to Color(0xFF7A4B00)
    Situacao.ENCAMINHADA -> Color(0xFFDCE9F7) to Color(0xFF123F6B)
    Situacao.RESOLVIDA -> Color(0xFFDDF1E2) to Color(0xFF1B5E32)
}
