package com.luisperez.domain.services

import com.luisperez.domain.models.Artist
import com.luisperez.domain.ports.input.ArtistUseCases
import com.luisperez.domain.ports.output.ArtistRepository
import java.util.UUID

class ArtistService(private val artistRepository: ArtistRepository): ArtistUseCases {
    override suspend fun getAllArtists(): List<Artist> {
        return artistRepository.findAll()
    }

    override suspend fun getArtistById(id: UUID): Artist? {
        return artistRepository.findById(id)
    }

    override suspend fun createArtist(artist: Artist): Artist {
        return artistRepository.save(artist)
    }

    override suspend fun updateArtist(id: UUID, artist: Artist): Artist? {
        val existing = artistRepository.findById(id) ?: return null
        return artistRepository.update(id, artist)
    }

    override suspend fun deleteArtist(id: UUID): Boolean {
        return artistRepository.delete(id)
    }

}