plugins {
    id("java")
    id("application")
}

val minestomVersion: String by extra("2025.07.30-1.21.8")

group = "org.codris"
version = "1.0-SNAPSHOT"

subprojects {
    apply(plugin = "java")

    java {
        toolchain {
            languageVersion.set(org.gradle.jvm.toolchain.JavaLanguageVersion.of(21))
        }
    }

    repositories {
        mavenCentral()
        maven("https://jitpack.io")
    }

    dependencies {
        implementation("net.minestom:minestom-snapshots:$minestomVersion")
        implementation("net.kyori:adventure-api:4.14.0")
        implementation("net.kyori:adventure-text-serializer-gson:4.14.0")
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
    }
}

repositories {
    mavenCentral()
}

subprojects {
    apply(plugin = "java")
    java {
        toolchain.languageVersion.set(JavaLanguageVersion.of(21))
    }
    repositories { mavenCentral() }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}