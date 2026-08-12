package dev.deftu.voxal.loom.configuration

import dev.deftu.voxal.core.MappingFlavor
import dev.deftu.voxal.core.ModLoader
import dev.deftu.voxal.core.info.MCInfo
import dev.deftu.voxal.core.plugin.VoxalConfigurations
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import dev.deftu.voxal.core.version.MinecraftVersions
import dev.deftu.voxal.loom.plugin.AbstractVoxalLoomPlugin
import net.fabricmc.loom.api.LoomGradleExtensionAPI
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.getPlugin

abstract class VoxalLoomDependencyConfigurer : VoxalLoomConfigurer {
    override fun configure(target: Project) {
        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()

        target.afterEvaluate {
            val mcInfo = MCInfo.get(target)
            val loom = target.extensions.getByType<LoomGradleExtensionAPI>()
            val minecraftVersion = coreExtension.minecraftVersion.get()
            val loader = coreExtension.modLoader.get()
            val flavor = coreExtension.mappingFlavor.get()

            // Fail because 26.1+ doesn't support mappings period
            if (minecraftVersion >= MinecraftVersions.VERSION_26_1) {
                if (flavor != MappingFlavor.OFFICIAL) {
                    throw IllegalArgumentException("Minecraft ${MinecraftVersions.VERSION_26_1} strictly requires OFFICIAL mappings, but $flavor was selected.")
                }
            }

            target.dependencies {
                // 1. Minecraft
                add("minecraft", "com.mojang:minecraft:$minecraftVersion")

                // 2. Mappings
                 if (minecraftVersion < MinecraftVersions.VERSION_26_1) {
                     when (flavor) {
                         MappingFlavor.OFFICIAL -> {
                             add("mappings", when {
                                 minecraftVersion <= MinecraftVersions.VERSION_1_14_4 -> mcInfo.getMcpDefinition(minecraftVersion)
                                 else -> loom.officialMojangMappings()
                             })
                         }

                         MappingFlavor.LOADER_PREFERENCE -> {
                            val preferredMappings = when {
                                loader == ModLoader.FABRIC && minecraftVersion <= MinecraftVersions.VERSION_1_13_2 -> "net.legacyfabric:yarn:${mcInfo.getLegacyFabricYarnVersion(minecraftVersion)}"
                                loader == ModLoader.FABRIC -> "net.fabricmc:yarn:${mcInfo.getFabricYarnVersion(minecraftVersion)}"
                                loader == ModLoader.FORGE && minecraftVersion <= MinecraftVersions.VERSION_1_14_4 -> mcInfo.getMcpDefinition(minecraftVersion)
                                else -> null
                            }

                             add("mappings", preferredMappings ?: loom.officialMojangMappings())
                         }

                         MappingFlavor.PARCHMENT -> {
                             val parchmentVersion = mcInfo.getParchmentVersionOrNull(minecraftVersion)

                             if (parchmentVersion != null) {
                                 target.repositories.maven { repo ->
                                     repo.name = "ParchmentMC"
                                     repo.url = target.uri("https://maven.parchmentmc.org")
                                 }

                                 add("mappings", loom.layered { layering ->
                                     layering.officialMojangMappings()
                                     layering.parchment("org.parchmentmc.data:parchment-${mcInfo.getParchmentVersionOrNull(minecraftVersion)}@zip")
                                 })
                             } else {
                                 add("mappings", when {
                                     minecraftVersion <= MinecraftVersions.VERSION_1_14_4 -> mcInfo.getMcpDefinition(minecraftVersion)
                                     else -> loom.officialMojangMappings()
                                 })
                             }
                         }
                     }
                 }

                // 3. Loader
                val definedLoaderVersion = coreExtension.loaderVersion.orNull
                when (loader) {
                    ModLoader.FABRIC -> add(VoxalConfigurations.IMPLEMENTATION, "net.fabricmc:fabric-loader:${definedLoaderVersion ?: mcInfo.fabricLoaderVersion}")
                    ModLoader.NEOFORGE -> add("neoForge", "net.neoforged:neoforge:${definedLoaderVersion ?: mcInfo.getNeoForgeVersion(minecraftVersion)}")
                    ModLoader.FORGE -> {
                        add("forge", "net.minecraftforge:forge:${definedLoaderVersion ?: mcInfo.getForgeVersion(minecraftVersion)}")
                        target.plugins.getPlugin(AbstractVoxalLoomPlugin::class.java).fixForge(target)
                    }
                }
                
                if (definedLoaderVersion == null) {
                    coreExtension.loaderVersion.set(when (loader) {
                        ModLoader.FABRIC -> mcInfo.fabricLoaderVersion
                        ModLoader.NEOFORGE -> mcInfo.getNeoForgeVersion(minecraftVersion)
                        ModLoader.FORGE -> mcInfo.getForgeVersion(minecraftVersion)
                    })
                }
            }
        }
    }
}