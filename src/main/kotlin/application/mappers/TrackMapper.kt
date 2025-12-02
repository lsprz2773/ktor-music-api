package com.luisperez.application.mappers

import com.luisperez.application.dto.CreateTrackDTO
import com.luisperez.application.dto.TrackResponseDTO
import com.luisperez.application.dto.UpdateTrackDTO
import com.luisperez.domain.models.Track
import java.util.UUID

object TrackMapper {

    fun toResponseDTO(track: Track): TrackResponseDTO {
        return TrackResponseDTO(
            id = track.id.toString(),
            title = track.title,
            duration = track.duration,
            albumId = track.albumId.toString(),
            createdAt = track.createdAt.toString(),
            updatedAt = track.updatedAt.toString()
        )
    }

    fun toDomain(dto: CreateTrackDTO): Track {
        return Track(
            title = dto.title,
            duration = dto.duration,
            albumId = UUID.fromString(dto.albumId)
        )
    }

    fun toDomain(id: UUID, dto: UpdateTrackDTO, existing: Track): Track {
        return Track(
            id = id,
            title = dto.title ?: existing.title,
            duration = dto.duration ?: existing.duration,
            albumId = existing.albumId,
            createdAt = existing.createdAt,
            updatedAt = existing.updatedAt
        )
    }

}