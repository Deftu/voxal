package dev.deftu.voxal.metadata.generator.models

import kotlinx.serialization.Serializable

@Serializable
data class ForgeModsToml(
    val modLoader: String,
    val loaderVersion: String,
    val license: String,
    val issueTrackerURL: String? = null,
    val clientSideOnly: Boolean? = null,
    val showAsResourcePack: Boolean? = null,
    val mods: List<TomlModEntry>,
    val dependencies: Map<String, List<TomlDependencyEntry>>? = null,
    val mixins: List<TomlMixinEntry>? = null
)

@Serializable
data class TomlModEntry(
    val modId: String,
    val version: String,
    val displayName: String,
    val description: String? = null,
    val logoFile: String? = null,
    val authors: String? = null,
    val credits: String? = null,
    val displayURL: String? = null,
    val updateJSONURL: String? = null,
)

@Serializable
data class TomlDependencyEntry(
    val modId: String,
    val mandatory: Boolean? = null,
    val type: String? = null,
    val versionRange: String,
    val ordering: String,
    val side: String? = null,
)

@Serializable
data class TomlMixinEntry(val config: String)