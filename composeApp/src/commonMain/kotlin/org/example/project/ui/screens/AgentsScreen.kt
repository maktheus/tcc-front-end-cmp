package org.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.data.model.Agent
import org.example.project.data.repository.AgentRepository
import org.example.project.ui.components.*

@Composable
fun AgentsScreen() {
    val repository = remember { AgentRepository() }
    var agents by remember { mutableStateOf<List<Agent>>(emptyList()) }
    var search by remember { mutableStateOf("") }
    var statusFilter by remember { mutableStateOf("all") }

    LaunchedEffect(Unit) {
        agents = repository.getAgents()
    }

    val filteredAgents = agents.filter { agent ->
        (search.isEmpty() || agent.name.contains(search, ignoreCase = true) || agent.provider.contains(search, ignoreCase = true)) &&
        (statusFilter == "all" || agent.status == statusFilter)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp), // Updated spacing
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Agentes",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Gerencie seus agentes de IA",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(onClick = { /* Open New Agent Dialog */ }) {
                Text("+") // Placeholder for Add
                Spacer(Modifier.width(8.dp))
                Text("Novo Agente")
            }
        }

        // Filters
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Input(
                value = search,
                onValueChange = { search = it },
                placeholder = "Buscar agentes...",
                modifier = Modifier.weight(1f)
            )
            // Placeholder for Select/Dropdown
            Button(
                onClick = { statusFilter = if (statusFilter == "all") "active" else "all" },
                variant = ButtonVariant.Outline
            ) {
                Text(if (statusFilter == "all") "Todos os Status" else "Ativos")
            }
        }

        // Agents Grid
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 300.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredAgents) { agent ->
                AgentCard(agent)
            }
        }
    }
}

@Composable
fun AgentCard(agent: Agent) {
    Card {
        CardHeader {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CardTitle(agent.name)
                Badge(
                    text = if (agent.status == "active") "Ativo" else "Inativo",
                    variant = if (agent.status == "active") BadgeVariant.Default else BadgeVariant.Secondary
                )
            }
        }
        CardContent {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text("Provider", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(agent.provider, style = MaterialTheme.typography.bodySmall)
                }
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text("Model", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("gpt-4", style = MaterialTheme.typography.bodySmall) // Placeholder as model is not in Agent struct yet
                }
                Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Text("Last Active", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("2 mins ago", style = MaterialTheme.typography.bodySmall) // Placeholder
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { /* Edit */ },
                        variant = ButtonVariant.Outline,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Editar")
                    }
                    Button(
                        onClick = { /* Test */ },
                        variant = ButtonVariant.Secondary,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Testar")
                    }
                }
            }
        }
    }
}
