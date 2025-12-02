package com.luisperez.application.mappers

import com.luisperez.application.dto.AlbumResponseDTO
import com.luisperez.application.dto.CreateAlbumDTO
import com.luisperez.application.dto.UpdateAlbumDTO
import com.luisperez.domain.models.Album
import java.util.UUID

object AlbumMapper {

    fun toResponseDTO(album: Album): AlbumResponseDTO {
        return AlbumResponseDTO(
            id = album.id.toString(),
            title = album.title,
            releaseYear = album.releaseYear,
            artistId = album.artistId.toString(),
            createdAt = album.createdAt.toString(),
            updatedAt = album.updatedAt.toString()
        )
    }

    fun toDomain(dto: CreateAlbumDTO): Album {
        return Album(
            title = dto.title,
            releaseYear = dto.releaseYear,
            artistId = UUID.fromString(dto.artistId)
        )
    }

    fun toDomain(id: UUID, dto: UpdateAlbumDTO, existing: Album): Album {
        return Album(
            id = id,
            title = dto.title ?: existing.title,
            releaseYear = dto.releaseYear ?: existing.releaseYear,
            artistId = existing.artistId,
            createdAt = existing.createdAt,
            updatedAt = existing.updatedAt
        )
    }

}