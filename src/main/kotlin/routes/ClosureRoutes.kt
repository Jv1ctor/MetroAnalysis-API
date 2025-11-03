package com.jv1ctor.routes

import Linear.Matrices.Matrix
import com.jv1ctor.dto.ClosureResolve
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import org.example.relationClosures.reflectiveClosure
import org.example.relationClosures.symmetricalClosure
import org.example.relationClosures.transitiveClosure
import org.example.relationFunctions.isReflective
import org.example.relationFunctions.isSymmetrical


fun Application.closureRouter() {
    routing {
        route("/closures"){

            post("/reflective"){
                try {
                    val dataMatrix = call.receive<ClosureResolve>()
                    val matrix = Matrix(dataMatrix.rows, dataMatrix.rows, dataMatrix.arr)

                    val isReflective = isReflective(matrix)

                    if(isReflective){
                        call.respond(HttpStatusCode.OK, mapOf("data" to null))
                        return@post
                    }

                    val closureReflective = reflectiveClosure(matrix)

                    call.respond(HttpStatusCode.OK, mapOf("data" to ClosureResolve(
                        closureReflective.rows,
                        closureReflective.columns,
                        closureReflective.elements
                    )))
                } catch (ex: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }

            post("/symmitric"){
                try {
                    val dataMatrix = call.receive<ClosureResolve>()
                    val matrix = Matrix(dataMatrix.rows, dataMatrix.rows, dataMatrix.arr)

                    val isSymmetrical = isSymmetrical(matrix)

                    if(isSymmetrical){
                        call.respond(HttpStatusCode.OK, mapOf("data" to null))
                        return@post
                    }

                    val closure = symmetricalClosure(matrix)

                    call.respond(HttpStatusCode.OK, mapOf("data" to ClosureResolve(
                        closure.rows,
                        closure.columns,
                        closure.elements
                    )))
                } catch (ex: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }

            post("/transitive"){
                try {
                    val dataMatrix = call.receive<ClosureResolve>()
                    val matrix = Matrix(dataMatrix.rows, dataMatrix.rows, dataMatrix.arr)

                    val isTransitive = isSymmetrical(matrix)

                    if(isTransitive){
                        call.respond(HttpStatusCode.OK, mapOf("data" to null))
                        return@post
                    }

                    val closure = transitiveClosure(matrix)

                    call.respond(HttpStatusCode.OK, mapOf("data" to ClosureResolve(
                        closure.rows,
                        closure.columns,
                        closure.elements
                    )))
                } catch (ex: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }
        }

    }
}