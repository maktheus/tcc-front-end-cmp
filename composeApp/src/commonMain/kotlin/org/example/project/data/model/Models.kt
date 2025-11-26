package org.example.project.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Agent(
    val id: String,
    val name: String,
    val provider: String,
    val endpoint: String,
    val authType: String,
    val headers: Map<String, String> = emptyMap(),
    val createdAt: String, // Using String for simplicity in mock, ideally Instant/LocalDate
    val status: String
)

@Serializable
data class Benchmark(
    val id: String,
    val name: String,
    val description: String,
    val domain: String,
    val tasksCount: Int,
    val tasks: List<Task> = emptyList(),
    val createdAt: String
)

@Serializable
data class Task(
    val id: String,
    val prompt: String,
    val expectedTool: String? = null,
    val constraints: List<String> = emptyList(),
    val maxTurns: Int? = null
)

@Serializable
data class Run(
    val id: String,
    val benchmarkId: String,
    val benchmarkName: String,
    val agentId: String,
    val agentName: String,
    val status: String, // completed, running, pending, failed
    val startedAt: String,
    val completedAt: String? = null,
    val progress: Int,
    val successRate: Int? = null,
    val toolCorrectness: Int? = null,
    val violations: Int? = null,
    val avgTurns: Double? = null,
    val totalCost: Double? = null,
    val avgLatency: Double? = null
)

@Serializable
data class LeaderboardEntry(
    val rank: Int,
    val agentId: String,
    val agentName: String,
    val successRate: Int,
    val toolCorrectness: Int,
    val violations: Int,
    val avgTurns: Double,
    val totalCost: Double,
    val avgLatency: Double,
    val benchmarkId: String
)

@Serializable
data class Trace(
    val id: String,
    val runId: String,
    val taskId: String,
    val taskName: String,
    val messages: List<TraceMessage>,
    val success: Boolean,
    val turns: Int,
    val cost: Double,
    val latency: Double
)

@Serializable
data class TraceMessage(
    val id: String,
    val type: String, // user, agent, tool
    val content: String,
    val timestamp: String,
    val toolName: String? = null,
    val parameters: Map<String, String>? = null, // Simplified for mock
    val result: Map<String, String>? = null // Simplified for mock
)
