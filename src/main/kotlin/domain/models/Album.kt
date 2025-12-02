package com.luisperez.domain.models

import java.time.Instant
import java.util.UUID

data class Album(
    val id: UUID? = null,
    val title: String,
    val releaseYear: Int,
    val artistId: UUID,
    val createdAt: Instant? = null,
    val updatedAt: Instant? = null
)