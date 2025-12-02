package com.luisperez.domain.services

import com.luisperez.domain.models.Album
import com.luisperez.domain.ports.input.AlbumUseCases
import com.luisperez.domain.ports.output.AlbumRepository
import com.luisperez.domain.ports.output.ArtistRepository
import java.util.UUID

class AlbumService(private val artistRepository: ArtistRepository, private val albumRepository: AlbumRepository):AlbumUseCases {
    override suspend fun getAllAlbums(): List<Album> {
        return albumRepository.findAll()
    }

    override suspend fun getAlbumById(id: UUID): Album? {
        return albumRepository.findById(id)
    }

    override suspend fun createAlbum(album: Album): Album {
        artistRepository.findById(album.artistId)
            ?: throw IllegalArgumentException("El artista no existe")
        return albumRepository.save(album)
    }

    override suspend fun updateAlbum(id: UUID, album: Album): Album? {
        val existing = albumRepository.findById(id) ?: return null
        return albumRepository.update(id, album)
    }

    override suspend fun deleteAlbum(id: UUID): Boolean {
        return albumRepository.delete(id)
    }

}