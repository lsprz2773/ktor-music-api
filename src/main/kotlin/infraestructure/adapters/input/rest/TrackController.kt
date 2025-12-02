package com.luisperez.infraestructure.adapters.input.rest

import com.luisperez.application.dto.CreateTrackDTO
import com.luisperez.application.dto.UpdateTrackDTO
import com.luisperez.application.mappers.TrackMapper
import com.luisperez.domain.ports.input.TrackUseCases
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

fun Route.trackController(trackUseCases: TrackUseCases) {
    route("/tracks") {

        get {
            val tracks = trackUseCases.getAllTracks()
            val response = tracks.map { TrackMapper.toResponseDTO(it) }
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

            val track = trackUseCases.getTrackById(id)
            if (track != null) {
                call.respond(HttpStatusCode.OK, TrackMapper.toResponseDTO(track))
            } else {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Canción no encontrada"))
            }
        }

        post {
            try {
                val dto = call.receive<CreateTrackDTO>()
                val track = TrackMapper.toDomain(dto)
                val created = trackUseCases.createTrack(track)
                call.respond(HttpStatusCode.Created, TrackMapper.toResponseDTO(created))
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
            }
        }

        // PUT /tracks/{id} - Actualizar canción
        put("/{id}") {
            val id = call.parameters["id"]?.let {
                try { UUID.fromString(it) }
                catch (e: Exception) { null }
            } ?: return@put call.respond(
                HttpStatusCode.BadRequest,
                mapOf("error" to "ID inválido")
            )

            try {
                val dto = call.receive<UpdateTrackDTO>()
                val existing = trackUseCases.getTrackById(id)
                    ?: return@put call.respond(HttpStatusCode.NotFound, mapOf("error" to "Canción no encontrada"))

                val track = TrackMapper.toDomain(id, dto, existing)
                val updated = trackUseCases.updateTrack(id, track)

                if (updated != null) {
                    call.respond(HttpStatusCode.OK, TrackMapper.toResponseDTO(updated))
                } else {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Canción no encontrada"))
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

            val deleted = trackUseCases.deleteTrack(id)
            if (deleted) {
                call.respond(HttpStatusCode.OK, mapOf("message" to "Canción eliminada exitosamente"))
            } else {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Canción no encontrada"))
            }
        }
    }
}