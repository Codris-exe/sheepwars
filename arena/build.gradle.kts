plugins {
    id("java")
    id("application")
}

group = "org.codris"
version = "1.0-SNAPSHOT"

dependencies {
    implementation(project(":common"))
    implementation(project(":generic"))

    implementation("net.minestom:minestom-snapshots:1_21_4-7599413490") {
        isChanging = true
    }
}

application {
    mainClass.set("org.codris.arena.ArenaManager")
}