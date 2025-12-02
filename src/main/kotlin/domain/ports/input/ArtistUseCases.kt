package com.luisperez.domain.ports.input

import com.luisperez.domain.models.Artist
import java.util.UUID

interface ArtistUseCases {
    suspend fun getAllArtists(): List<Artist>
    suspend fun getArtistById(id: UUID): Artist?
    suspend fun createArtist(artist: Artist): Artist
    suspend fun updateArtist(id: UUID, artist: Artist): Artist?
    suspend fun deleteArtist(id: UUID): Boolean
}