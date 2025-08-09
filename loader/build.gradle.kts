plugins {
    id("java")
    id("application")
}

group = "org.codris"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":common"))
    implementation(project(":generic"))
    implementation("org.slf4j:slf4j-api:2.1.0-alpha1")

    implementation("net.minestom:minestom-snapshots:1_21_4-7599413490") {
        isChanging = true
    }
}

application {
    mainClass.set("org.codris.loader.LoaderMain")
}