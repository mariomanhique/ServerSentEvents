package com.mariomanhique.serversentevents

import io.ktor.client.HttpClient
import io.ktor.client.engine.darwin.Darwin
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.sse.SSE
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import io.ktor.client.plugins.HttpTimeout
import kotlin.*

actual object KtorClient {
    actual fun httpClient(): HttpClient = HttpClient(Darwin) {
        install(ContentNegotiation){
            json(Json{
                prettyPrint = true
                ignoreUnknownKeys = true
            })
        }
        engine {
           configureRequest {
               setTimeoutInterval(Double.MAX_VALUE)
           }
        }
        install(SSE){
            showCommentEvents()
            showRetryEvents()
        }
        install(Logging)
        install(HttpTimeout){
            //requestTimeoutMillis = 0
        }
    }
}