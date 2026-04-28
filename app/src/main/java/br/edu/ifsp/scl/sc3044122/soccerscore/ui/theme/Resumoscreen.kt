package br.edu.ifsp.scl.sc3044122.soccerscore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

/**
 * Tela 2 — Resumo da Partida
 * Exibe os dados informados na Tela 1.
 * Botão "Confirmar" navega para a Tela 3.
 * Botão "Editar" retorna para a Tela 1.
 */
@Composable
fun ResumoScreen(
    navController: NavController,
    timeA: String,
    timeB: String,
    golsA: Int,
    golsB: Int
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "📋 Resumo da Partida",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Times
        Text(
            text = "$timeA  vs  $timeB",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Placar
        Text(
            text = "$golsA  x  $golsB",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "${timeA.trim()}  ${" ".repeat(6)}  ${timeB.trim()}",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Botão Confirmar Resultado → Tela 3
        Button(
            onClick = {
                navController.navigate("resultado/$timeA/$timeB/$golsA/$golsB")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("✅ Confirmar Resultado")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Botão Editar → volta para Tela 1
        OutlinedButton(
            onClick = {
                // popUpTo remove a Tela 2 da pilha e volta para Tela 1
                navController.popBackStack("configuracao", inclusive = false)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("✏️ Editar")
        }
    }
}