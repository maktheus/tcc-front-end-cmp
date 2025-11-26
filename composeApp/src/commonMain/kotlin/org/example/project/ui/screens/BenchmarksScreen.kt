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
import org.example.project.data.model.Benchmark
import org.example.project.data.repository.BenchmarkRepository
import org.example.project.ui.components.*

@Composable
fun BenchmarksScreen() {
    val repository = remember { BenchmarkRepository() }
    var benchmarks by remember { mutableStateOf<List<Benchmark>>(emptyList()) }
    var search by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        benchmarks = repository.getBenchmarks()
    }

    val filteredBenchmarks = benchmarks.filter { benchmark ->
        search.isEmpty() || benchmark.name.contains(search, ignoreCase = true) || benchmark.description.contains(search, ignoreCase = true)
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
                    text = "Benchmarks",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Suites de testes para avaliação de agentes",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(onClick = { /* New Benchmark */ }) {
                Text("+") // Placeholder for Add
                Spacer(Modifier.width(8.dp))
                Text("Novo Benchmark")
            }
        }

        // Search
        Input(
            value = search,
            onValueChange = { search = it },
            placeholder = "Buscar benchmarks...",
            modifier = Modifier.widthIn(max = 400.dp)
        )

        // Benchmarks Grid
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 350.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredBenchmarks) { benchmark ->
                BenchmarkCard(benchmark)
            }
        }
    }
}

@Composable
fun BenchmarkCard(benchmark: Benchmark) {
    Card {
        CardHeader {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CardTitle(benchmark.name)
                Badge(
                    text = benchmark.domain,
                    variant = BadgeVariant.Secondary
                )
            }
        }
        CardContent {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                    text = benchmark.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    minLines = 2,
               
               \\     maxLines = 2
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Tasks", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(benchmark.tasksCount.toString(), style = MaterialTheme.typography.bodyLarge)
                    }
                    Column {
                        Text("Avg. Duration", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("5m 30s", style = MaterialTheme.typography.bodyLarge) // Placeholder
                    }
                    Column {
                        Text("Last Run", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("Today", style = MaterialTheme.typography.bodyLarge) // Placeholder
                    }
                }

                Button(
                    onClick = { /* Run Benchmark */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(">") // Placeholder for PlayArrow
                    Spacer(Modifier.width(8.dp))
                    Text("Executar Benchmark")
                }
            }
        }
    }
}
