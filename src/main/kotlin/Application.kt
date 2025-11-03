package com.jv1ctor

import com.jv1ctor.routes.closureRouter
import com.jv1ctor.routes.extremeRouter
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.server.application.*
import io.ktor.server.plugins.cors.routing.CORS

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    install(CORS){
        anyHost()
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowHeader(HttpHeaders.ContentType)
    }
    configureSerialization()
    configureRouting()
    closureRouter()
    extremeRouter()
}
