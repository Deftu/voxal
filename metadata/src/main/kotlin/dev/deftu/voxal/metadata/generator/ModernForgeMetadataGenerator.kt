package dev.deftu.voxal.metadata.generator

import dev.deftu.voxal.metadata.generator.models.ForgeModsToml
import dev.deftu.voxal.metadata.generator.models.TomlDependencyEntry
import dev.deftu.voxal.metadata.generator.models.TomlModEntry
import dev.deftu.voxal.metadata.plugin.VoxalMetadataPlugin
import dev.deftu.voxal.metadata.resolveDirCreating
import dev.deftu.voxal.metadata.resolveFileCreating
import kotlinx.serialization.encodeToString

val ModernForgeMetadataGenerator: MetadataGenerator = MetadataGenerator { task, resourcesDir ->
    val forgeLike = task.forgeLike.orNull

    val tomlData = ForgeModsToml(
        modLoader = forgeLike?.loader?.orNull ?: "javafml",
        loaderVersion = forgeLike?.loaderVersion?.orNull?.asMaven() ?: "[${task.loaderVersion.get()},)",
        license = task.license.getOrElse("All Rights Reserved"),
        issueTrackerURL = task.contact.orNull?.issues?.orNull,
        clientSideOnly = forgeLike?.isClientOnly?.orNull, // Mapped perfectly!

        mods = listOf(
            TomlModEntry(
                modId = task.id.get().value,
                version = task.version.get(),
                displayName = task.modName.get(),
                description = task.modDescription.orNull,
                logoFile = task.icon.orNull,
                authors = task.people.joinToString(", ") { it.name }.takeIf { it.isNotEmpty() },
                displayURL = task.contact.orNull?.homepage?.orNull,
            )
        ),

        dependencies = mapOf(
            task.id.get().value to task.dependencies.map { dep ->
                TomlDependencyEntry(
                    modId = dep.name,
                    mandatory = dep.isMandatory.getOrElse(true),
                    versionRange = dep.version.get().asMaven(),
                    ordering = dep.ordering.orNull?.name ?: "NONE",
                    side = "BOTH"
                )
            } + task.coreDependencies.map { dep ->
                TomlDependencyEntry(
                    modId = dep.modId.get().value,
                    mandatory = dep.intent.get().isRequired,
                    versionRange = dep.version.get().asMaven(),
                    ordering = "NONE"
                )
            }
        )
    )

    val file = resourcesDir.resolveDirCreating("META-INF").resolveFileCreating("mods.toml")
    file.writeText(VoxalMetadataPlugin.toml.encodeToString(tomlData))
}