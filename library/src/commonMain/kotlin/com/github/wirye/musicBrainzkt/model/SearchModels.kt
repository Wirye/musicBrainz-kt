package com.github.wirye.musicBrainzkt.model

data class SearchResult<T>(
    val total: Int,
    val offset: Int,
    val items: List<T>,
)