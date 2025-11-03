package com.jv1ctor

import Linear.Matrices.Matrix
import com.google.gson.Gson
import com.jv1ctor.dto.ClosureResolve
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.gson.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.relationClosures.reflectiveClosure
import org.example.relationClosures.symmetricalClosure
import org.example.relationClosures.transitiveClosure
import org.example.relationFunctions.isReflective
import org.example.relationFunctions.isSymmetrical

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respond(mapOf("ping" to "pong"))
        }
    }
}
