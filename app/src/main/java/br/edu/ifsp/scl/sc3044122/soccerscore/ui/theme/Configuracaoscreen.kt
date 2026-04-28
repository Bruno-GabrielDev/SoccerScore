package br.edu.ifsp.scl.sc3044122.soccerscore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

/**
 * Tela 1 — Configuração da Partida
 * Coleta nome dos times e gols via OutlinedTextField.
 * Usa rememberSaveable para preservar os dados na rotação de tela.
 * Valida os campos e navega para a Tela 2 via rota.
 */
@Composable
fun ConfiguracaoScreen(navController: NavController) {

    // rememberSaveable preserva os valores na rotação de tela (RNF)
    var timeA  by rememberSaveable { mutableStateOf("") }
    var timeB  by rememberSaveable { mutableStateOf("") }
    var golsA  by rememberSaveable { mutableStateOf("") }
    var golsB  by rememberSaveable { mutableStateOf("") }
    var erro   by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "⚽ SoccerScore",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Configuração da Partida",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Nome do Time A
        OutlinedTextField(
            value = timeA,
            onValueChange = { timeA = it; erro = "" },
            label = { Text("Nome do Time A") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Nome do Time B
        OutlinedTextField(
            value = timeB,
            onValueChange = { timeB = it; erro = "" },
            label = { Text("Nome do Time B") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Gols — lado a lado
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Gols do Time A
            OutlinedTextField(
                value = golsA,
                onValueChange = { golsA = it; erro = "" },
                label = { Text("Gols Time A") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            // Gols do Time B
            OutlinedTextField(
                value = golsB,
                onValueChange = { golsB = it; erro = "" },
                label = { Text("Gols Time B") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Exibe mensagem de erro se houver
        if (erro.isNotEmpty()) {
            Text(
                text = erro,
                color = MaterialTheme.colorScheme.error,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botão Ver Resultado
        Button(
            onClick = {
                erro = validar(timeA, timeB, golsA, golsB)
                if (erro.isEmpty()) {
                    // Navega para Tela 2 passando parâmetros na rota
                    navController.navigate(
                        "resumo/${timeA.trim()}/${timeB.trim()}/${golsA.toInt()}/${golsB.toInt()}"
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver Resultado ➡️")
        }
    }
}

/**
 * Valida os campos da Tela 1.
 * Retorna string de erro ou string vazia se tudo ok.
 */
private fun validar(timeA: String, timeB: String, golsA: String, golsB: String): String {
    if (timeA.isBlank() || timeB.isBlank()) return "Preencha os nomes dos times!"
    if (golsA.isBlank() || golsB.isBlank()) return "Preencha os gols dos times!"

    val ga = golsA.toIntOrNull()
    val gb = golsB.toIntOrNull()

    if (ga == null || ga < 0) return "Gols do Time A deve ser número inteiro ≥ 0!"
    if (gb == null || gb < 0) return "Gols do Time B deve ser número inteiro ≥ 0!"

    return ""
}