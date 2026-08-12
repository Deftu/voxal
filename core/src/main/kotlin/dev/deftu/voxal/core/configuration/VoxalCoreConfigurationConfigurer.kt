package dev.deftu.voxal.core.configuration

import dev.deftu.voxal.core.plugin.VoxalConfigurations
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import org.gradle.api.Project
import org.gradle.api.artifacts.Configuration
import javax.inject.Inject

/**
 * Creates Gradle configurations which can be used to resolve Minecraft mod dependencies.
 * These are used by the user to indicate that the dependency may need to be remapped at configuration time for them to be used in-dev.
 */
abstract class VoxalCoreConfigurationConfigurer : VoxalCoreConfigurer {
    companion object {
        fun get(project: Project, name: String): Configuration {
            return project.configurations.getByName(name)
        }
    }

    @get:Inject
    abstract val project: Project

    override fun configure(extension: VoxalCoreExtension) {
        createConfiguration(VoxalConfigurations.IMPLEMENTATION)
        createConfiguration(VoxalConfigurations.API)
        createConfiguration(VoxalConfigurations.COMPILE_ONLY)
        createConfiguration(VoxalConfigurations.RUNTIME_ONLY)
        createConfiguration(VoxalConfigurations.INCLUDE)
    }

    private fun createConfiguration(name: String) {
        project.configurations.create(name) { configuration ->
            configuration.isCanBeConsumed = false
            configuration.isCanBeResolved = false
        }
    }
}