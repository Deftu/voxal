package dev.deftu.voxal.core.version

import org.gradle.api.JavaVersion

object UnknownMinecraftVersion : MinecraftVersion {
    override val isRelease: Boolean = false
    override val isSnapshot: Boolean = false
    override val javaVersion: JavaVersion = JavaVersion.VERSION_1_8
    override val fabricId: String = "0.0.0"

    private fun readResolve(): Any = UnknownMinecraftVersion
    override fun compare(other: MinecraftVersion): Int = if (other === this) 0 else -1
    override fun toString(): String = "unknown"
}