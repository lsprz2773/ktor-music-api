package com.luisperez.domain.ports.input

import com.luisperez.domain.models.Track
import java.util.UUID

interface TrackUseCases {
    suspend fun getAllTracks(): List<Track>
    suspend fun getTrackById(id: UUID): Track?
    suspend fun createTrack(track: Track): Track
    suspend fun updateTrack(id: UUID, track: Track): Track?
    suspend fun deleteTrack(id: UUID): Boolean
}