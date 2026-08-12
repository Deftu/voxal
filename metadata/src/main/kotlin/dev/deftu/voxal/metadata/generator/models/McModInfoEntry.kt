package dev.deftu.voxal.metadata.generator.models

import kotlinx.serialization.Serializable

@Serializable
data class McModInfoEntry(
    val modid: String,
    val name: String,
    val description: String? = null,
    val version: String,
    val logoFile: String? = null,
    val authorList: List<String>? = null,
    val mcversion: String? = null,
    val url: String? = null,
    val updateUrl: String? = null,
    val credits: String? = null,
    val parent: String? = null,
    val screenshots: List<String>? = null,
    val dependencies: List<String>? = null,
)