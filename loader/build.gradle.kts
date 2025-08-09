plugins {
    id("java")
    id("application")
}

group = "org.codris"
version = "1.0-SNAPSHOT"

project(":loader") {
    apply(plugin = "application")
    application {
        mainClass.set("org.codris.loader.LoaderMain")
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