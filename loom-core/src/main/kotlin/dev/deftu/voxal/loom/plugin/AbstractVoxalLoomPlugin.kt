package dev.deftu.voxal.loom.plugin

import dev.deftu.kit.conventions.java.plugin.KitJavaExtension
import dev.deftu.kit.core.plugin.KitCorePlugin
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import dev.deftu.voxal.core.plugin.VoxalCorePlugin
import dev.deftu.voxal.core.version.MinecraftVersions
import dev.deftu.voxal.loom.configuration.VoxalLoomConfigurationConfigurer
import dev.deftu.voxal.loom.configuration.VoxalLoomConfigurer
import dev.deftu.voxal.loom.configuration.VoxalLoomDependencyConfigurer
import dev.deftu.voxal.loom.configuration.VoxalLoomEnvironmentConfigurer
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.PluginAware
import org.gradle.kotlin.dsl.getByType

abstract class AbstractVoxalLoomPlugin : Plugin<Project> {
    private val configurerClasses: List<Class<out VoxalLoomConfigurer>> = listOf(
        VoxalLoomDependencyConfigurer::class.java,
        VoxalLoomConfigurationConfigurer::class.java,
        VoxalLoomEnvironmentConfigurer::class.java,
    )

    override fun apply(target: Project) {
        target.pluginManager.apply(KitCorePlugin::class.java)
        target.pluginManager.apply(VoxalCorePlugin::class.java)

        apply0(target)

        for (klass in configurerClasses) {
            target.objects.newInstance(klass).configure(target)
        }

        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        val minecraftVersion = coreExtension.minecraftVersion.get()
        target.extensions.getByType<KitJavaExtension>().targetVersion.set(minecraftVersion.javaVersion.majorVersion.toInt())

        applyLoom(target)
    }

    abstract fun apply0(target: Project)

    open fun applyLoom(target: Project) {  }

    open fun fixForge(target: Project) {  }
}