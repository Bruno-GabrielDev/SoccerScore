package br.edu.ifsp.scl.sc3044122.soccerscore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

/**
 * Tela 3 — Resultado Final
 * Aplica a regra de negócio:
 *   Time A > Time B → "Time A venceu!"
 *   Time B > Time A → "Time B venceu!"
 *   Empate         → "Empate emocionante!"
 * Botão "Novo Jogo" limpa a pilha e volta para a Tela 1.
 */
@Composable
fun ResultadoScreen(
    navController: NavController,
    timeA: String,
    timeB: String,
    golsA: Int,
    golsB: Int
) {
    // Determina o resultado da partida
    val resultado = when {
        golsA > golsB -> "🏆 $timeA venceu!"
        golsB > golsA -> "🏆 $timeB venceu!"
        else          -> "🤝 Empate emocionante!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "⚽ Resultado Final",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Times e placar
        Text(
            text = "$timeA  vs  $timeB",
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "$golsA  x  $golsB",
            fontSize = 52.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Resultado
        Text(
            text = resultado,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Botão Novo Jogo → volta para Tela 1 limpando a pilha
        Button(
            onClick = {
                navController.navigate("configuracao") {
                    popUpTo("configuracao") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🔄 Novo Jogo")
        }
    }
}