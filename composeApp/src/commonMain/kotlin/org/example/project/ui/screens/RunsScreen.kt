package org.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.data.model.Run
import org.example.project.data.repository.RunRepository
import org.example.project.ui.components.*

@Composable
fun RunsScreen() {
    val repository = remember { RunRepository() }
    var runs by remember { mutableStateOf<List<Run>>(emptyList()) }
    var search by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        runs = repository.getRuns()
    }

    val filteredRuns = runs.filter { run ->
        search.isEmpty() || run.benchmarkName.contains(search, ignoreCase = true) || run.agentName.contains(search, ignoreCase = true)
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
                text = "Execuções",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Histórico de execuções de benchmarks",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Search
        Input(
            value = search,
            onValueChange = { search = it },
            placeholder = "Buscar execuções...",
            modifier = Modifier.widthIn(max = 400.dp)
        )

        // Runs Table
        Card {
            CardContent(modifier = Modifier.padding(0.dp)) {
                Table {
                    TableHeader {
                        TableHeadCell("Status", weight = 0.8f)
                        TableHeadCell("Benchmark", weight = 1.5f)
                        TableHeadCell("Agente", weight = 1.2f)
                        TableHeadCell("Progresso", weight = 1f)
                        TableHeadCell("Iniciado em", weight = 1f)
                        TableHeadCell("Duração", weight = 0.8f)
                        TableHeadCell("Ações", weight = 0.5f)
                    }
                    filteredRuns.forEach { run ->
                        TableRow {
                            TableCell(weight = 0.8f) {
                                val badgeVariant = when(run.status) {
                                    "completed" -> BadgeVariant.Secondary
                                    "running" -> BadgeVariant.Default
                                    "failed" -> BadgeVariant.Destructive
                                    else -> BadgeVariant.Outline
                                }
                                val statusText = when(run.status) {
                                    "completed" -> "Concluído"
                                    "running" -> "Em execução"
                                    "failed" -> "Falhou"
                                    else -> "Pendente"
                                }
                                Badge(statusText, variant = badgeVariant)
                            }
                            TableCell(run.benchmarkName, weight = 1.5f)
                            TableCell(run.agentName, weight = 1.2f)
                            TableCell(weight = 1f) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    LinearProgressIndicator(
                                        progress = { run.progress / 100f },
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                    Text(
                                        "${run.progress}%",
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.align(Alignment.End)
                                    )
                                }
                            }
                            TableCell("Today, 10:30", weight = 1f) // Placeholder for date formatting
                            TableCell("45m", weight = 0.8f) // Placeholder for duration
                            TableCell(weight = 0.5f) {
                                Button(
                                    onClick = { /* View Details */ },
                                    variant = ButtonVariant.Ghost,
                                    modifier = Modifier.height(32.dp)
                                ) {
                                    Text("Ver")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
