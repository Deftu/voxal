plugins {
    id("voxal.plugin")
    id("dev.deftu.kit.core")
    kotlin("plugin.serialization") version(libs.versions.kotlin)
}

repositories {
    mavenCentral()
    gradlePluginPortal()
    mavenLocal()

    maven("https://jitpack.io/")
    maven("https://maven.fabricmc.net/")
    maven("https://maven.minecraftforge.net/")
    maven("https://maven.architectury.dev/")
    maven("https://maven.jab125.dev/")
}

dependencies {
    implementation(libs.kit.core)
    implementation(project(":core"))

    implementation(libs.kotlin.serialization.json)
    implementation(libs.tomlkt) {
        exclude(group = "org.jetbrains.kotlinx")
    }
}

gradlePlugin {
    plugins {
        register("voxalMetadata") {
            id = "dev.deftu.voxal.metadata"
            implementationClass = "dev.deftu.voxal.metadata.plugin.VoxalMetadataPlugin"
        }
    }
}
