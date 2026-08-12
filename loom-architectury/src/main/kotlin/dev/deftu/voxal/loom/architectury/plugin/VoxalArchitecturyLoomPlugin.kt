package dev.deftu.voxal.loom.architectury.plugin

import dev.deftu.voxal.core.ModLoader
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import dev.deftu.voxal.core.version.MinecraftVersions
import dev.deftu.voxal.loom.plugin.AbstractVoxalLoomPlugin
import org.gradle.api.GradleException
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

class VoxalArchitecturyLoomPlugin : AbstractVoxalLoomPlugin() {
    override fun apply0(target: Project) {
        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        target.afterEvaluate {
            val minecraftVersion = coreExtension.minecraftVersion.get()
            val loader = coreExtension.modLoader.get()
            if (loader == ModLoader.FORGE && minecraftVersion < MinecraftVersions.VERSION_1_15_2) {
                throw GradleException(
                    "Architectury Fabric Loom only supports Forge 1.15.2 and above. " +
                    "You are trying to use $minecraftVersion. Please considering switching to another Loom fork."
                )
            }
        }
    }

    override fun applyLoom(target: Project) {
        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        val minecraftVersion = coreExtension.minecraftVersion.get()

//        TODO
//        if (minecraftVersion >= MinecraftVersions.VERSION_26_1) target.pluginManager.apply(noRemapPluginId)
        target.pluginManager.apply("dev.architectury.loom")
    }
}