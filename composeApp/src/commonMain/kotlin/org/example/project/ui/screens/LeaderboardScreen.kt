package org.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.data.model.LeaderboardEntry
import org.example.project.data.repository.LeaderboardRepository
import org.example.project.ui.components.*

@Composable
fun LeaderboardScreen() {
    val repository = remember { LeaderboardRepository() }
    var leaderboard by remember { mutableStateOf<List<LeaderboardEntry>>(emptyList()) }

    LaunchedEffect(Unit) {
        leaderboard = repository.getLeaderboard()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp) // Updated spacing
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header
        Column {
            Text(
                text = "Leaderboard",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Ranking de performance dos agentes",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Leaderboard Table
        Card {
            CardContent(modifier = Modifier.padding(0.dp)) {
                Table {
                    TableHeader {
                        TableHeadCell("Rank", weight = 0.5f)
                        TableHeadCell("Agente", weight = 1.5f)
                        TableHeadCell("Taxa de Sucesso", weight = 1f)
                        TableHeadCell("Corretude (Tools)", weight = 1f)
                        TableHeadCell("Violações", weight = 0.8f)
                        TableHeadCell("Turnos (Méd)", weight = 0.8f)
                        TableHeadCell("Custo Total", weight = 0.8f)
                        TableHeadCell("Latência (s)", weight = 0.8f)
                    }
                    leaderboard.forEach { entry ->
                        TableRow {
                            TableCell(weight = 0.5f) {
                                val rankColor = when(entry.rank) {
                                    1 -> BadgeVariant.Default // Gold-ish ideally
                                    2 -> BadgeVariant.Secondary // Silver
                                    3 -> BadgeVariant.Outline // Bronze
                                    else -> BadgeVariant.Outline
                                }
                                Badge("#${entry.rank}", variant = rankColor)
                            }
                            TableCell(entry.agentName, weight = 1.5f)
                            TableCell("${entry.successRate}%", weight = 1f)
                            TableCell("${entry.toolCorrectness}%", weight = 1f)
                            TableCell(entry.violations.toString(), weight = 0.8f)
                            TableCell(entry.avgTurns.toString(), weight = 0.8f)
                            TableCell("$${entry.totalCost}", weight = 0.8f)
                            TableCell(entry.avgLatency.toString(), weight = 0.8f)
                        }
                    }
                }
            }
        }
    }
}
