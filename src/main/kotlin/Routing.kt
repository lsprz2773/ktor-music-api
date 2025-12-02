package com.luisperez

import com.luisperez.infraestructure.adapters.input.rest.albumController
import com.luisperez.infraestructure.adapters.input.rest.artistController
import com.luisperez.infraestructure.adapters.input.rest.trackController
import com.luisperez.infraestructure.config.DependencyInjection
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.sql.Connection
import java.sql.DriverManager
import org.jetbrains.exposed.sql.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Music API")
        }

        artistController(DependencyInjection.artistUseCases)
        albumController(DependencyInjection.albumUseCases)
        trackController(DependencyInjection.trackUseCases)
    }
}
