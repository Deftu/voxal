package dev.deftu.voxal.metadata.generator

import dev.deftu.voxal.metadata.generator.models.McModInfoEntry
import dev.deftu.voxal.metadata.plugin.VoxalMetadataPlugin
import dev.deftu.voxal.metadata.resolveFileCreating
import kotlinx.serialization.encodeToString

val LegacyForgeMetadataGenerator: MetadataGenerator = MetadataGenerator { task, resourcesDir ->
    val mcModInfo = listOf(
        McModInfoEntry(
            modid = task.id.get().value,
            name = task.modName.get(),
            description = task.modDescription.orNull,
            version = task.version.get(),
            logoFile = task.icon.orNull,
            authorList = task.people.map { it.name }.takeIf { it.isNotEmpty() },
            mcversion = task.minecraftVersion.get().toString(),
            url = task.contact.orNull?.homepage?.orNull,
            dependencies = (task.dependencies.map { it.name } +
                    task.coreDependencies.map { it.modId.get().value })
                .takeIf { it.isNotEmpty() }
        )
    )

    val file = resourcesDir.resolveFileCreating("mcmod.info")
    file.writeText(VoxalMetadataPlugin.json.encodeToString(mcModInfo))
}