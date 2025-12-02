package com.luisperez.domain.services

import com.luisperez.domain.models.Track
import com.luisperez.domain.ports.input.TrackUseCases
import com.luisperez.domain.ports.output.AlbumRepository
import com.luisperez.domain.ports.output.TrackRepository
import java.util.UUID

class TrackService(private val trackRepository: TrackRepository, private val albumRepository: AlbumRepository):TrackUseCases {
    override suspend fun getAllTracks(): List<Track> {
        return trackRepository.findAll()
    }

    override suspend fun getTrackById(id: UUID): Track? {
        return trackRepository.findById(id)
    }

    override suspend fun createTrack(track: Track): Track {
        albumRepository.findById(track.albumId)
            ?: throw IllegalArgumentException("El álbum no existe")
        return trackRepository.save(track)
    }

    override suspend fun updateTrack(id: UUID, track: Track): Track? {
        val existing = trackRepository.findById(id) ?: return null
        return trackRepository.update(id, track)
    }

    override suspend fun deleteTrack(id: UUID): Boolean {
        return trackRepository.delete(id)
    }
}