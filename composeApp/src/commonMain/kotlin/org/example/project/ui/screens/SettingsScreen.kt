package org.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.ui.components.*

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header
        Column {
            Text(
                text = "Configurações",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Gerencie as configurações da plataforma",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Profile
        Card {
            CardHeader {
                CardTitle("Perfil")
            }
            CardContent {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Nome", style = MaterialTheme.typography.labelMedium)
                        Input(value = "Administrador", onValueChange = {})
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Email", style = MaterialTheme.typography.labelMedium)
                        Input(value = "admin@agentbench.com", onValueChange = {})
                    }
                }
            }
        }

        // Preferences
        Card {
            CardHeader {
                CardTitle("Preferências")
            }
            CardContent {
                Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    SettingToggle(
                        title = "Notificações por Email",
                        description = "Receba notificações quando execuções forem concluídas",
                        checked = true,
                        onCheckedChange = {}
                    )
                    SettingToggle(
                        title = "Tema Escuro",
                        description = "Ativar modo escuro da interface",
                        checked = false,
                        onCheckedChange = {}
                    )
                    SettingToggle(
                        title = "Auto-executar Benchmarks",
                        description = "Executar automaticamente novos benchmarks quando criados",
                        checked = false,
                        onCheckedChange = {}
                    )
                }
            }
        }

        // API
        Card {
            CardHeader {
                CardTitle("API")
            }
            CardContent {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("API Key", style = MaterialTheme.typography.labelMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Input(
                            value = "••••••••••••••••••••",
                            onValueChange = {},
                            modifier = Modifier.weight(1f)
                        )
                        Button(onClick = {}, variant = ButtonVariant.Outline) {
                            Text("Regenerar")
                        }
                    }
                    Text(
                        text = "Use esta chave para acessar a API do AgentBench",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Danger Zone
        Card {
            CardHeader {
                CardTitle("Zona de Perigo")
            }
            CardContent {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Limpar Dados", style = MaterialTheme.typography.labelMedium)
                        Text(
                            text = "Remove todas as execuções e traces, mantendo agentes e benchmarks",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = {},
                            variant = ButtonVariant.Outline,
                            // Ideally style this red, but using default outline for now with red text if possible or just standard
                        ) {
                            Text("Limpar Execuções", color = MaterialTheme.colorScheme.error)
                        }
                    }
                    
                    HorizontalDivider()

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Resetar Plataforma", style = MaterialTheme.typography.labelMedium)
                        Text(
                            text = "Remove todos os dados da plataforma. Esta ação não pode ser desfeita.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = {},
                            variant = ButtonVariant.Outline
                        ) {
                            Text("Resetar Tudo", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }

        // Actions
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {}) {
                Text("Salvar Configurações")
            }
            Button(onClick = {}, variant = ButtonVariant.Outline) {
                Text("Cancelar")
            }
        }
    }
}

@Composable
fun SettingToggle(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 16.dp)) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            Text(
                description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
