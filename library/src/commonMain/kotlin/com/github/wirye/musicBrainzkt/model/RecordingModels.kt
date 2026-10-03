package com.github.wirye.musicBrainzkt.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Recording(
    val id: String,
    val score: Int? = null,
    val title: String? = null,
    val length: Long? = null,
    val video: Boolean? = null,
    val disambiguation: String? = null,
    @SerialName("artist-credit") val artistCredit: List<ArtistCreditObject>? = null,
    @SerialName("artist-credit-id") val artistCreditId: String? = null,
    @SerialName("first-release-date") val firstReleaseDate: String? = null,
    val releases: List<Release>? = null,
    val aliases: List<MbAlias>? = null,
    val tags: List<MbTag>? = null,
    val isrcs: List<String>? = null,
)

@Serializable
data class ArtistCreditObject(
    val name: String? = null,
    val joinphrase: String? = null,
    val artist: ArtistCredits,
)

@Serializable
data class ArtistCredits(
    val id: String,
    val name: String? = null,
    @SerialName("sort-name") val sortName: String? = null,
)

@Serializable
data class Release(
    val id: String,
    val title: String? = null,
    val status: String? = null,
    @SerialName("status-id") val statusId: String? = null,
    @SerialName("artist-credit") val artistCredit: List<ArtistCreditObject>? = null,
    @SerialName("artist-credit-id") val artistCreditId: String? = null,
    @SerialName("release-group") val releaseGroup: ReleaseGroupCredits? = null,
    val date: String? = null,
    val country: String? = null,
    @SerialName("release-events") val releaseEvents: List<ReleaseEvent>? = null,
    @SerialName("track-count") val trackCount: Int? = null,
    val media: List<MediaObject>? = null,
)

@Serializable
data class ReleaseGroupCredits(
    val id: String,
    @SerialName("primary-type") val primaryType: String? = null,
    @SerialName("secondary-types") val secondaryTypes: List<String>? = null,
)

@Serializable
data class ReleaseEvent(
    val date: String? = null,
    val area: ReleaseEventArea? = null,
)

@Serializable
data class ReleaseEventArea(
    val id: String? = null,
    val name: String? = null,
    @SerialName("sort-name") val sortName: String? = null,
    @SerialName("iso-3166-1-codes") val iso31661Codes: List<String>? = null,
)

@Serializable
data class MediaObject(
    val position: Int? = null,
    val format: String? = null,
    @SerialName("track") val tracks: List<MediaTrack>? = null,
    @SerialName("track-count") val trackCount: Int? = null,
    @SerialName("track-offset") val trackOffset: Int? = null,
)

@Serializable
data class MediaTrack(
    val id: String? = null,
    val number: String? = null,
    val title: String? = null,
    val length: Long? = null,
)

@Serializable
internal data class RecordingsSearchResponse(
    val count: Int,
    val offset: Int,
    val recordings: List<Recording>,
)
