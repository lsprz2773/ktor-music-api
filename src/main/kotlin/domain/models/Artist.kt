package com.luisperez.domain.models

import java.time.Instant
import java.util.UUID

data class Artist(
    val id: UUID? = null,
    val name: String,
    val genre: String?,
    val createdAt: Instant? = null,
    val updatedAt: Instant? = null
)