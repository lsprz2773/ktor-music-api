package com.luisperez.domain.ports.output

import com.luisperez.domain.models.Track
import java.util.UUID

interface TrackRepository {
    suspend fun findAll(): List<Track>
    suspend fun findById(id: UUID): Track?
    suspend fun save(track: Track): Track
    suspend fun update(id: UUID, track: Track): Track?
    suspend fun delete(id: UUID): Boolean
}