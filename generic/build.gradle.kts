plugins {
    id("java")
}

group = "org.codris"
version = "1.0-SNAPSHOT"

dependencies {
    implementation(project(":common"))

    implementation("net.minestom:minestom-snapshots:1_21_4-7599413490") {
        isChanging = true
    }
}