plugins {
    id("voxal.plugin")
    id("dev.deftu.kit.core")
}

repositories {
    mavenCentral()
    gradlePluginPortal()
    mavenLocal()

    maven("https://repo.essential.gg/repository/maven-public/")
    maven("https://jitpack.io/")
    maven("https://maven.fabricmc.net/")
    maven("https://maven.minecraftforge.net/")
    maven("https://maven.architectury.dev/")
    maven("https://maven.jab125.dev/")
}

dependencies {
    implementation(libs.kit.core)
    implementation(project(":core"))
    implementation(project(":loom-core"))
    implementation(libs.essential.loom)
    implementation(libs.architectury.pack200)
}

gradlePlugin {
    plugins {
        register("voxalLoomEssential") {
            id = "dev.deftu.voxal.loom.essential"
            implementationClass = "dev.deftu.voxal.loom.essential.plugin.VoxalEssentialLoomPlugin"
        }
    }
}