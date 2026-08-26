package com.mariomanhique.serversentevents

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.sse.SSE
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

actual object KtorClient {
    actual fun httpClient(): HttpClient = HttpClient(OkHttp) {
        install(ContentNegotiation){
            json(Json{
                prettyPrint = true
                ignoreUnknownKeys = true
            })
        }

        engine {
            config {
                readTimeout(0, java.util.concurrent.TimeUnit.MILLISECONDS)   // 🔁 disables read timeout (required for SSE)
                writeTimeout(0, java.util.concurrent.TimeUnit.MILLISECONDS)  // optional
                connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
            }
        }
        install(SSE){
            showCommentEvents()
            showRetryEvents()
        }
        install(Logging)

        install(HttpTimeout){
            requestTimeoutMillis = 60 * 60 * 1000L // 1 hour
            socketTimeoutMillis = 60 * 60 * 1000L
            connectTimeoutMillis = 30_000
        }
    }
}