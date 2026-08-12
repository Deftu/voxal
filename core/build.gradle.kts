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
    implementation(libs.kit.conventions.java)
    implementation(libs.kotlin.serialization.json)
}

gradlePlugin {
    plugins {
        register("voxalCore") {
            id = "dev.deftu.voxal.core"
            implementationClass = "dev.deftu.voxal.core.plugin.VoxalCorePlugin"
        }

        register("voxalSettings") {
            id = "dev.deftu.voxal.settings"
            implementationClass = "dev.deftu.voxal.core.plugin.VoxalSettingsPlugin"
        }
    }
}
