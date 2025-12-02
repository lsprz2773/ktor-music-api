package com.luisperez.domain.ports.output

import com.luisperez.domain.models.Artist
import java.util.UUID

interface ArtistRepository {
    suspend fun findAll(): List<Artist>
    suspend fun findById(id: UUID): Artist?
    suspend fun save(artist: Artist): Artist
    suspend fun update(id: UUID, artist: Artist): Artist?
    suspend fun delete(id: UUID): Boolean
}