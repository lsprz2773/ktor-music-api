package com.luisperez.application.mappers

import com.luisperez.application.dto.ArtistResponseDTO
import com.luisperez.application.dto.CreateArtistDTO
import com.luisperez.application.dto.UpdateArtistDTO
import com.luisperez.domain.models.Artist
import java.util.UUID

object ArtistMapper {

    fun toResponseDTO(artist: Artist): ArtistResponseDTO {
        return ArtistResponseDTO(
            id = artist.id.toString(),
            name = artist.name,
            genre = artist.genre,
            createdAt = artist.createdAt.toString(),
            updatedAt = artist.updatedAt.toString(),
        )
    }

    fun toDomain(dto: CreateArtistDTO):Artist{
        return Artist(
            name = dto.name,
            genre = dto.genre,
        )
    }

    fun toDomain(id: UUID, dto: UpdateArtistDTO, existing: Artist):Artist{
        return Artist(
            id = id,
            name = dto.name ?: existing.name,
            genre = dto.genre ?: existing.genre,
            createdAt = existing.createdAt,
            updatedAt = existing.updatedAt,
        )
    }
}