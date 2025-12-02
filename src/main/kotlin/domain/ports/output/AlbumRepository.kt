package com.luisperez.domain.ports.output

import com.luisperez.domain.models.Album
import java.util.UUID

interface AlbumRepository {
    suspend fun findAll(): List<Album>
    suspend fun findById(id: UUID): Album?
    suspend fun save(album: Album): Album
    suspend fun update(id: UUID, album: Album): Album?
    suspend fun delete(id: UUID): Boolean
}