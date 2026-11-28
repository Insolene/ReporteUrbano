package com.example.reporteurbano

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.reporteurbano.data.AppDatabase
import com.example.reporteurbano.data.RoomOcorrenciaRepository
import com.example.reporteurbano.ui.ReporteUrbanoApp
import com.example.reporteurbano.ui.theme.ReporteUrbanoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repositorio = RoomOcorrenciaRepository(
            AppDatabase.obter(applicationContext).ocorrenciaDao()
        )
        setContent {
            ReporteUrbanoTheme {
                ReporteUrbanoApp(repositorio)
            }
        }
    }
}
