package dev.deftu.voxal.core.configuration

import dev.deftu.kit.core.properties.propertyResolver
import dev.deftu.voxal.core.ModLoader
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import dev.deftu.voxal.core.version.MinecraftVersionParser
import org.gradle.api.Project
import javax.inject.Inject

abstract class VoxalCoreEnvironmentPropertyConfigurer : VoxalCoreConfigurer {
    @get:Inject
    abstract val project: Project

    override fun configure(extension: VoxalCoreExtension) {
        val minecraftVersion = project.propertyResolver.stringOr("voxal.minecraft.version")
            ?: if (MinecraftVersionParser.hasMinecraftVersion(project.name)) project.name else throw IllegalArgumentException("Project name does not contain a Minecraft version, and voxal.minecraft.version is not set.")
        val modLoader = project.propertyResolver.stringOr("voxal.minecraft.loader")
            ?: if (ModLoader.containsLoaderName(project.name)) project.name else throw IllegalArgumentException("Project name does not contain a mod loader, and voxal.minecraft.loader is not set.")

        extension.minecraftVersion.set(MinecraftVersionParser.parse(minecraftVersion))
        extension.minecraftVersion.finalizeValue()

        extension.modLoader.set(ModLoader.parse(modLoader))
        extension.modLoader.finalizeValue()
    }
}