package com.luisperez.application.dto

import kotlinx.serialization.Serializable

@Serializable
data class ArtistResponseDTO(
    val id: String,
    val name: String,
    val genre: String?,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
data class CreateArtistDTO(
    val name: String,
    val genre: String?
)

@Serializable
data class UpdateArtistDTO(
    val name: String?,
    val genre: String?
)