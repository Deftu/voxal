package dev.deftu.voxal.core.plugin

import dev.deftu.voxal.core.MappingFlavor
import dev.deftu.voxal.core.ModLoader
import dev.deftu.voxal.core.dependencies.ModDependencies
import dev.deftu.voxal.core.version.MinecraftVersion
import dev.deftu.voxal.core.version.MinecraftVersions
import org.gradle.api.Action
import org.gradle.api.model.ObjectFactory
import org.gradle.api.plugins.ExtensionAware
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Nested
import javax.inject.Inject

abstract class VoxalCoreExtension @Inject constructor(objects: ObjectFactory) : ExtensionAware {
    abstract val minecraftVersion: Property<MinecraftVersion>
    abstract val modLoader: Property<ModLoader>
    abstract val loaderVersion: Property<String>
    abstract val mappingFlavor: Property<MappingFlavor>

    @get:Nested val dependencies = objects.newInstance(ModDependencies::class.java)

    val isForge = modLoader.map { it == ModLoader.FORGE }
    val isNeoForge = modLoader.map { it == ModLoader.NEOFORGE }
    val isForgeLike = modLoader.map { it == ModLoader.FORGE || it == ModLoader.NEOFORGE }
    val isFabric = modLoader.map { it == ModLoader.FABRIC }
    val isLegacyFabric = minecraftVersion.zip(modLoader) { version, loader -> version <= MinecraftVersions.VERSION_1_13_2 && loader == ModLoader.FABRIC }
    val isLegacyForge = minecraftVersion.zip(modLoader) { version, loader -> version < MinecraftVersions.VERSION_1_14 && loader == ModLoader.FORGE }
    val isModLauncher = minecraftVersion.zip(isForgeLike) { version, forgeLike -> forgeLike && version > MinecraftVersions.VERSION_1_14 }
    val isUnobfuscated = minecraftVersion.map { it >= MinecraftVersions.VERSION_26_1 }

    init {
        mappingFlavor.convention(MappingFlavor.OFFICIAL)
    }

    fun dependencies(action: Action<ModDependencies>) {
        action.execute(dependencies)
    }
}