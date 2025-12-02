package com.luisperez.infraestructure.adapters.input.rest

import com.luisperez.application.dto.CreateArtistDTO
import com.luisperez.application.dto.UpdateArtistDTO
import com.luisperez.application.mappers.ArtistMapper
import com.luisperez.domain.ports.input.ArtistUseCases
import com.luisperez.infraestructure.database.tables.ArtistTable.id
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route
import java.util.UUID

fun Route.artistController(artistUseCases: ArtistUseCases) {
    route("/artists") {

        get {
            val artists = artistUseCases.getAllArtists()
            val response = artists.map { ArtistMapper.toResponseDTO(it) }
            call.respond(HttpStatusCode.OK, response)
        }

        get("/{id}") {
            val id = call.parameters["id"]?.let {
                try { UUID.fromString(it) }
                catch (e: Exception) { null }
            } ?: return@get call.respond(
                HttpStatusCode.BadRequest,
                mapOf("error" to "ID inválido")
            )

            val artist = artistUseCases.getArtistById(id)
            if (artist != null) {
                call.respond(HttpStatusCode.OK, ArtistMapper.toResponseDTO(artist))
            } else {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Artista no encontrado"))
            }
        }

        post {
            try {
                val dto = call.receive<CreateArtistDTO>()
                val artist = ArtistMapper.toDomain(dto)
                val created = artistUseCases.createArtist(artist)
                call.respond(HttpStatusCode.Created, ArtistMapper.toResponseDTO(created))
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
            }
        }

        put("/{id}") {
            val id = call.parameters["id"]?.let {
                try { UUID.fromString(it) }
                catch (e: Exception) { null }
            } ?: return@put call.respond(
                HttpStatusCode.BadRequest,
                mapOf("error" to "ID inválido")
            )

            try {
                val dto = call.receive<UpdateArtistDTO>()
                val existing = artistUseCases.getArtistById(id)
                    ?: return@put call.respond(HttpStatusCode.NotFound, mapOf("error" to "Artista no encontrado"))

                val artist = ArtistMapper.toDomain(id, dto, existing)
                val updated = artistUseCases.updateArtist(id, artist)

                if (updated != null) {
                    call.respond(HttpStatusCode.OK, ArtistMapper.toResponseDTO(updated))
                } else {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Artista no encontrado"))
                }
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.let {
                try { UUID.fromString(it) }
                catch (e: Exception) { null }
            } ?: return@delete call.respond(
                HttpStatusCode.BadRequest,
                mapOf("error" to "ID inválido")
            )

            val deleted = artistUseCases.deleteArtist(id)
            if (deleted) {
                call.respond(HttpStatusCode.OK, mapOf("message" to "Artista eliminado exitosamente"))
            } else {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Artista no encontrado"))
            }
        }
    }
}