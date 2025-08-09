plugins {
    id("java")
    id("application")
}

group = "org.codris"
version = "1.0-SNAPSHOT"

project(":arena") {
    apply(plugin = "application")
    application {
        mainClass.set("org.codris.arena.ArenaManager")
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("net.minestom:minestom:2025.07.30-1.21.8")
}

tasks.test {
    useJUnitPlatform()
}