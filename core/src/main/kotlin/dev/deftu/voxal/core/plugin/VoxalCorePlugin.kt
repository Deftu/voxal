package dev.deftu.voxal.core.plugin

import dev.deftu.kit.conventions.java.plugin.KitJavaPlugin
import dev.deftu.kit.core.plugin.KitCorePlugin
import dev.deftu.voxal.core.configuration.VoxalCoreConfigurationConfigurer
import dev.deftu.voxal.core.configuration.VoxalCoreConfigurer
import dev.deftu.voxal.core.configuration.VoxalCoreDependencyConfigurer
import dev.deftu.voxal.core.configuration.VoxalCoreEnvironmentPropertyConfigurer
import dev.deftu.voxal.core.environment.VoxalEnvironmentExtension
import dev.deftu.voxal.core.version.manifest.MojangManifestHandler
import org.gradle.api.Plugin
import org.gradle.api.Project

class VoxalCorePlugin : Plugin<Project> {
    private val pluginVersion: String
        get() = this::class.java.`package`.implementationVersion ?: "unknown"

    private val configurerClasses: List<Class<out VoxalCoreConfigurer>> = listOf(
        VoxalCoreEnvironmentPropertyConfigurer::class.java,
        VoxalCoreConfigurationConfigurer::class.java,
        VoxalCoreDependencyConfigurer::class.java,
    )

    override fun apply(target: Project) {
        if (target == target.rootProject) {
            target.logger.lifecycle("Voxal v$pluginVersion")
        }

        target.plugins.apply(KitCorePlugin::class.java)
        target.plugins.apply(KitJavaPlugin::class.java)
        MojangManifestHandler.initialize(target)

        val extension = target.extensions.create("voxal", VoxalCoreExtension::class.java)
        extension.extensions.create("environment", VoxalEnvironmentExtension::class.java)
        for (klass in configurerClasses) {
            target.objects.newInstance(klass).configure(extension)
        }
    }
}