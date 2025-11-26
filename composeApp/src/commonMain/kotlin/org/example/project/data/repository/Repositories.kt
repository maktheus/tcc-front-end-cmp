package org.example.project.data.repository

import org.example.project.data.model.*
import org.example.project.data.remote.*

class AgentRepository {
    private val service = AgentService()

    suspend fun getAgents(): List<Agent> {
        return try {
            service.getAgents()
        } catch (e: Exception) {
            println("Error fetching agents: ${e.message}")
            emptyList()
        }
    }

    suspend fun createAgent(agent: Agent): Agent? {
        return try {
            service.createAgent(agent)
        } catch (e: Exception) {
            println("Error creating agent: ${e.message}")
            null
        }
    }
}

class BenchmarkRepository {
    private val service = BenchmarkService()

    suspend fun getBenchmarks(): List<Benchmark> {
        return try {
            service.getBenchmarks()
        } catch (e: Exception) {
            println("Error fetching benchmarks: ${e.message}")
            emptyList()
        }
    }
}

class RunRepository {
    private val service = RunService()

    suspend fun getRuns(): List<Run> {
        return try {
            service.getRuns()
        } catch (e: Exception) {
            println("Error fetching runs: ${e.message}")
            emptyList()
        }
    }
}

class LeaderboardRepository {
    private val service = LeaderboardService()

    suspend fun getLeaderboard(): List<LeaderboardEntry> {
        return try {
            service.getLeaderboard()
        } catch (e: Exception) {
            println("Error fetching leaderboard: ${e.message}")
            emptyList()
        }
    }
}

class TraceRepository {
    private val service = TraceService()

    suspend fun getTraces(): List<Trace> {
        return try {
            service.getTraces()
        } catch (e: Exception) {
            println("Error fetching traces: ${e.message}")
            emptyList()
        }
    }
}
