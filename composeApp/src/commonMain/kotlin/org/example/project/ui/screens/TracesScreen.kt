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
import org.example.project.data.model.Trace
import org.example.project.data.repository.TraceRepository
import org.example.project.ui.components.*

@Composable
fun TracesScreen() {
    val repository = remember { TraceRepository() }
    var traces by remember { mutableStateOf<List<Trace>>(emptyList()) }
    var search by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        traces = repository.getTraces()
    }
    
    val filteredTraces = traces.filter { trace ->
        trace.taskName.contains(search, ignoreCase = true) ||
        trace.runId.contains(search, ignoreCase = true)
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
                text = "Traces",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Histórico detalhado de interações dos agentes",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Search
        Input(
            value = search,
            onValueChange = { search = it },
            placeholder = "Buscar traces...",
            modifier = Modifier.widthIn(max = 400.dp)
        )

        // Traces Table
        Card {
            CardContent(modifier = Modifier.padding(0.dp)) {
                if (filteredTraces.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Nenhum trace encontrado.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Table {
                        TableHeader {
                            TableHeadCell("ID", weight = 0.5f)
                            TableHeadCell("Run ID", weight = 0.5f)
                            TableHeadCell("Tarefa", weight = 1.5f)
                            TableHeadCell("Status", weight = 0.8f)
                            TableHeadCell("Turnos", weight = 0.5f)
                            TableHeadCell("Custo", weight = 0.5f)
                            TableHeadCell("Latência", weight = 0.5f)
                            TableHeadCell("Ações", weight = 0.5f)
                        }
                        filteredTraces.forEach { trace ->
                            TableRow(onClick = { /* Navigate to trace details */ }) {
                                TableCell(trace.id, weight = 0.5f)
                                TableCell(trace.runId, weight = 0.5f)
                                TableCell(trace.taskName, weight = 1.5f)
                                TableCell(weight = 0.8f) {
                                    Badge(
                                        text = if (trace.success) "Sucesso" else "Falha",
                                        variant = if (trace.success) BadgeVariant.Secondary else BadgeVariant.Destructive
                                    )
                                }
                                TableCell(trace.turns.toString(), weight = 0.5f)
                                TableCell("$${trace.cost}", weight = 0.5f)
                                TableCell("${trace.latency}s", weight = 0.5f)
                                TableCell(weight = 0.5f) {
                                    Button(
                                        onClick = { /* View details */ },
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
}
