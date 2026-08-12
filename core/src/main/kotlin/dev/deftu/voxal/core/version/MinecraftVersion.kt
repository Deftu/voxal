package dev.deftu.voxal.core.version

import dev.deftu.voxal.core.version.manifest.MojangManifestHandler
import org.gradle.api.JavaVersion
import java.io.Serializable
import java.time.OffsetDateTime

sealed interface MinecraftVersion : Serializable, Comparable<MinecraftVersion> {
    val isRelease: Boolean
    val isSnapshot: Boolean
    val javaVersion: JavaVersion

    /** The mod version Fabric automatically assigns to this Minecraft version. This differs from the name of the version itself so that it can be made SemVer-complaint. */
    val fabricId: String
    val releaseTime: OffsetDateTime get() = MojangManifestHandler.getReleaseTime(toString())

    fun compare(other: MinecraftVersion): Int
    fun isNewerThan(version: MinecraftVersion): Boolean = compareTo(version) > 0
    fun isOlderThan(version: MinecraftVersion): Boolean = compareTo(version) < 0

    override fun compareTo(other: MinecraftVersion): Int {
        // If Mojang's API returned the manifest data for us or we have it cached, we can just compare directly by release time
        if (this.releaseTime != OffsetDateTime.MIN && other.releaseTime != OffsetDateTime.MIN) {
            return this.releaseTime.compareTo(other.releaseTime)
        }

        // Otherwise, allow the implementations to handle the comparison
        return this.compare(other)
    }
}