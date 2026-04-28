# ⚽ SoccerScore

Simulador de Placar de Futebol desenvolvido com Jetpack Compose e Navigation Compose.

## 📋 Informações do Projeto

| Item | Detalhe |
|------|---------|
| Aluno | sc3044122 |
| Pacote | br.edu.ifsp.scl.sc3044122.soccerscore |
| Min SDK | 26 (Android 8 / Oreo) |
| Kotlin | 2.2.0 |
| AGP | 9.0.1 |
| UI | Jetpack Compose + Navigation Compose |

## ⚙️ Funcionalidades

### Tela 1 — Configuração da Partida (`ConfiguracaoScreen`)
- Campos: Nome do Time A, Nome do Time B, Gols do Time A, Gols do Time B
- Validação completa dos campos
- `rememberSaveable` para preservar dados na rotação de tela
- Botão "Ver Resultado" navega para a Tela 2

### Tela 2 — Resumo da Partida (`ResumoScreen`)
- Exibe os dados informados
- Mostra o placar no formato `X x Y`
- Botão "Confirmar Resultado" → navega para Tela 3
- Botão "Editar" → retorna para Tela 1

### Tela 3 — Resultado Final (`ResultadoScreen`)
- Aplica a regra de negócio:
  - Time A > Time B → "Time A venceu!"
  - Time B > Time A → "Time B venceu!"
  - Empate → "Empate emocionante!"
- Botão "Novo Jogo" → volta para Tela 1 limpando a pilha

## 🗺️ Navegação

```
ConfiguracaoScreen
      ↓ Ver Resultado (passa timeA, timeB, golsA, golsB via rota)
ResumoScreen
      ↓ Confirmar        ↑ Editar (popBackStack)
ResultadoScreen
      ↓ Novo Jogo (popUpTo limpando a pilha)
ConfiguracaoScreen
```

## 🗂️ Estrutura

```
app/src/main/java/.../soccerscore/
├── MainActivity.kt              ← NavHost com as 3 rotas
└── ui/screens/
    ├── ConfiguracaoScreen.kt    ← Tela 1
    ├── ResumoScreen.kt          ← Tela 2
    └── ResultadoScreen.kt       ← Tela 3
```

## ✅ Requisitos atendidos

- [x] 3 telas com Navigation Compose
- [x] Passagem de parâmetros via rotas
- [x] rememberSaveable para rotação de tela
- [x] Validação de campos
- [x] Conversão String ↔ Int nas rotas
- [x] Código organizado em composables separados
- [x] Código comentado
- [x] minSdk 26
- [x] Kotlin 2.2 / AGP 9.0.1

## ▶️ Como Rodar

1. Abra o projeto no **Android Studio Panda** ou superior
2. Selecione um emulador ou dispositivo físico
3. Clique em **Run ▶️**
