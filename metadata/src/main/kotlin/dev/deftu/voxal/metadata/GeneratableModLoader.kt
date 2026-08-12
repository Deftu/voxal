package dev.deftu.voxal.metadata

import dev.deftu.voxal.core.ModLoader
import dev.deftu.voxal.core.version.MinecraftVersion
import dev.deftu.voxal.core.version.MinecraftVersions
import dev.deftu.voxal.metadata.generator.FabricMetadataGenerator
import dev.deftu.voxal.metadata.generator.LegacyForgeMetadataGenerator
import dev.deftu.voxal.metadata.generator.MetadataGenerator
import dev.deftu.voxal.metadata.generator.ModernForgeMetadataGenerator
import dev.deftu.voxal.metadata.generator.NeoForgeMetadataGenerator

/**
 * Distinctions used purely for metadata file generation.
 */
enum class GeneratableModLoader(val metadataGenerator: MetadataGenerator) {
    NEOFORGE(NeoForgeMetadataGenerator),
    MODERN_FORGE(ModernForgeMetadataGenerator),
    LEGACY_FORGE(LegacyForgeMetadataGenerator),
    FABRIC(FabricMetadataGenerator);

    companion object {
        fun from(loader: ModLoader, version: MinecraftVersion): GeneratableModLoader {
            return when {
                version < MinecraftVersions.VERSION_1_14 && loader == ModLoader.FORGE -> LEGACY_FORGE
                loader == ModLoader.FABRIC -> FABRIC
                loader == ModLoader.NEOFORGE -> NEOFORGE
                else -> MODERN_FORGE
            }
        }
    }
}