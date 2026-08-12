pluginManagement {
    repositories {
        // Snapshots
        mavenLocal()

        // Default repositories
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("dev.deftu.kit.settings") version("0.1.0")
}

listOf(
    "core",
    "metadata",
    "releases",
    "shadow",
    "loom-core",
    "loom-official",
    "loom-architectury",
    "loom-essential",
    "unimined",
).forEach { name ->
    file(name).takeIf { !it.exists() }?.mkdirs()
    include(name)
}