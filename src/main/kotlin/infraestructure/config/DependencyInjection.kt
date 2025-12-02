package com.luisperez.infraestructure.config

import com.luisperez.domain.ports.input.AlbumUseCases
import com.luisperez.domain.ports.input.ArtistUseCases
import com.luisperez.domain.ports.input.TrackUseCases
import com.luisperez.domain.ports.output.AlbumRepository
import com.luisperez.domain.ports.output.ArtistRepository
import com.luisperez.domain.ports.output.TrackRepository
import com.luisperez.domain.services.AlbumService
import com.luisperez.domain.services.ArtistService
import com.luisperez.domain.services.TrackService
import com.luisperez.infraestructure.adapters.output.persistence.PGAlbumRepository
import com.luisperez.infraestructure.adapters.output.persistence.PGArtistRepository
import com.luisperez.infraestructure.adapters.output.persistence.PGTrackRepository

object DependencyInjection {
    private val artistRepository: ArtistRepository = PGArtistRepository()
    private val albumRepository: AlbumRepository = PGAlbumRepository()
    private val trackRepository: TrackRepository = PGTrackRepository()

    // Use Cases (Domain Services)
    val artistUseCases: ArtistUseCases = ArtistService(artistRepository)
    val albumUseCases: AlbumUseCases = AlbumService(artistRepository, albumRepository)
    val trackUseCases: TrackUseCases = TrackService(trackRepository, albumRepository)
}