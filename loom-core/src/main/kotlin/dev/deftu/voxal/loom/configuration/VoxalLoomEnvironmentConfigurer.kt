package dev.deftu.voxal.loom.configuration

import dev.deftu.voxal.core.ModLoader
import dev.deftu.voxal.core.Side
import dev.deftu.voxal.core.environment.VoxalEnvironmentExtension
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import dev.deftu.voxal.core.version.MinecraftVersion
import dev.deftu.voxal.core.version.MinecraftVersions
import net.fabricmc.loom.api.LoomGradleExtensionAPI
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

abstract class VoxalLoomEnvironmentConfigurer : VoxalLoomConfigurer {
    override fun configure(target: Project) {
        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        val environmentExtension = coreExtension.extensions.getByType<VoxalEnvironmentExtension>()

        target.afterEvaluate {
            val loom = target.extensions.getByType<LoomGradleExtensionAPI>()
            val minecraftVersion = coreExtension.minecraftVersion.get()
            val loader = coreExtension.modLoader.get()

            loom.runConfigs.configureEach { config ->
                val side = if (config.environment.contains("client", ignoreCase = true)) Side.CLIENT else Side.SERVER

                // Disable if necessary
                val disabledConfigs = environmentExtension.disabledRunConfigs.getOrElse(emptySet())
                if (disabledConfigs.contains(side) || disabledConfigs.contains(Side.COMMON)) {
                    config.isIdeConfigGenerated = false
                }

                // Apply args
                val args = environmentExtension.runArguments.getOrElse(emptyMap())
                args[Side.COMMON]?.forEach { (k, v) -> config.programArgs(k, v) }
                args[side]?.forEach { (k, v) -> config.programArgs(k, v) }
            }

            target.dependencies {
                if (environmentExtension.devAuthVersion.isPresent) {
                    target.repositories.maven { repo ->
                        repo.name = "DevAuth"
                        repo.url = target.uri("https://pkgs.dev.azure.com/djtheredstoner/DevAuth/_packaging/public/maven/v1")
                    }

                    add("voxalRuntimeOnly", "me.djtheredstoner:DevAuth-${getDevAuthModule(minecraftVersion, loader)}:${environmentExtension.devAuthVersion.get().asMaven()}")
                }

                if (environmentExtension.mixinExtrasVersion.isPresent) {
                    val version = environmentExtension.mixinExtrasVersion.get()

                    add("annotationProcessor", "io.github.llamalad7:mixinextras-common:$version")
                    add("voxalImplementation", "io.github.llamalad7:mixinextras-common:$version")
                }
            }
        }
    }

    private fun getDevAuthModule(minecraftVersion: MinecraftVersion, loader: ModLoader): String {
        return when {
            loader == ModLoader.FABRIC -> "fabric"
            loader == ModLoader.NEOFORGE -> "neoforge"
            loader == ModLoader.FORGE && minecraftVersion <= MinecraftVersions.VERSION_1_12_2 -> "forge-legacy"
            else -> "forge-latest"
        }
    }
}