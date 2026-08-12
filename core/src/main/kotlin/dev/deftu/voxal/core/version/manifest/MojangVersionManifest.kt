package dev.deftu.voxal.core.version.manifest

import kotlinx.serialization.Serializable

@Serializable
internal data class MojangVersionManifest(val versions: List<MojangVersionManifestEntry>)

@Serializable
internal data class MojangVersionManifestEntry(
    val id: String,
    val releaseTime: String,
)