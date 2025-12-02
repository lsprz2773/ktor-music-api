package com.luisperez.infraestructure.adapters.input.rest

import com.luisperez.application.dto.CreateAlbumDTO
import com.luisperez.application.dto.UpdateAlbumDTO
import com.luisperez.application.mappers.AlbumMapper
import com.luisperez.domain.ports.input.AlbumUseCases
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

fun Route.albumController(albumUseCases: AlbumUseCases){
    route("/albums") {

        get {
            val albums = albumUseCases.getAllAlbums()
            val response = albums.map { AlbumMapper.toResponseDTO(it) }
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

            val album = albumUseCases.getAlbumById(id)
            if (album != null) {
                call.respond(HttpStatusCode.OK, AlbumMapper.toResponseDTO(album))
            } else {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Álbum no encontrado"))
            }
        }

        post {
            try {
                val dto = call.receive<CreateAlbumDTO>()
                val album = AlbumMapper.toDomain(dto)
                val created = albumUseCases.createAlbum(album)
                call.respond(HttpStatusCode.Created, AlbumMapper.toResponseDTO(created))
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
                val dto = call.receive<UpdateAlbumDTO>()
                val existing = albumUseCases.getAlbumById(id)
                    ?: return@put call.respond(HttpStatusCode.NotFound, mapOf("error" to "Álbum no encontrado"))

                val album = AlbumMapper.toDomain(id, dto, existing)
                val updated = albumUseCases.updateAlbum(id, album)

                if (updated != null) {
                    call.respond(HttpStatusCode.OK, AlbumMapper.toResponseDTO(updated))
                } else {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Álbum no encontrado"))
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

            val deleted = albumUseCases.deleteAlbum(id)
            if (deleted) {
                call.respond(HttpStatusCode.OK, mapOf("message" to "Álbum eliminado exitosamente"))
            } else {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Álbum no encontrado"))
            }
        }
    }
}