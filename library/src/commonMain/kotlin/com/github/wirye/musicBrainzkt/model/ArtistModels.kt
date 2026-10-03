package com.github.wirye.musicBrainzkt.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Artist(
    val id: String,
    val name: String,
    val score: Int? = null,
    val type: String? = null,
    @SerialName("sort-name") val sortName: String? = null,
    val country: String? = null,
    val area: MbArea? = null,
    @SerialName("begin-area") val beginArea: MbArea? = null,
    val disambiguation: String? = null,
    @SerialName("life-span") val lifeSpan: MbLifeSpan? = null,
    val aliases: List<MbAlias>? = null,
    val tags: List<MbTag>? = null,
)

@Serializable
data class MbArea(
    val id: String? = null,
    val name: String? = null,
    @SerialName("sort-name") val sortName: String? = null,
)

@Serializable
data class MbLifeSpan(
    val begin: String? = null,
    val end: String? = null,
    val ended: Boolean? = null,
)

@Serializable
data class MbAlias(
    val name: String? = null,
    @SerialName("sort-name") val sortName: String? = null,
    val locale: String? = null,
    val type: String? = null,
    val primary: Boolean? = null,
)

@Serializable
data class MbTag(
    val name: String,
    val count: Int? = null,
)

@Serializable
internal data class ArtistSearchResponse(
    val count: Int,
    val offset: Int,
    val artists: List<Artist>,
)
