package com.mariomanhique.serversentevents

import com.mariomanhique.serversentevents.Utils.URL
import io.ktor.client.plugins.sse.deserialize
import io.ktor.client.plugins.sse.sse
import io.ktor.http.HttpHeaders
import io.ktor.sse.TypedServerSentEvent
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer

class KtorNetwork {

    private val client = KtorClient.httpClient()

    fun getStream(): Flow<Note?> = callbackFlow {
            try {
                client.sse(
                    URL,
                    request = {
                        headers.append(HttpHeaders.Accept, "text/event-stream")
                    }, deserialize = { typeInfo, jsonString ->
                        val serializer = Json.serializersModule.serializer(typeInfo.kotlinType!!)
                        Json.decodeFromString(serializer, jsonString)!!
                    }) {
                    incoming.collect { event: TypedServerSentEvent<String> ->
                        val note: Note? = deserialize<Note>(event.data)
                        trySend(note)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
}