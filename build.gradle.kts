plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
    alias(libs.plugins.kotlin.plugin.serialization)
}

group = "com.jv1ctor"
version = "0.0.1"
val ktor_version = "3.3.1"
application {
    mainClass = "io.ktor.server.netty.EngineMain"
}

dependencies {
    implementation(files("libs/MetroLinesAnalysis-1.0-SNAPSHOT.jar"))
    implementation(files("libs/matrix-algebra-linear.jar"))

    implementation("io.ktor:ktor-server-cors:${ktor_version}")
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.serialization.gson)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.server.netty)
    implementation(libs.logback.classic)
    implementation(libs.ktor.server.config.yaml)
    testImplementation(libs.ktor.server.test.host)
    testImplementation(libs.kotlin.test.junit)
}
