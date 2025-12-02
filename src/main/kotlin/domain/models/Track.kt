package com.luisperez.domain.models

import java.time.Instant
import java.util.UUID

data class Track(
    val id: UUID? = null,
    val title: String,
    val duration: Int,
    val albumId: UUID,
    val createdAt: Instant? = null,
    val updatedAt: Instant? = null
)