package com.mariomanhique.serversentevents

import kotlinx.serialization.Serializable

@Serializable
data class Note(
    val id: Int = 0,
    val title: String = "",
    val content: String = ""
)
