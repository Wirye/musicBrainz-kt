package com.github.wirye.musicBrainzkt.api

import com.github.wirye.musicBrainzkt.exception.MusicBrainzException
import com.github.wirye.musicBrainzkt.model.Artist
import com.github.wirye.musicBrainzkt.model.ArtistSearchResponse
import com.github.wirye.musicBrainzkt.model.Recording
import com.github.wirye.musicBrainzkt.model.RecordingsSearchResponse
import com.github.wirye.musicBrainzkt.model.SearchResult
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.HttpStatusCode

class SearchApi(
    private val httpClient: HttpClient
) {
    suspend fun searchArtists(
        query: String,
        limit: Int? = null,
    ): Result<SearchResult<Artist>> = runCatching {
        val result =
            httpClient.get("https://musicbrainz.org/ws/2/artist") {
                parameter("query", query)
                parameter("fmt", "json")
                limit?.let { parameter("limit", it) }
            }

        when (result.status) {
            HttpStatusCode.OK -> {
                val response = result.body<ArtistSearchResponse>()
                SearchResult(response.count, response.offset, response.artists)
            }

            HttpStatusCode.BadRequest -> throw MusicBrainzException.ValidationErrorException()
            HttpStatusCode.ServiceUnavailable -> throw MusicBrainzException.ServerErrorException(result.status.value)
            else -> throw MusicBrainzException.ServerErrorException(result.status.value)
        }
    }

    suspend fun searchRecordings(
        title: String,
        artist: String? = null,
        limit: Int? = null,
    ): Result<SearchResult<Recording>> = runCatching {
        val query = buildString {
            append("recording:\"${title.escapeLucene()}\"")
            if (!artist.isNullOrBlank()) {
                append(" AND artist:\"${artist.escapeLucene()}\"")
            }
        }

        val result =
            httpClient.get("https://musicbrainz.org/ws/2/recording") {
                parameter("query", query)
                parameter("fmt", "json")
                limit?.let { parameter("limit", it) }
            }

        when (result.status) {
            HttpStatusCode.OK -> {
                val response = result.body<RecordingsSearchResponse>()
                SearchResult(response.count, response.offset, response.recordings)
            }

            HttpStatusCode.BadRequest -> throw MusicBrainzException.ValidationErrorException()
            HttpStatusCode.ServiceUnavailable -> throw MusicBrainzException.ServerErrorException(result.status.value)
            else -> throw MusicBrainzException.ServerErrorException(result.status.value)
        }
    }

    private fun String.escapeLucene(): String =
        replace("\\", "\\\\").replace("\"", "\\\"")
}
