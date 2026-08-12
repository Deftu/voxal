package dev.deftu.voxal.loom.essential.plugin

import dev.architectury.pack200.java.Pack200Adapter
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import dev.deftu.voxal.core.version.MinecraftVersions
import dev.deftu.voxal.loom.plugin.AbstractVoxalLoomPlugin
import net.fabricmc.loom.api.LoomGradleExtensionAPI
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

class VoxalEssentialLoomPlugin : AbstractVoxalLoomPlugin() {
    override fun apply0(target: Project) {  }

    override fun applyLoom(target: Project) {
        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        val minecraftVersion = coreExtension.minecraftVersion.get()

        if (minecraftVersion >= MinecraftVersions.VERSION_26_1) target.pluginManager.apply("gg.essential.loom-no-remap")
        target.pluginManager.apply("gg.essential.loom")
    }

    override fun fixForge(target: Project) {
        target.extensions.getByType<LoomGradleExtensionAPI>().forge.pack200Provider.set(Pack200Adapter())
    }
}