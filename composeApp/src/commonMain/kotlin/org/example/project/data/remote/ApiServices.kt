package org.example.project.data.remote

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.example.project.data.model.*

class AgentService {
    private val client = KtorClient.client

    suspend fun getAgents(): List<Agent> {
        return client.get("/agents").body()
    }

    suspend fun createAgent(agent: Agent): Agent {
        return client.post("/agents") {
            contentType(ContentType.Application.Json)
            setBody(agent)
        }.body()
    }
}

class BenchmarkService {
    private val client = KtorClient.client

    suspend fun getBenchmarks(): List<Benchmark> {
        return client.get("/benchmarks").body()
    }
}

class RunService {
    private val client = KtorClient.client

    suspend fun getRuns(): List<Run> {
        return client.get("/submissions").body()
    }
}

class LeaderboardService {
    private val client = KtorClient.client

    suspend fun getLeaderboard(): List<LeaderboardEntry> {
        return client.get("/leaderboard").body()
    }
}

class TraceService {
    private val client = KtorClient.client

    suspend fun getTraces(): List<Trace> {
        return client.get("/traces").body()
    }
}
