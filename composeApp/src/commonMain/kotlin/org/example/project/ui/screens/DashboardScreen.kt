package org.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.data.model.Run
import org.example.project.data.repository.AgentRepository
import org.example.project.data.repository.BenchmarkRepository
import org.example.project.data.repository.RunRepository
import org.example.project.ui.components.*

@Composable
fun DashboardScreen() {
    val agentRepository = remember { AgentRepository() }
    val benchmarkRepository = remember { BenchmarkRepository() }
    val runRepository = remember { RunRepository() }

    var activeAgents by remember { mutableStateOf(0) }
    var totalBenchmarks by remember { mutableStateOf(0) }
    var completedRuns by remember { mutableStateOf(0) }
    var runningRuns by remember { mutableStateOf(0) }
    var recentRuns by remember { mutableStateOf<List<Run>>(emptyList()) }

    // Basic state management for loading data
    LaunchedEffect(Unit) {
        val agents = agentRepository.getAgents()
        activeAgents = agents.count { it.status == "active" }

        val benchmarks = benchmarkRepository.getBenchmarks()
        totalBenchmarks = benchmarks.size

        val runs = runRepository.getRuns()
        completedRuns = runs.count { it.status == "completed" }
        runningRuns = runs.count { it.status == "running" }
        recentRuns = runs.take(5)
    }

    val successByAgent = listOf(
        "GPT-4" to 92f,
        "Claude" to 88f,
        "Custom v2" to 85f,
        "Gemini" to 78f
    )

    val runsOverTime = listOf(
        "05/11" to 3,
        "06/11" to 5,
        "07/11" to 8,
        "08/11" to 6,
        "09/11" to 10,
        "10/11" to 7
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp) // Updated spacing to 24.dp
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header
        Column {
            Text(
                text = "Dashboard",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Visão geral da plataforma de benchmark",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Stats Grid
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard("Agentes Ativos", activeAgents.toString(), Modifier.weight(1f))
            StatCard("Benchmarks", totalBenchmarks.toString(), Modifier.weight(1f))
            StatCard("Execuções Concluídas", completedRuns.toString(), Modifier.weight(1f))
            StatCard("Em Execução", runningRuns.toString(), Modifier.weight(1f))
        }

        // Charts
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(modifier = Modifier.weight(1f).height(350.dp)) {
                CardHeader {
                    CardTitle("Taxa de Sucesso por Agente")
                }
                CardContent(modifier = Modifier.fillMaxSize()) {
                    BarChart(data = successByAgent)
                }
            }
            Card(modifier = Modifier.weight(1f).height(350.dp)) {
                CardHeader {
                    CardTitle("Execuções ao Longo do Tempo")
                }
                CardContent(modifier = Modifier.fillMaxSize()) {
                    LineChart(data = runsOverTime)
                }
            }
        }

        // Recent Runs
        Card {
            CardHeader {
                CardTitle("Execuções Recentes")
            }
            CardContent {
                if (recentRuns.isEmpty()) {
                    Text("Nenhuma execução recente.", modifier = Modifier.padding(8.dp))
                } else {
                    recentRuns.forEach { run ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(run.benchmarkName, style = MaterialTheme.typography.bodyLarge)
                                Text(run.agentName, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Progresso", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("${run.progress}%", style = MaterialTheme.typography.bodyMedium)
                                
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
                        }
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        CardContent {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
