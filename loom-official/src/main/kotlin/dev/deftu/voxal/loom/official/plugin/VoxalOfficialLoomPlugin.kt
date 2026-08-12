package dev.deftu.voxal.loom.official.plugin

import dev.deftu.voxal.core.ModLoader
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import dev.deftu.voxal.core.version.MinecraftVersions
import dev.deftu.voxal.loom.plugin.AbstractVoxalLoomPlugin
import org.gradle.api.GradleException
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

class VoxalOfficialLoomPlugin : AbstractVoxalLoomPlugin() {
    override fun apply0(target: Project) {
        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        target.afterEvaluate {
            val loader = coreExtension.modLoader.get()
            if (loader != ModLoader.FABRIC) {
                throw GradleException(
                    "Standard Fabric Loom only supports Fabric (and Quilt). " +
                    "You are trying to use ${loader.publicName}. Please considering switching to another Loom fork."
                )
            }
        }
    }

    override fun applyLoom(target: Project) {
        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        val minecraftVersion = coreExtension.minecraftVersion.get()

        if (minecraftVersion >= MinecraftVersions.VERSION_26_1) {
            target.pluginManager.apply("net.fabricmc.fabric-loom")
        } else {
            target.pluginManager.apply("net.fabricmc.fabric-loom-remap")
        }
    }
}