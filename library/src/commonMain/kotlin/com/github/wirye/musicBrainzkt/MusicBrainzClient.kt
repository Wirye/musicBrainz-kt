package com.github.wirye.musicBrainzkt

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class MusicBrainzClient(
    customHttpClient: HttpClient? = null,
    tokenProvider: (suspend () -> String)? = null
) {
    private val httpClient: HttpClient = customHttpClient ?: HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }
}