package dev.deftu.voxal.core.version

fun String.toMinecraftVersion(): MinecraftVersion {
    return MinecraftVersionParser.parse(this)
}