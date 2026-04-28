package br.edu.ifsp.scl.sc3044122.soccerscore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.edu.ifsp.scl.sc3044122.soccerscore.ui.screens.ConfiguracaoScreen
import br.edu.ifsp.scl.sc3044122.soccerscore.ui.screens.ResumoScreen
import br.edu.ifsp.scl.sc3044122.soccerscore.ui.screens.ResultadoScreen

/**
 * Activity principal — ponto de entrada do app.
 * Configura o NavController e define as rotas de navegação.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    // Controlador de navegação
                    val navController = rememberNavController()

                    // Grafo de navegação com 3 telas
                    NavHost(
                        navController = navController,
                        startDestination = "configuracao"
                    ) {
                        // Tela 1 — Configuração da Partida
                        composable("configuracao") {
                            ConfiguracaoScreen(navController = navController)
                        }

                        // Tela 2 — Resumo da Partida
                        // Recebe os 4 parâmetros via rota
                        composable(
                            route = "resumo/{timeA}/{timeB}/{golsA}/{golsB}",
                            arguments = listOf(
                                navArgument("timeA")  { type = NavType.StringType },
                                navArgument("timeB")  { type = NavType.StringType },
                                navArgument("golsA")  { type = NavType.IntType },
                                navArgument("golsB")  { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val timeA = backStackEntry.arguments?.getString("timeA") ?: ""
                            val timeB = backStackEntry.arguments?.getString("timeB") ?: ""
                            val golsA = backStackEntry.arguments?.getInt("golsA") ?: 0
                            val golsB = backStackEntry.arguments?.getInt("golsB") ?: 0
                            ResumoScreen(
                                navController = navController,
                                timeA = timeA,
                                timeB = timeB,
                                golsA = golsA,
                                golsB = golsB
                            )
                        }

                        // Tela 3 — Resultado Final
                        composable(
                            route = "resultado/{timeA}/{timeB}/{golsA}/{golsB}",
                            arguments = listOf(
                                navArgument("timeA")  { type = NavType.StringType },
                                navArgument("timeB")  { type = NavType.StringType },
                                navArgument("golsA")  { type = NavType.IntType },
                                navArgument("golsB")  { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val timeA = backStackEntry.arguments?.getString("timeA") ?: ""
                            val timeB = backStackEntry.arguments?.getString("timeB") ?: ""
                            val golsA = backStackEntry.arguments?.getInt("golsA") ?: 0
                            val golsB = backStackEntry.arguments?.getInt("golsB") ?: 0
                            ResultadoScreen(
                                navController = navController,
                                timeA = timeA,
                                timeB = timeB,
                                golsA = golsA,
                                golsB = golsB
                            )
                        }
                    }
                }
            }
        }
    }
}