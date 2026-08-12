plugins {
    id("voxal.plugin")
    id("dev.deftu.kit.core")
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
    compileOnly(libs.fabric.loom)
    compileOnly(libs.kit.conventions.java)
}