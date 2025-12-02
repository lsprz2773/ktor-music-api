package com.luisperez.domain.ports.input

import com.luisperez.domain.models.Album
import java.util.UUID

interface AlbumUseCases {
    suspend fun getAllAlbums(): List<Album>
    suspend fun getAlbumById(id: UUID): Album?
    suspend fun createAlbum(album: Album): Album
    suspend fun updateAlbum(id: UUID, album: Album): Album?
    suspend fun deleteAlbum(id: UUID): Boolean
}