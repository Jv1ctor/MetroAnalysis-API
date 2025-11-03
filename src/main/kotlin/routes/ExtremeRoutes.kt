package com.jv1ctor.routes

import Linear.Matrices.Matrix
import com.jv1ctor.dto.ClosureResolve
import com.jv1ctor.dto.ExtremeResolve
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import org.example.extremeElements.extremeElements
import org.example.relationClosures.reflectiveClosure
import org.example.relationFunctions.isReflective


fun Application.extremeRouter() {

    routing {
        route("/extremes"){
            post{
                try {
                    val dataMatrix = call.receive<ClosureResolve>()
                    val matrix = Matrix(dataMatrix.rows, dataMatrix.rows, dataMatrix.arr)

                    val extremes = extremeElements(matrix)

                    call.respond(HttpStatusCode.OK, mapOf("data" to ExtremeResolve(
                        maximals = extremes.maximals,
                        minimals = extremes.minimals,
                        maxs= extremes.maxs,
                        mins= extremes.mins
                    )))
                } catch (ex: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                }

            }
        }

    }
}