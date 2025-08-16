package com.example.aplicao_em_aula

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column // Importação do Column
import androidx.compose.material3.Text
import com.example.aplicao_em_aula.ui.theme.AplicaçãoemAulaTheme

data class TodoItem(val titulo: String, val descricao: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tarefaList = listOf(
            TodoItem("Comprar Maçãs", "Compre 15 maçãs"),
            TodoItem("Limpar a Casa", "Arrume, varra e cuide do gato"),
            TodoItem("Conquistar Jerusalém", "Faça História")
        )

        setContent {
            AplicaçãoemAulaTheme {
                Column {
                    tarefaList.forEach {
                        Text(text = "* A atividade a fazer ${it.titulo}, tem como objetivo: ${it.descricao} para o quanto antes.")
                    }
                }
            }
        }
    }
}
